// Kısa ön plan servisi yaklaşımı ProfessorQuantumUniverse/reReminder (a963087) projesindeki
// service/AlertSoundService.kt dosyasından uyarlanmıştır. Orijinal: Copyright (C) reReminder yazarları — GPL-3.0
//
// Android, arka planda başlayan sesi kısabilir; okuma birkaç saniyelik ön plan servisi olarak yapılır.
// Kesin alarm iznine sahip uygulamalar "systemExempted" tipini kullanabilir.
package app.kairos.speech

import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import android.util.Log
import androidx.core.app.ServiceCompat
import androidx.core.content.ContextCompat
import app.kairos.data.settings.AudioChannel
import app.kairos.notification.Notifications

class DailyBriefService : Service() {
    private data class Utterance(
        val text: String,
        val channel: AudioChannel,
        val rate: Float,
        val voice: String?,
        val reminderTitle: Boolean,
    )

    private val queue = ArrayDeque<Utterance>()
    private var speaker: BriefSpeaker? = null

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val text = intent?.getStringExtra(EXTRA_TEXT)
        val type = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            ServiceInfo.FOREGROUND_SERVICE_TYPE_SYSTEM_EXEMPTED
        } else 0
        val started = runCatching {
            ServiceCompat.startForeground(this, Notifications.ID_BRIEF_SPEAKING, Notifications.briefSpeaking(this), type)
        }.onFailure { Log.w(TAG, "Ses servisi ön plana geçemedi", it) }.isSuccess
        if (!started || text.isNullOrBlank()) {
            if (speaker == null) {
                if (started) ServiceCompat.stopForeground(this, ServiceCompat.STOP_FOREGROUND_REMOVE)
                stopSelf()
            }
            return START_NOT_STICKY
        }

        val channel = runCatching { AudioChannel.valueOf(intent.getStringExtra(EXTRA_CHANNEL).orEmpty()) }
            .getOrDefault(AudioChannel.NOTIFICATION)
        queue.addLast(Utterance(
            text, channel, intent.getFloatExtra(EXTRA_RATE, 1.0f),
            intent.getStringExtra(EXTRA_VOICE), intent.getBooleanExtra(EXTRA_REMINDER_TITLE, false),
        ))
        if (speaker == null) speakNext()
        return START_NOT_STICKY
    }

    private fun speakNext() {
        val next = queue.removeFirstOrNull()
        if (next == null) {
            ServiceCompat.stopForeground(this, ServiceCompat.STOP_FOREGROUND_REMOVE)
            stopSelf()
            return
        }
        speaker = BriefSpeaker(this).also {
            it.speak(next.text, next.channel, next.rate, next.voice) { result ->
                if (result != SpeakResult.DONE && !next.reminderTitle) {
                    Notifications.showBrief(this, next.text, missingVoice = result == SpeakResult.NO_TURKISH_VOICE)
                }
                speaker = null
                speakNext()
            }
        }
    }

    override fun onDestroy() {
        queue.clear()
        speaker?.close()
        super.onDestroy()
    }

    companion object {
        private const val TAG = "DailyBriefService"
        private const val EXTRA_TEXT = "text"
        private const val EXTRA_CHANNEL = "channel"
        private const val EXTRA_RATE = "rate"
        private const val EXTRA_VOICE = "voice"
        private const val EXTRA_REMINDER_TITLE = "reminder_title"

        /** @return başlatılamadıysa false (çağıran bildirime geri döner). */
        fun start(context: Context, text: String, channel: AudioChannel, rate: Float, voiceName: String? = null, reminderTitle: Boolean = false): Boolean {
            val intent = Intent(context, DailyBriefService::class.java)
                .putExtra(EXTRA_TEXT, text)
                .putExtra(EXTRA_CHANNEL, channel.name)
                .putExtra(EXTRA_RATE, rate)
                .putExtra(EXTRA_VOICE, voiceName)
                .putExtra(EXTRA_REMINDER_TITLE, reminderTitle)
            return runCatching { ContextCompat.startForegroundService(context, intent) }
                .onFailure { Log.w(TAG, "Özet servisi başlatılamadı", it) }
                .isSuccess
        }
    }
}
