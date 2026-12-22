package app.kairos.ui.home

import android.app.Application
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import androidx.test.core.app.ApplicationProvider
import app.kairos.KairosApp
import app.kairos.ui.theme.KairosTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [35], qualifiers = "w390dp-h844dp-xxhdpi")
class ReminderInteractionTest {
    @get:Rule val compose = createComposeRule()

    @Test fun addTomorrowCompleteAndReopenFromTheLists() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val graph = KairosApp.graph(app)
        val vm = HomeViewModel(graph.repository, graph.settings, graph.clock)
        val title = "Toplantı notlarını gönder"

        compose.setContent { KairosTheme { HomeRoute(vm, settingsContent = {}) } }
        waitForText("Hatırlatma ekle")
        compose.onNodeWithText("Hatırlatma ekle").performClick()
        waitForText("Yeni hatırlatma")
        compose.onNodeWithText("Yarın").performScrollTo().performClick()
        compose.onNodeWithContentDescription("Hatırlatma metni").performScrollTo().performTextInput(title)
        compose.onNodeWithText("Kaydet").assertIsDisplayed().performClick()

        compose.onNodeWithText("Yakında", substring = false).performClick()
        waitForText(title)
        compose.onNodeWithContentDescription("Tamamlandı olarak işaretle").performClick()
        compose.onNodeWithText("Tamamlanan", substring = false).performClick()
        waitForText(title)
        compose.onNodeWithText("Geri aç").performClick()
        compose.onNodeWithText("Yakında", substring = false).performClick()
        waitForText(title)
    }

    private fun waitForText(text: String) {
        compose.waitUntil(5_000) {
            compose.onAllNodes(hasText(text)).fetchSemanticsNodes().isNotEmpty()
        }
    }
}
