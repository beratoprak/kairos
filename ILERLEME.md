# KAİROS — İlerleme Kaydı (proje hafızası)

Her adım bitince buraya eklenir. En yeni kayıt en üstte.

## Şu anki durum
- **Durum:** Sürüm 1 planındaki 10 adımın kodu tamamlandı. **Gerçek cihazda henüz hiç çalıştırılmadı.**
- **Sıradaki (iPhone, Kadran):** proje sahibi kendi iPhone'unda test edecek (`APP_STORE.md` §A). Yayın şirket kurulduktan sonra (`APP_STORE.md` §B).
- **Sıradaki (Android):** gerçek cihaz testi; PLAN.md'deki "Sürüm 1 için kalan küçük işler"
- **Kurulabilir APK:** `dist/Kairos-0.1.2.apk` (imzalı release, sürüm kodu 3). Yayında: https://github.com/beratoprak/kairos/releases/tag/v0.1.2 — 0.1.2 kurulu telefonlar sonraki sürümleri uygulama içinden alır
- **Depo:** https://github.com/beratoprak/kairos (herkese açık, GPL-3.0). Yayın adımları KURALLAR §4.4'te Yeniden üretmek: `./gradlew assembleRelease` → `~/.kairos-build/app/outputs/apk/release/app-release.apk`
- **İmza anahtarı:** `~/.kairos-keys/` (anahtar + şifre dosyası, sadece kullanıcı okuyabilir). **Yedeklenmeli**; kaybolursa uygulama güncellenemez
- **Geliştirme ortamı:** Java 17 (Temurin), Android SDK (platform 34/36, build-tools 34–36) `~/Library/Android/sdk`, Gradle 8.14.3 (wrapper), AGP 8.11.0, Kotlin 2.1.20, Compose BOM 2025.05.01
- **Derleme komutu:** `./gradlew assembleDebug` → `~/.kairos-build/app/outputs/apk/debug/app-debug.apk`
- **Derleme çıktıları iCloud dışında:** Masaüstü iCloud ile eşitlendiği için derleme klasörleri "dosya 2" çakışma kopyaları üretip derlemeyi bozuyordu. Çıktılar `~/.kairos-build/` altında (bkz. `build.gradle.kts`, `gradle.properties`). Test raporları: `~/.kairos-build/app/reports/tests/`
- **Git:** `main` dalında ilk commit atıldı (2026-11-19, proje sahibinin isteğiyle). Uzak depo (GitHub) yok, push yapılmadı

- **Testler:** `./gradlew testDebugUnitTest` · Ekran görüntüleri: `./gradlew recordRoborazziDebug` → `app/screenshots/`
- **Cihaz:** Emülatör ve bağlı telefon yok. Henüz gerçek cihazda çalıştırılmadı.

---

## 2026-12-23 — Depolar (Claude) ✓

- Android değişiklikleri ve belgeler `beratoprak/kairos` (herkese açık) deposuna gönderildi (7e5487e, 601194d). Belgelerde ortağın adı "ortak" yapıldı.
- iPhone kodu proje sahibinin kararıyla **gizli** `beratoprak/kadran-ios` deposunda (956433d). Ana depoda `/ios/` git dışı. Ses modeli ve ONNX Runtime iki depoda da yok, betiklerle yeniden üretiliyor.
- Sıradaki: Android sürümünün sıfırdan yeniden tasarımı (önce Google ve Samsung uygulamaları üzerine araştırma, sonra tasarım sistemi ve taslaklar; onaysız koda geçilmez).

## 2026-12-22 — Gerçek iPhone kabul testleri (proje sahibi) ✓

iPhone 13, iOS 27.2.1, Debug sürüm, yerleşik ses. Kilit ekranından:
- ✓ Bildirimden "Tamamlandı" (uygulama açılmadan, Biten'e geçti)
- ✓ Bildirimden "15 dk ertele" (saat kaydı, sesli tekrar geldi)
- ✓ "Her gün" tekrarı (tamamlanınca yarına geçti, Biten'de kopya)
- ✓ Uzun başlık (sonuna kadar okundu; "14:30" ve "Dr." doğru okundu)
- ✓ Simgenin açık, koyu ve renkli hâlleri
- ✓ Telefonu yeniden başlattıktan sonra sesli bildirim (Test 5). İlk denemede bildirim geldi ama ses yoktu: ses dosyaları "ilk kilit açılışına kadar korumalı" kaydediliyordu. Ses dosyaları ve klasörü `FileProtectionType.none` yapıldı (başlık zaten kilit ekranında görünüyor; Reminders.json korumalı kalır), ses sürümü `h3`. Tekrar test geçti.
- Arayüz testleri gece 23:00 sonrası başarısız oluyordu (yeni hatırlatma kural gereği yarına düşüyor). Testlerin saati DEBUG sahte saatle 10:00'a sabitlendi. iOS 27.3 ve 18.6'da 16 birim + 9 arayüz testi geçti.
- ⏳ Koyu görünüm ve en büyük yazı (Test 7, isteğe bağlı) — bekliyor

## 2026-12-22 — Bildirim sesi hoparlöre göre işlendi, deneme bildirimi (Claude) ✓

- **Sorun:** "Sesi dinle" iyi geliyordu ama bildirimde ses çok kötüydü. Telefondan çekilen dosyada enerjinin %52'si 300 Hz altındaydı, 1–4 kHz payı %9'du, örneklerin %3,6'sı tam ölçekteydi (tanh 3 ile aşırı sıkıştırma). Zil düzeyi yüksekken küçük hoparlörde boğuk ve cızırtılı çıkıyordu.
- **Düzeltme (`SpeakerVoice`):** 260 Hz 4. derece yüksek geçiren + 2,8 kHz'de +6 dB + ileriye bakan sıkıştırıcı (−26 dB, 4:1) + yumuşak sınırlayıcı, −1 dBFS. Telefonda üretilen deneme sesi: bas %13,5, kırpma %0. Ses dosyası adına sürüm eki (`-h2`) eklendi; eski hatırlatma sesleri kendiliğinden yeniden üretilir.
- **Deneme bildirimi:** Ayarlar > "Deneme bildirimi gönder": 10 sn sonra gerçek bildirim (aynı ses, aynı çalma yolu), geri sayım gösterir.
- **Doğrulama:** iOS 27.3 simülatöründe 16 birim + 9 arayüz testi geçti. iOS 27.3 ve 18.6'da ses motoru testi geçti. Proje sahibi telefonda deneme bildirimini dinledi: "çok iyi ses".

## 2026-12-22 — iPhone telefon testi, ses sorunları, yerleşik Türkçe ses (Claude) ✓

- **Telefon testi (iPhone 13, iOS 27.2.1):** Kurulum adımları tamam. Kişisel ekip FSNXBCM6C5 Debug'a da yazıldı, yalnız dik ekran ayarlandı. Bildirim zamanında geliyor. Sessizlik sebebi iPhone'un "Zil Sesi ve Uyarılar" düzeyiydi. "Sesi dinle" sessiz moda takılıyordu → `.playback` oturumu ile düzeltildi.
- **Ses düzeyi:** Bildirim sesi tepe normalize + tanh sınırlayıcıdan geçiyor (gerçek örnekte RMS -18,5 → -7,7 dBFS).
- **Yerleşik ses:** Proje sahibi robotik sistem sesini reddetti ve örnekleri dinleyip Enpe kadın 1 + Turbo + yüksek sesi seçti. `ios/Kairos/VoiceEngine/` altında `KadranVoice.swift` (Türkçe düzeltici, akış eşleme, Accelerate ile iSTFT, sabit tohum) ve `OrtBridge.c/.h` (ONNX Runtime C API). Lisans ekranı `LicensesView`. Gizlilik metni güncellendi.
- **ONNX Runtime:** v1.32 telemetriyi varsayılan açık getiriyor; ilk derleme durduruldu, `--no_telemetry` ile yeniden derlendi. CMake önbelleğinde OFF, ikili dosyada telemetri adresi ve ağ API'si yok (strings/nm ile kontrol edildi). Statik çatı yaklaşık 37 MB (cihaz).
- **Doğrulama:** Gerçek iPhone'da birim testi: 2,75 sn ses 0,56 sn'de üretildi. Metin düzeltici testi geçti. Proje sahibi telefonda dinledi: "ses güzel". Uygulama boyutu (Debug) 116 MB.

## 2026-12-22 — Ad Kadran, yeni simge, şirket sonrası yayın planı (Claude) ✓

- Ad Kadran oldu (görünen ad, paket kimliği `studio.eskiz.kadran`, bildirim başlığı, gizlilik metni, mağaza metinleri, yerel web sayfaları). iOS 27'de 25 test geçti.
- Marka çalışması Figma'da (https://www.figma.com/design/gZGdzvaTeap1VK15ITtfiR): felsefe "Tam vaktinde", üç yön (Cetvel, Kadran, Söz), açık/koyu/tonlu hâller, 58 px'e kadar boyut testi. Pano yazısı Inter, çünkü SF Pro için Figma'da Apple lisansı onaylanmamış.
- Proje sahibi **Yön C — Söz, tonlu hâli** seçti. `AppIcon` (açık, koyu, renklendirilmiş) geometriden üretildi (1024, saydamlık yok). Yayın derlemesi başarılı.
- `APP_STORE.md` başına §A (telefonda test adımları ve listesi) ve §B (şirket kurulunca: şirket ve marka, Apple hesabı, kimlik bilgileri, Connect ve yükleme, yayın sonrası) eklendi.
- Web sayfalarındaki "Kadran" adı herkese açık siteye **gönderilmedi**: marka sorgusu bekleniyor.

**Sıradaki:** proje sahibi kendi iPhone'unda §A testlerini yapacak.

## 2026-12-22 — Gizlilik sayfası yayında, yayın kararları (Claude) ✓

- Güncel gizlilik politikası (KVKK e-posta bölümü, Apple'ın işlediği veriler) `beratoprak/kairos-destek` deposuna gönderildi (02eb225). Canlı sayfada doğrulandı.
- Proje sahibinin kararları KURALLAR'a işlendi: ad değişecek, şirket kurulmadan yayın yok, Eskiz kurumsal hesabı önerildi.
- Sıradaki: proje sahibi kendi iPhone'unda test edecek (adımlar sohbette verildi, kabul listesi `APP_STORE.md` §8). Yeni ad seçilince ad ve metinler güncellenecek.

## 2026-12-22 — Cam kararı, yayın düzeni, test sağlamlaştırma (Claude) ✓

- Proje sahibi simülatör önizlemesine ve karşılaştırma görüntüsüne (`ios/appstore/cam-karsilastirma.png`) bakarak sistem düğmelerindeki cam görünümünü kabul etti → KURALLAR değişiklik geçmişi.
- Yayın düzeni (bireysel hesap, proje sahibi "Developer" rolünde, imza ve TestFlight hesap sahibinde) KURALLAR'a işlendi. Debug paket kimliği `studio.eskiz.kairos.dev` oldu, Release `studio.eskiz.kairos` olarak kaldı (doğrulandı).
- Aralıklı başarısız olan iki test sağlamlaştırıldı: "Tümünü sil" onayı yeniden deneniyor, izin penceresi 5 sn bekleniyor.
- **iOS 27.3 ve iOS 18.6 (sıfır kurulum): 16 birim + 9 arayüz testi geçti.**
- **Açık (proje sahibinde):** veri sorumlusu ve telif kimin adına (Eskiz Studio şirket değil: telif satırı, "Yayıncı" ve gizlilik metni gerçek kişi adıyla güncellenecek), uygulama adı (marka riski), arkadaşın GitHub'a eklenmesi.

## 2026-12-22 — iOS 27 testleri, iOS 27'ye özel hata düzeltmesi, marka sorgusu (Claude) ✓

- iOS 27.3 simülatörü indi. İlk çalıştırmada 9 arayüz testinden 5'i başarısız oldu.
- **Gerçek hata (düzeltildi):** iOS 26 ve sonrasında klavyedeki "Bitti" çubuğu içeriğin üstünde yüzüyor ve "Ekle"/"Kaydet" düğmesinin alt yarısını kapatıyordu. Klavye açıkken düğmeye basınca hatırlatma kaydedilmiyordu. `ReminderEditor.keyboardBarClearance`: klavye açıkken düğme çubuğun üstüne alınıyor (sadece iOS 26+). Görünüm değişmedi.
- Test uyumu: iOS 26+ onay menüsünde "Vazgeç" düğmesi yok (dışarı dokunarak kapanıyor), "Tümünü sil" onayı iki kez listeleniyor → `dismissDialog`, `firstMatch`.
- Sonuç: **iOS 27.3 (iPhone 18 Pro Max) ve iOS 18.6 (iPhone 16 Pro Max): 16 birim + 9 arayüz testi geçti**, erişilebilirlik denetimi temiz.
- **Cam efekti:** Xcode 27 / iOS 27 SDK ile `UIDesignRequiresCompatibility` artık dikkate alınmıyor. Sistem düğmeleri (editörde "Vazgeç", Ayarlar'da "Bitti", klavyedeki "Bitti") ve klavye cam görünümde. KURALLAR §2.1 ile çelişiyor → proje sahibine soruldu, karar bekleniyor.
- Mağaza görüntüleri iOS 27.3'te yeniden çekildi (1320×2868, 09:41, tam pil): `ios/appstore/ekran-6.9/`.
- TÜRKPATENT sorgusu (`~/Downloads/turkpatent-trademark-20261222-0519.xlsx`, 56 kayıt): sınıf 9'da 2020/69792 "kairos" (Hirschmann, tescilli), sınıf 42'de 2007/12159 "kairos" (Kalite Sistem Danışmanlık, tescilli). Ad değişikliği önerildi, karar proje sahibinde. Ayrıntı `APP_STORE.md` §6a.

## 2026-12-22 — Apple ve Türk hukuku uyum denetimi, mağaza metinleri (Claude) ✓

- Apple yönergeleri (son güncelleme 16 Ekim 2026) tarandı: 4.3(b) (hatırlatıcı/zamanlayıcı kalabalık kategori), 2.3.1(a) (inceleme notunda özellikler), 2.5.19 (gizli özellik yok; DEBUG kodu Release'te yok), 2.3.7, yeni yaş derecelendirmesi soruları.
- "KAIROS" adı App Store'da alınmış ("KAIROS - Focus & App Blocker"). Önerilen ad: "KAIROS: Sesli Hatırlatıcı". Yedekler `ios/appstore/METADATA.md`'de.
- `ios/appstore/METADATA.md`: ad, alt başlık, anahtar kelimeler, tanıtım metni, açıklama, İngilizce inceleme notu, yaş derecelendirmesi, App Privacy ve erişilebilirlik cevapları. Uzunluklar ölçüldü.
- Gizlilik politikası (uygulama içi `PrivacyView` + `docs/gizlilik.html`): eski "hiç veri işlemeyiz" ifadesi destek e-postası nedeniyle KVKK md. 10'a aykırıydı. E-posta bölümü (amaç, hukuki sebep 5/2-c ve f, 1 yıl saklama, md. 11 hakları, 30 gün yanıt) ve Apple'ın işlediği veriler bölümü eklendi. Tasarım değişmedi. **kairos-destek deposuna henüz gönderilmedi**: veri sorumlusu kimliği netleşince gönderilecek.
- `APP_STORE.md` §6a: Türk hukuku risk tablosu (SMK marka, KVKK, 5651 tanıtıcı bilgi, reklam, FSEK, Apple 5.2.1 hesap/fikri mülkiyet).
- Testler: gizlilik ekranı ve erişilebilirlik denetimi testleri geçti (iOS 18.6).

**Proje sahibine sorulanlar:** Eskiz Studio'nun hukuki durumu, developer hesabının türü, e-posta sağlayıcısı, TÜRKPATENT marka sorgusu.

## 2026-12-22 — Xcode 27 ile test ve App Store ekran görüntüleri (Claude) ✓

- Mac güncellendi: macOS 27.3.1, Xcode 27.3. Apple'ın "Xcode 26+" şartı karşılanıyor. iOS 27 simülatörü indiriliyor (henüz bitmedi).
- Xcode 27 ile iOS 18.6 simülatöründe 16 birim + 9 arayüz testi geçti. Imzasız Release derlemesi başarılı.
- Mağaza görüntüleri için yalnızca DEBUG'da bulunan kod: `Clock` (sahte saat, `-KairosDemoClock 09:41`), `ReminderData.demo` (örnek gün, `-KairosDemoData 1`, sadece arayüz testi klasöründe), demo modunda başlık alanında yazım denetimi kapalı. Arayüzdeki "şimdi" okumaları `Clock.now` üzerinden geçiyor; yayın sürümünde bu her zaman gerçek saat. Release ikili dosyasında demo metinleri olmadığı doğrulandı.
- `StoreScreenshots` testi (`ReminderFlowTests.swift` sonunda) yalnızca `TEST_RUNNER_KAIROS_STORE_SHOTS=<klasör>` verilince çalışır, yoksa atlanır.
- 6,9 inç (1320×2868) görüntüler: `ios/appstore/ekran-6.9/` (Bugün, Yeni hatırlatma, Yakında, Bugün koyu, Ayarlar, Biten). Durum çubuğu 09:41, tam şarj.
- Developer hesabında proje sahibinin rolü "Customer Support"; yükleme için Admin ya da App Manager + sertifika erişimi gerekiyor (hesap sahibi düzeltecek).

**Açık:** iOS 27 simülatöründe yeniden test ve cam görünümü kontrolü, görüntülerin iOS 27'de yeniden çekilmesi, fiziksel iPhone testi, App Store Connect kaydı.

## 2026-12-22 — Gizlilik ve destek sayfaları yayında (Claude) ✓

- Destek e-postası (proje sahibi): eskiz@eskizstudio.com.tr — sayfalara, uygulama içi gizlilik metnine ve Ayarlar > Hakkında > Destek'e eklendi; gizlilik ekranında "Web’de aç" bağlantısı.
- Herkese açık ayrı depo `beratoprak/kairos-destek` (yalnızca sayfalar, uygulama kodu yok) + GitHub Pages: https://beratoprak.github.io/kairos-destek/gizlilik.html · /destek.html · / — üçü de 200 döndü, mailto bağlantısı doğrulandı.
- Xcode: App Store'daki sürüm 27.3, macOS 26.6 istiyor; bu Mac 26.5.2. macOS Tahoe 26.7.5 güncellemesi mevcut (yeniden başlatma gerekir) — proje sahibi yapacak; sonrasında `mas upgrade 497799835` ile Xcode güncellenir (`mas` kuruldu).
- Testler: 16 birim + 9 arayüz geçti.

## 2026-12-22 — iPhone işleyiş ve yasal hazırlık (Claude) ✓

**Yapılanlar**
- Sesli okuma varsayılan açık; Ayarlar'da konuşan ses (ad + kalite) ve daha doğal ses indirme yolu.
- Bildirimde başlık + "Saat HH:mm" (Ayarlar'dan gizlenebilir); "Tamamlandı" / "15 dk ertele" düğmeleri uygulama açılmadan çalışır (`AppDelegate`, `ReminderStore.handle`).
- Tekrar: Her gün / Hafta içi / Her hafta / Her ay. Tekrarlayan hatırlatma tamamlanınca geçmişe kopya yazılır, kendisi sonraki tekrara kayar; geri alınabilir.
- Ayarlar: bildirimde başlık, tüm hatırlatmaları sil, uygulama içi tam gizlilik politikası (KVKK dahil). Sheet çubukları düz renk (cam yok).
- Veri: eski dosyalar yeni alanlar olmadan da açılır; 500 karakter sınırı; hatırlatmalar cihaz yedeğine dahil.
- Yasal: `ITSAppUsesNonExemptEncryption = NO`, telif satırı, `PrivacyInfo.xcprivacy` (izleme yok, veri yok, UserDefaults CA92.1). `docs/` altında gizlilik, destek, tanıtım sayfaları (TR + EN). `APP_STORE.md` baştan yazıldı: Connect cevapları, Türkiye mevzuatı, red riskleri, inceleme notu.
- Apple şartı doğrulandı: 28 Nisan 2026'dan beri yükleme için Xcode 26 + iOS 26 SDK gerekli; bu Mac'te Xcode 16.4.

**Doğrulama:** 16 birim + 9 arayüz testi geçti (bildirim içeriği, düğmeler, tekrar hesapları, eski dosya uyumu, toplu silme, geri alma, saat önerisi, varsayılan sesli okuma, tekrar + silme akışı, erişilebilirlik denetimi). İmzasız Release derlemesi alındı; Info.plist ve gizlilik bildirimi pakette doğrulandı.

**Açık:** Xcode 26 güncellemesi, imzalama takımı, `docs/` sayfalarının yayımlanması (GitHub Pages önerisi), fiziksel iPhone testi, App Store Connect kaydı.

## 2026-12-22 — iPhone tasarımı, üçüncü tur (Claude) ✓

**Geri bildirim:** ikinci tur Apple uygulamalarının kopyası gibiydi; istenen Apple kalitesinde ama özgün bir arayüz. Ürün hedefi: ücretsiz, reklamsız, sadece App Store'da yayında olsun.

**Yapılanlar:** Braun çizgisinde yeni kimlik (sinyal sarısı), zaman çizgisi listesi, Sıradaki kartı, kendi Bugün/Yakında/Biten seçicisi, alt siyah "Yeni hatırlatma" düğmesi, kart tabanlı editör, sayfa olarak açılan Ayarlar. `Design.swift`, `ReminderHome.swift`, `ReminderEditor.swift`, `TimeRuler.swift` yeniden yazıldı; testler yeni gezinmeye uyarlandı. Ayrıntı `ios/TASARIM.md`.

**Doğrulama:** 8 arayüz + 3 birim testi geçti, erişilebilirlik denetimi temiz; açık/koyu/en büyük yazı görüntüleri `ios/ekran/`.

**Açık:** fiziksel iPhone testi. Sıradaki: işleyiş, sonra yasal uyum.

## 2026-12-21 — iPhone tasarımı, ikinci tur (Claude) ✓

**Geri bildirim:** siyah-beyaz tasarım bayat ve soluk; Apple estetiği, canlı gerçek renkler, hizalı düğme ve yazılar, ekranı dolduran düzen.

**Yapılanlar**
- Gezinme sekme çubuğundan Hatırlatıcılar düzenine geçti: ana ekranda 2×2 özet kartı + Gecikmiş/Bugün listeleri; kartlar Tümü, Gecikmiş, Yakında, Tamamlanan listelerini açar; Ayarlar sağ üstte; "+ Yeni Hatırlatma" sol altta.
- Renkler iOS sistem renkleri (ayrıntı `ios/TASARIM.md`). Yazıda kullanılan mavi ve gri, kontrast için Apple'ın koyu tonları.
- Editör gruplu forma taşındı (renkli simgeli bölümler, eşit genişlikte düğmeler, takvim görünümü). Ayarlar renkli simgeli satırlar.
- Hizalar ekran görüntüsü üzerinden ölçülüp düzeltildi: tarih, kartlar, başlıklar aynı kenarda; ayırıcı çizgiler metinle başlıyor.

**Doğrulama:** 8 arayüz + 3 birim testi geçti, erişilebilirlik denetimi temiz. Ekran görüntüleri `ios/ekran/`.

**Açık:** fiziksel iPhone testi. Sıradaki: işleyiş, sonra yasal uyum.

## 2026-12-21 — iPhone tasarımı yeniden yapıldı (Claude) ✓

**Kararlar (proje sahibi):** "gerçek renkler" — tüm özel renkler kaldırıldı, iOS sistem renkleri; SF Pro + New York; saat cetveli; önce iPhone.

**Yapılanlar**
- `ios/Kairos/Design.swift` (yeni): sistem renkleri, yazı, New York büyük başlıklar, ortak düğme stilleri. Özel renk dosyaları (Canvas, Paper, Ink, MutedInk, Rule, Overdue) silindi; AccentColor siyah/beyaz.
- `ios/Kairos/TimeRuler.swift` (yeni): saat cetveli — kaydırma, süzülme, 5 dk'ya oturma, çeyrekte titreşim, VoiceOver.
- `ios/Kairos/ReminderEditor.swift` (yeni): §2.8b düzeni, Sabah/Öğle/Akşam/Gece, Bugün/Yarın/takvim, son seçilen saat önerisi (`TimeSuggestion`, §1.7), düzenlemede Sil.
- `ios/Kairos/ReminderHome.swift`: listeler, satır, kaydırma ve basılı tutma menüleri, tamamlama animasyonu, Geri al şeridi, boş durumlar, Ayarlar.
- `ReminderStore.swift`: son seçilen saat, ertele, geri al.
- Arayüz testleri yeni tasarıma göre yeniden yazıldı; ekran görüntüleri `ios/ekran/`.

**Doğrulama:** Xcode 16.4, iPhone 16 Pro simülatörü (iOS 18.6): 8 arayüz + 3 birim testi geçti; Apple erişilebilirlik denetimi (kontrast dahil) temiz. Açık, koyu ve en büyük yazı boyutunun görüntüleri incelendi.

**Açık:** fiziksel iPhone testi yok. Sıradaki: işleyiş (sesli okuma varsayılan açık, bildirim akışı, ayarlar) ve yasal uyum (Apple + Türkiye).

## 2026-12-21 — iPhone görsel kimliği ve işleyiş testleri

- [iOS tasarım kararları](ios/TASARIM.md) kaydedildi. New York bölüm başlıkları, SF Pro görev ve kontrol metinleri, açık sis grisi ve koyu grafit zeminler, çelik mavisi eylem rengi. Açık ve koyu paletin proje metin renklerinde en düşük ölçülen kontrast 6,30:1.
- Görev listesi düz satırlara, editör görev metni ve yerleşik gün/saat seçicilerine geçti. Görünür görev seçenekleri menüsü, yerleşik silme onayı ve Bugün/Yarın kısayolları eklendi. Büyük yazıda görev kontrolleri ayrı sırada ve metin tam genişlikte.
- iPhone 16 Pro (iOS 18.6) simülatöründe 6 arayüz ve 3 bildirim testi geçti. Bugün, editör ve Ayarlar erişilebilirlik taramasından geçti. Açık, koyu ve en büyük yazı boyutundaki ekran görüntüleri incelendi. Gönderim öncesi fiziksel cihazda VoiceOver odak sırası, kilit ekranı, sessiz/Odak ve Türkçe ses davranışı bekliyor.
- İmzasız iPhone Release derlemesi ve derleme paketindeki gizlilik manifesti doğrulandı.

## 2026-12-21 — Eskiz Studio için ilk iPhone derlemesi

- `ios/Kairos.xcodeproj` altında bağımsız SwiftUI uygulaması. Bugün, Yakında, Tamamlanan ve Ayarlar sekmeleri, görev ekleme/düzenleme, tamamla/geri aç, sil ve 10 dakika erteleme çalışıyor.
- Görevler uygulamanın yerel dosyasında saklanıyor. Bildirim gövdesinde görev başlığı yer almıyor. Kullanıcı açarsa cihazdaki Türkçe sesle kısa CAF oluşturuluyor ve yerel bildirime bağlanıyor. Ses üretilemezse standart bildirim korunuyor. Ses dosyaları ve görev verisi otomatik yedek dışında.
- Xcode 16.4 ile iPhone hedefinin imzasız Release derlemesi başarılı. iPhone 16 Pro (iOS 18.6) simülatöründe XCUITest geçti. Yeni görev kaydedildi, tamamlandı, tekrar açıldı ve yeniden başlatma sonrası görüldü. Gizlilik manifesti doğrulandı ve Bugün ekranı görsel olarak incelendi.
- Fiziksel iPhone'da ses doğallığı, kilit/sessiz/Odak davranışı ve nihai bildirim zamanı test edilmeli. AlarmKit, Android özelliklerinin iOS eşdeğerleri, mağaza için Xcode/SDK güncellemesi ve Eskiz Studio hesabının imzalama ayarları bu geliştirme derlemesinin sonrasında.
- Geçici paket kimliği `studio.eskiz.kairos`. Apple hesabında kayıt, imza veya TestFlight gönderimi yapılmadı.

## 2026-12-21 — Arayüz revizyonu, sesli görevler ve Eskiz Studio App Store hazırlığı

- Bugün ve Yakında ekranlarında tamamlama, başlık ve saatin sırası düzenlendi. Ekleme düğmesi sağa hizalandı. Kaydet düğmesi editörde kaydırılan alanın dışında. Kaydırma eylemleri ekran okuyucudan da çağrılabilir.
- Görev başlığını okuma seçeneği Ayarlar > Sesli hatırlatmalar bölümüne eklendi. Varsayılan kapalı. Cihazdaki Türkçe ses seçiliyor ve sessiz saatlere uyuluyor. Aynı anda gelen ses talepleri sıraya alınıyor. Özet okunurken görev içeriği kullanılmıyor.
- Kilit ekranı için görev bildirimleri özel olarak işaretlendi. Sistem yedekleri ve aktarım kurallarında veritabanı ile uygulama dosyaları dışarıda bırakıldı. JSON içe aktarma 16 MB ile sınırlandı ve ayarlar veri değiştirilmeden önce ayrıştırılıyor. Görev içeriğini sesli okuma iznini yedek dosyası açamaz. APK önbelleğinde sabit dosya adı kullanılıyor.
- 145 otomatik test başarılı. Compose akışında yarına görev ekleme, tamamlama ve geri açma doğrulandı. 320 dp ve 2× yazı boyutu, ses seçimi, sessiz telefon ve yedek regresyonları geçti. Android Lint hata vermedi, 16 uyarı raporladı. Debug APK üretildi ve paket manifesti kontrol edildi.
- Gerçek telefon bağlı değildi. Türkçe sesin doğallığı, üreticilere özel arka plan davranışı ve uzun görev başlıkları fiziksel cihazda doğrulanacak. Android'de üreticiye özgü açılış yayınlarını alan dışa açık alıcı ayrıca cihaz uyumluluğu ile birlikte gözden geçirilecek.
- Ücretsiz iOS dağıtımı için [App Store yayın hazırlığı](APP_STORE.md) hazırlandı. Bu depoda iOS derlemesi yok. Kurulu Xcode 16.4, App Store gönderimi için gereken sürümün altında. Hesap türü ve Eskiz Studio'nun App Store Connect'teki adı henüz doğrulanmadı.

## 2026-11-19 — 0.1.2: Ses, doğal konuşma, uygulama içi güncelleme ✓
**Test sonucu (0.1.1):** Samsung'da hatırlatma zamanında ve sesli geldi ✓. Xiaomi'de gelmedi (uygulama açılınca geldi) → Xiaomi kısıtı; Xiaomi adımlarının uygulanıp uygulanmadığı bilinmiyor.
**İstekler:** bildirim sesi daha yüksek; sesli özetin robotik sesi yerine düzgün ses; her sürümde APK göndermek yerine uygulama içinde "Güncelle" düğmesi.

**Yapılanlar**
- Yüksek ses: yeni kanal `reminders_loud_v1` (ses alarm düzeyinden). Sadece telefon normal moddayken ve sessiz saatlerde değilken; titreşim/sessizde normal kanal. Ayarlar > Bildirimler > "Hatırlatma sesi": Yüksek (varsayılan) / Normal. Deneme bildirimi de aynı seçimi kullanır
- Doğal ses: `speech/VoiceCatalog.kt` — Google konuşma motoru kuruluysa o; kurulu Türkçe sesler arasından en yüksek kaliteli (aynı kalitede cihazdaki ses önce). Ayarlar > Sesli özet > "Konuşan ses" (dokununca örnek okunur), "Daha doğal ses indir" (Google motoru yoksa Play Store, varsa ses verisi). Manifest'e Google motoru görünürlüğü eklendi
- Uygulama içi güncelleme: `update/UpdateChecker` (GitHub Releases son sürüm, sürüm karşılaştırma, sadece https APK), `UpdateInstaller` (indirme + PackageInstaller oturumu + onay ekranı; imza Android tarafından denetlenir), `UpdateManager` (durum). Bugün'de "Yeni sürüm hazır · Güncelle / Sonra" şeridi; Ayarlar > Güncellemeler: sürüm, "Güncellemeleri denetle", "Açılışta denetle". Kurulum izni yoksa önce izin ekranı açılır. Depo: `BuildConfig.UPDATE_REPO = "beratoprak/kairos"` (henüz oluşturulmadı)
- İzinler: INTERNET, REQUEST_INSTALL_PACKAGES
- Deneme bildirimi ayarları artık ana iş parçacığını bekletmeden okunuyor

**Doğrulama** — 139 test ✓, lint temiz ✓, imza aynı (v2+v3) ✓
- `UpdateCheckerTest` (3), yüksek ses kanalı testi (alarm düzeyi; titreşimde/sessiz saatte normal kanal), varsayılanlar testi güncellendi

**Açık**
- ~~GitHub deposu~~ → açıldı (herkese açık, kod + APK; GPL şartı nedeniyle). v0.1.2 yayında; canlı API yanıtı ve indirilen APK'nın yerel dosyayla birebir aynı olduğu doğrulandı. Commit'lerdeki gerçek e-posta GitHub gizli adresiyle değiştirildi
- Xiaomi: test telefonunda adımlar uygulandı mı bilinmiyor; gerekirse "alarm saati modu" (setAlarmClock) önerilecek — KURALLAR §3.4 değişikliği, onay gerekir
- Gerçek ses kalitesi ve güncelleme akışı cihazda denenmedi

## 2026-11-19 — 0.1.1: Test kullanıcısı geri bildirimi ✓
**Geri bildirim:** (1) yazı alanı daha büyük ve ortada olsun, saat üstte olsun, asla taşma olmasın; (2) 5 dk sonraya kurulan hatırlatmanın bildirimi hiç gelmiyor, sadece uygulamaya girilince ve sessiz geliyor.

**Teşhis (2):** cihaz bilgisi henüz yok. En olası sebep: Android 14+'da "Alarmlar ve hatırlatıcılar" izni varsayılan KAPALI; izin yoksa uygulama yaklaşık zamanlı alarma geçiyor ve sistem bunu uygulama açılana kadar bekletebiliyor. İkinci olasılık: Xiaomi/Oppo/Vivo/Huawei'nin "otomatik başlatma" kısıtı ve dışarıdan yüklenen uygulamalarda sessiz kanal.

**Yapılanlar**
- Ekleme sayfası: Saat en üstte → Gün → ortada büyük (en az 3 satır, 120 dp) çok satırlı yazı alanı → seçenekler → düğmeler. Klavye kendiliğinden açılmıyor (saat görünür kalsın)
- Taşma: büyük saat sığmazsa küçülür; gün/gün dilimi düğmeleri sığmazsa alt satıra geçer; sabit yükseklikler kaldırıldı; Bugün satırı dar ekranda saati başlığın üstüne alır; liste başlıkları artık "…" ile kesilmiyor; Ayarlar satırları ve izin satırları büyük yazıda alt alta diziliyor; tema seçici sarılıyor; alt menü çok büyük yazıda sadece ikon (ad ekran okuyucuya söylenir); saat cetveli rakamları sabit boyutta
- Bildirim: yeni ses+titreşim tanımlı kanallar (`reminders_v2`, `lead_v2`, yüksek önem), eski kanallar silinir
- Kayıttan sonra izin penceresi: bildirim ya da "Alarmlar ve hatırlatıcılar" kapalıysa nedenini anlatır ("İzni aç" / "Şimdi değil"), açılışta en fazla bir kez
- Ayarlar > Bildirimler > **Deneme bildirimi**: 1 dk sonra, gerçek alarm yolu ve aynı kanal
- Xiaomi, Oppo/Realme/OnePlus, Vivo, Huawei: "otomatik başlatma" ekranına doğrudan kısayol (yoksa rehber)
- Uyarı şeridi metni düzeltildi ("birkaç dakika gecikebilir" → "geç gelebilir; uygulama kapalıyken hiç gelmeyebilir")

**Doğrulama** — 134 test ✓, lint temiz ✓, imza aynı anahtar (v2+v3) ✓
- `OverflowTest` (5): 320 dp + 2× yazıda Bugün, Yakında, Ayarlar, Ekle, İlk açılış; kısaltma, kelime bölünmesi, tek satır kesilmesi, sağdan taşma aranıyor
- `ReminderFlowTest` +2: hatırlatma kanalı yüksek önemde, sesli, titreşimli, eski kanal silinmiş; deneme bildirimi gerçek alarm yolundan geliyor

**Açık:** test kullanıcısının telefonu **Xiaomi** (proje sahibi bildirdi; model ve Android/HyperOS sürümü bilinmiyor). Xiaomi'de otomatik başlatma kapalı + yeni uygulamalarda kayan bildirim/ses kapalı gelmesi belirtiyle birebir uyuşuyor. Proje sahibine Xiaomi'ye özel kurulum adımları verildi; düzeltmenin cihazda işe yaradığı henüz doğrulanmadı.

## 2026-11-19 — Simge ve kurulabilir APK ✓
**Yapılanlar**
- Proje sahibinin monokrom simgesi birebir alındı (ön plan, arka plan, tek renkli tema katmanı); bildirim çubuğu simgesi aynı işaretten
- `IconMaskTest`: daire / yuvarlatılmış kare / kare maske, tema katmanı ve durum çubuğu önizlemesi → `app/screenshots/ikon_maskeler.png`
- Yayın imzası: `~/.kairos-keys/kairos-release.p12` (RSA 4096, 30 yıl). Gradle anahtarı oradan okur; dosya yoksa release imzasız çıkar
- Release: R8 kod küçültme + kaynak küçültme, v2 + v3 imza
- `dist/Kairos-0.1.0.apk` (git dışı)

**Doğrulama**
- Temiz derleme: 127 test geçti ✓, lint hatası yok ✓
- `apksigner verify`: v2 ve v3 imza geçerli ✓; `zipalign` uygun ✓; paket `app.kairos`, sürüm 0.1.0 (1), targetSdk 36 ✓
- Not: proje sahibinin simge dosyasındaki işaret 46×46 birim; kendi tasarım belgesi "en az 48" diyor. Çizime dokunulmadı, proje sahibine bildirildi

**Tasarım belgesi (`kairos-android-design-spec.md`):** proje sahibi sadece simge için verdiğini açıkladı. Belgeden yalnızca simge dosyaları kullanıldı; arayüz tasarımına hiçbir değişiklik yapılmadı ve yapılmayacak.

## 2026-11-19 — Karar uygulandı: veriler normal alanda
**Proje sahibi kararları:** "ding" sesi yok, pil için tek dokunuşlu izin yok (kodda zaten yoktu), veriler normal alana taşınsın.
**Yapılanlar**
- `KairosDatabase` ve `SettingsStore` artık Android'in normal (şifreyle korunan) alanında; "cihaz korumalı" alan kullanılmıyor
- Manifest: tüm `directBootAware` kaldırıldı, `LOCKED_BOOT_COMPLETED` dinlenmiyor
- `RescheduleReceiver`: yeniden kurma kilit ilk kez açılınca; o arada kaçanlar tek seferlik sessiz "Kaçırıldı" bildirimi
- KURALLAR §3.5 güncellendi, §3.8–3.9 eklendi (pil izni yok, ding yok)
- Uygulama hiç kurulmadığı için eski konumdan veri taşıma gerekmedi
**Doğrulama** — 126 test geçti ✓, lint temiz
- Yeni test `missedWhileOffIsShownOnceAfterUnlock`: kilit açılınca kaçan hatırlatma "Kaçırıldı" olarak sessiz kanalda bir kez geliyor; ikinci yeniden başlatmada tekrar gelmiyor

## 2026-11-19 — Adım 10: Yedekleme ve son kontroller ✓
**Yapılanlar**
- `backup/BackupCodec.kt`: okunabilir JSON yedek biçimi (`kairos-backup`, sürüm 1): tüm hatırlatmalar (tamamlananlar dahil) ve tüm ayarlar. Bozuk dosya, başka uygulamanın dosyası, daha yeni sürümün yedeği ve geçersiz hatırlatma için anlaşılır Türkçe hata mesajları
- `backup/BackupManager.kt`: kullanıcının seçtiği dosyaya yazar / dosyadan okur (Android dosya seçici). Sunucu, hesap yok
- Geri yükleme **onay penceresiyle**: yedek tarihi, yedekteki ve telefondaki hatırlatma sayısı, "geri alınamaz" uyarısı. Hatırlatmalar tek veritabanı işleminde değişir; alarmlar ve sesli özet yeniden kurulur; ilk açılış ekranı tekrar gösterilmez
- Ayarlar > **Veri** bölümü: "Yedeği dışa aktar" (önerilen ad `kairos-yedek-2026-11-19.json`), "Yedekten geri yükle"
- Yanlış olabilecek bir hata mesajı düzeltildi ("hiçbir şey değiştirilmedi" yerine doğru ifade)

**Doğrulama**
- 125 testin hepsi geçti ✓
- `BackupTest` (2): hatalı dosyalar reddediliyor; tam döngü: 3 hatırlatma + ayarlar dışa aktarılır → her şey silinip değiştirilir → geri yüklenince hatırlatmalar (önem, tekrar, tamamlanma), tema, özet ayarları ve 3 alarm (2 hatırlatma + özet) geri geliyor
- Lint: hata yok ✓
- Küçültülmüş (R8) release derlemesi başarılı ✓; veritabanı, alıcılar ve özet servisi APK'da duruyor. Release sürümü cihazda çalıştırılmadı

## Sürüm 1 — genel durum (2026-11-19)
- 10 adımın tamamı kodlandı, 125 otomatik test geçiyor
- **Doğrulanmayan:** gerçek dokunmatik ekran (kaydırma, cetvel sürükleme), gerçek bildirimlerin görünümü, gerçek Türkçe ses, Android izin pencereleri, üretici (Samsung/Xiaomi) davranışları, release sürümünün çalışması
- **Proje sahibinin kararları (2026-11-19):** "ding" sesi YOK, pil için tek dokunuşlu izin YOK (KURALLAR §3.8–3.9'a işlendi; kodda zaten böyle, değişiklik gerekmedi)
- **Depolama kararı (2026-11-19):** veriler normal, şifreyle korunan alana taşındı (aşağıdaki kayda bakın)
- Git: ilk commit atıldı; push yok

## 2026-11-19 — Adım 9: İlk açılış ve güvenilirlik ✓
**Yapılanlar**
- `reliability/Reliability.kt` (reReminder'dan): bildirim izni, kesin alarm izni, pil kısıtlaması, üretici tespiti (Xiaomi, Samsung, Huawei, OnePlus… önek eşleşmesiyle; "Micromax" Xiaomi sanılmıyor), dontkillmyapp.com rehber bağlantısı, cihazın açabildiği ilk ayar ekranını açma
- **Karar:** pil için `REQUEST_IGNORE_BATTERY_OPTIMIZATIONS` (tek dokunuşla sistem penceresi) KULLANILMADI; Google Play bu izni sınırlıyor ve kurallarda yok. Uygulamanın ayar sayfası açılıyor ("Pil > Kısıtlamasız"). İstenirse proje sahibine sorulacak
- `reliability/ReliabilityUi.kt`: izin listesi (her satırda ne işe yaradığı + "Açık" ya da düğme). Zorunlu izinler dolu düğme, isteğe bağlı olanlar (pil, üretici rehberi) çerçeveli düğme: öne itilmiyor
- `ui/onboarding/OnboardingScreen.kt`: tek ekranlık ilk açılış. İzinler istenir ama **hiçbiri zorunlu değil**, "Başla" her zaman çalışır. Sesli özet sorusu: **"Hayır" seçili gelir**, "Evet, 08:00'de" seçilebilir; soru bir daha sorulmaz
- Bildirim izni: sistem penceresi; kalıcı reddedildiyse uygulamanın bildirim ayarları açılır. İzin durumu kullanıcı ayarlardan dönünce yenilenir
- Ayarlar > **Güvenilirlik** bölümü: hatırlatmaları engelleyen bir sorun varsa en üstte, yoksa en altta
- Bugün ekranında **uyarı şeridi**: sadece bildirim ya da kesin alarm izni kapalıysa; "Aç" ve "Kapat". Kapatılınca aynı sorun için bir daha gösterilmez (yeni bir sorun çıkarsa bir kez gösterilir)
- `TimeText.timeWithLocative`: doğru Türkçe bulunma eki ("08:00'de", "09:00'da", "13:00'te", "06:40'ta")

**Doğrulama** — 123 testin hepsi geçti ✓, lint'te hata yok
- `ReliabilityTest` (4): üretici tespiti, engelleyici durumlar (pil ve üretici engelleyici değil), uyarı imzası, Türkçe ekler
- `OnboardingTest` (4): cevap vermeden Başla → özet KAPALI; "Evet" → açık; açık ve koyu ekran görüntüsü

**Açık konular**
- İzin pencereleri ve Android ayar ekranlarına geçiş gerçek cihazda denenmedi
- Bildirim izni artık isteniyor: Android 13+ telefonlarda bildirimler görünür hâle geldi

## 2026-11-19 — Adım 8: Günlük sesli özet ✓
**Yapılanlar**
- `speech/BriefPlanner.kt`: bir sonraki özet anı (seçili günler, hafta sonu ayrı saat) ve karar (oku / yaz / hiçbir şey)
- `speech/BriefScheduler.kt`: tek kesin alarm; her çalışmadan sonra ertesi gün kurulur. Özet **kapalıysa alarm yok** (KURALLAR §1.4)
- `speech/BriefReceiver.kt`: bugünkü ve (istenirse) gecikmiş sayıyı hesaplar → `BriefText` cümlesi → telefon normalse okur; sessiz/titreşim/Rahatsız Etmeyin açıksa kullanıcının seçimine göre yazılı bildirim / yine de oku / hiçbir şey. Hatırlatma yoksa ve "Sessiz kal" seçiliyse hiçbir şey olmaz
- `speech/BriefSpeaker.kt` (reReminder AlertPlayer'dan): Türkçe TTS, seçilen ses kanalı (bildirim / medya / alarm) ve hız, okurken müziği geçici kısar, bitince her şeyi kapatır, en geç 30 sn'de kendini kapatır
- `speech/DailyBriefService.kt` (reReminder AlertSoundService'ten): okuma birkaç saniyelik `systemExempted` ön plan servisinde (Android arka plandaki sesi kısabilir). Servis başlatılamazsa ya da telefonda Türkçe ses yoksa cümle **sessiz bildirim** olarak gösterilir (Türkçe ses yoksa nasıl yükleneceği de yazar)
- Bildirim kanalları: "Günlük özet" (sessiz, yazılı hâl), "Sesli okuma" (en düşük önem, okuma sırasında gösterge)
- Ayarlar'daki **Dinle** düğmesi çalışıyor: örnek cümleyi seçili ses ve hızla okur; Türkçe ses yoksa uyarır ve metin okuma ayarlarını açar
- Özet ayarı her değiştiğinde alarm yeniden kurulur; yeniden başlatma / saat dilimi değişiminde de
- Manifest: FOREGROUND_SERVICE, FOREGROUND_SERVICE_SYSTEM_EXEMPTED, TTS motoru görünürlüğü (`<queries>`), alıcı ve servis
- Lint'in bulduğu hata düzeltildi: `grafit_ground` rengi sadece gece klasöründeydi (bazı cihazlarda çökme riski)

**Doğrulama** — 115 testin hepsi geçti ✓, lint'te hata yok
- `BriefPlannerTest` (6): varsayılan kapalıyken alarm yok, gün/saat hesapları, hafta sonu saati, kararlar
- `BriefFlowTest` (6, Robolectric, gerçek Android bileşenleri): kullanıcı açmadıkça alarm kurulmuyor; açınca kuruluyor, kapatınca iptal; titreşimde yazılı özet geliyor ve **hatırlatma içeriği yok**; normal modda okuma servisi başlıyor; "Hiçbir şey yapma" seçiliyse hiçbir şey olmuyor; hatırlatma yokken sessiz kalıp ertesi güne kuruluyor

**Açık konular**
- Gerçek sesli okuma (TTS motoru) test ortamında çalıştırılamaz; gerçek cihazda dinlenmeli
- Okumadan önce kısa bir "ding" sesi araştırma raporunda vardı; eklenmedi (gerekirse sorulacak)
- Lint, kütüphanelerin daha yeni sürümlerini öneriyor (Kotlin 2.4, AGP 9.5, Compose BOM 2026.09 vb.). Toplu güncelleme ayrı bir iş olarak yapılmalı

## 2026-11-19 — Adım 7: Ayarlar ekranı ✓
**Yapılanlar**
- `ui/settings/SettingsScreen.kt`: tüm bölümler
  - **Günlük sesli özet:** ana anahtar (varsayılan KAPALI). Açılınca alt seçenekler görünür: saat, günler (her gün ayrı seçilir), hafta sonu farklı saat, örnek cümle + Dinle düğmesi (Adım 8'de bağlanacak, şimdilik gizli), gecikmişleri de söyle, hatırlatma yoksa (Sessiz kal / "Hatırlatmanız yok" de), telefon sessizdeyken (Sadece bildirim / Yine de konuş / Hiçbir şey yapma), ses (Bildirim / Medya / Alarm), konuşma hızı (Yavaş / Normal / Hızlı)
  - **Yeni hatırlatma:** varsayılan saat (Son kullanılan / Sabit saat), Sabah·Öğle·Akşam·Gece saatleri, önceden hatırlat varsayılanı
  - **Bildirimler:** erteleme süresi (bildirim düğmesine de yansır), sessiz saatler + başlangıç/bitiş, ses ve titreşim → Android'in uygulama bildirim ayarları
  - **Liste:** sağa / sola kaydırınca (Tamamla / Ertele / Sil / Hiçbir şey), tamamlananları sil (Hiçbir zaman (varsayılan) / 7 / 30 / 90 gün)
  - **Görünüm:** tema seçici, açık/koyu/telefonla aynı, saat biçimi 24/12, haftanın ilk günü
  - **Hakkında:** sürüm, lisans
- Henüz çalışmayan özelliklerin ayarı gösterilmiyor (ısrarcı mod v1.1'de)
- Kendi anahtar (switch) bileşeni: açıkken ana renk dolu, kapalıyken ince çerçeve; satırın tamamı dokunulabilir, ekran okuyucuda "anahtar"
- `speech/BriefText.kt`: özet cümlesi ("Günaydın. Bugün 4 hatırlatmanız var."); saate göre selam; içerik asla yok; yoksa ve "Sessiz kal" seçiliyse hiç konuşmaz
- `ui/settings/SettingsText.kt`: tüm seçeneklerin Türkçe adları
- Taş koyu temada seçim dairesi zemine karışıyordu → seçili olmayan dairelere belirgin kenar eklendi (Adım 2 notu kapandı)
- "Tamamlananları sil" ayarı açıksa uygulama açılışında uygulanıyor
- `MainActivity` artık tüm ayarları dinliyor; ayar değişiklikleri `SettingsStore.update` ile

**Doğrulama** — 103 testin hepsi geçti ✓
- `BriefTextTest` (7): sadece sayı, gecikmiş sadece istenirse, yoksa sessiz, selam saate göre, gün etiketleri
- `SettingsScreenshotTest` (3): varsayılan, özet açık, Taş koyu → `app/screenshots/ayarlar_tam_*.png`

**Açık konular**
- Sesli özet açılabiliyor ama henüz zamanlanmıyor/okunmuyor (Adım 8)

## 2026-11-19 — Adım 6: Hatırlatma ekleme ✓
**Yapılanlar**
- `ui/editor/EditorDraft.kt` (`EditorLogic`): taslak durumu ve saf kurallar
  - Yeni hatırlatma: son seçilen saat; bugün ve saat geçtiyse bir sonraki tam saat; "Son seçtiğiniz saat" açıklaması
  - Gün değişince: saate dokunulmadıysa öneri yeniden hesaplanır (bugün 16:00 → yarın 12:00); dokunulduysa saat korunur, sadece geçmişe düşerse ileri alınır
  - Gün çipleri: Bugün · Yarın · Cumartesi (cuma–pazar arasıysa Pazartesi) · Tarih
  - Tekrar seçenekleri: **Tekrar yok** (varsayılan) · Her gün · Hafta içi · Her <gün> · Her ayın <N>'i (gün sabitlenir; Adım 3'teki kayma notu çözüldü) · Her yıl
  - Önceden hatırlat: Yok (varsayılan) · 5 dk · 15 dk · 30 dk · 1 saat · 1 gün
- `ui/editor/TimeRuler.kt`: **saat cetveli** (imza). Kadran bölmeleri (saat başı uzun, yarım orta, çeyrek kısa), ortada pirinç ibre ve üçgen, 5 dakikalık adımlar, çeyrek saatlerde hafif titreşim, ekran okuyucu için kaydırıcı. İbre seçili saatin rakamını kesmesin diye rakam hizasında aralıklı
- `ui/editor/EditorSheet.kt`: alt sayfa. Metin alanı (yeni eklemede klavye kendiliğinden açılır, klavyedeki Tamam ile kaydedilir), büyük saat (dokununca saat yazma penceresi), cetvel, Sabah/Öğle/Akşam kısayolları (Ayarlar'daki saatlerle), geçmiş saat uyarısı, Tekrar/Önceden hatırlat/Önem, Vazgeç (yeni) / Sil (düzenleme), Kaydet (metin boşken pasif). Takvim ve saat pencereleri KAİROS renkleriyle
- Ana ekrana bağlandı: "Hatırlatma ekle" sayfayı açar; Bugün/Yakında'da satıra dokununca düzenleme açılır. Kaydedince alt mesaj: "Kaydedildi · Yarın, 12:00" (düzenlemede Geri al ile)
- **Kaydedilen saat bir sonraki eklemede varsayılan olur** (`settings.rememberUsedMinute`)

**Doğrulama** — 93 testin hepsi geçti ✓
- `EditorLogicTest` (11): varsayılanlar kapalı, son kullanılan saat, gün değişimi kuralları, gün çipleri, tekrar seçenekleri, cetvel adımları ve sınırları, geçmiş uyarısı
- `LastUsedTimeFlowTest` (2, gerçek uygulama nesneleriyle): **yarın 12:00 kaydedilir → sonraki eklemede 12:00 gelir** (proje sahibinin örneği); düzenleme kaydı günceller
- `EditorScreenshotTest` (3): Banker açık, Grafit koyu, boş taslak (Lacivert) → `app/screenshots/ekle_*.png`
- Görüntüde bulunan kusur düzeltildi: pirinç ibre seçili saatin rakamını ortadan bölüyordu

**Açık konular**
- "Özel…" tekrar ekranı (örn. 3 haftada bir salı+perşembe) yok; veri katmanı destekliyor, arayüz eksik
- Cetvel sürükleme, alt sayfa ve takvim/saat pencereleri gerçek dokunmatik ekranda denenmedi
- Takvim penceresinin dili telefonun diline göre gelir (Türkçe telefonda Türkçe)

## 2026-11-19 — Adım 5: Ana ekranlar ✓
**Yapılanlar**
- `ui/components/KairosIcons.kt`: kendi ince çizgili ikon seti (Bugün, Yakında, Onay, Ayarlar, Artı, Zil, Tekrar, Ertele, Sil, Geri aç). Hazır Material ikon paketi kullanılmadı
- `ui/components/Common.kt`: bölüm etiketi (Türkçe büyük harf: i → İ), birincil düğme, tamamlama dairesi (44 dp dokunma alanı), ince çizgi, boş liste notu
- `ui/home/HomeUi.kt` (`HomeUiBuilder`): kayıtları ekran satırlarına çeviren saf mantık. "Sıradaki · 38 dk sonra", "Ertelendi · 12:10", tekrar açıklaması, gecikmiş "Dün, 17:00", özet satırı ("3 hatırlatma · 1 gecikmiş" / "Bugün için hatırlatma yok" / "Bugünkü hatırlatmalar tamamlandı"). Bugün tamamlananlar üstü çizili olarak listede kalır
- `util/RecurrenceText.kt`: "Her gün", "Hafta içi", "Her pazartesi, perşembe", "2 haftada bir cuma", "Her ayın 15'i", "Her ayın son cuma"; Türkçe ek uyumu (1'i, 2'si, 3'ü, 6'sı, 9'u, 10'u)
- `ui/home/HomeViewModel.kt`: dakika başında kendini yeniler; tamamla / geri aç / sil / ertele; her işlemde **Geri al** mesajı (tekrarlayan tamamlanınca "Sonraki: Perşembe")
- `ui/home/TodayScreen.kt`, `ListScreens.kt` (Yakında: Yarın / Bu hafta / Daha sonra; Tamamlanan: "Geri aç"), `ReminderRows.kt` (saat sütunlu satır, gecikmiş kartı, kaydırma)
- Kaydırma: sağ = Tamamla, sol = Ertele (varsayılan; Ayarlar'dan değişecek). Ertele kaydırması erteleme seçenekleri sayfasını açar (Birazdan / 1 saat sonra / Bu akşam / Yarın sabah)
- `ui/home/HomeScreen.kt`: alt menü (seçili sekmede pirinç çizgi), "Hatırlatma ekle" düğmesi, geri tuşu Bugün'e döner
- `ui/settings/SettingsScreen.kt`: GEÇİCİ, sadece tema bölümü (Adım 7'de tamamlanacak)
- Geçici `ThemePreviewScreen` ve `ThemeScreenshotTest` silindi; yerine `HomeScreenshotTest`

**Doğrulama** — 77 testin hepsi geçti ✓
- `HomeUiBuilderTest` (6): taslaktaki Bugün ekranı birebir, özet metinleri, Yakında grupları, 12 saat sıralaması, tekrar metinleri ve Türkçe ekler
- `HomeScreenshotTest` (10): Bugün (6 tema hâli), Yakında, Tamamlanan, Ayarlar, boş Bugün → `app/screenshots/`
- Ekran görüntüsünde bulunan hata düzeltildi: kaydırma arka planı satır dururken kenarlardan koyu şerit olarak görünüyordu

**Notlar**
- "Hatırlatma ekle" düğmesi şimdilik bir şey yapmıyor (Adım 6)
- Satıra dokununca düzenleme açılması Adım 6'da eklenecek
- Kaydırma ve geri al gerçek dokunmatik ekranda denenmedi (cihaz yok)

## 2026-11-19 — Adım 4: Alarm ve bildirim altyapısı ✓
**Yapılanlar**
- `alarm/AlarmPlanner.kt`: hangi alarmın ne zaman kurulacağını hesaplayan saf mantık (asıl alarm, opsiyonel önceden hatırlatma, erteleme; geçmiş saat için alarm yok; eski/geçersiz alarmı tanıma)
- `alarm/AlarmScheduler.kt` (reReminder'dan): `setExactAndAllowWhileIdle`; kesin alarm izni yoksa hatırlatmayı düşürmeden kesin olmayan alarma geçer
- `alarm/ReminderAlarmReceiver.kt`: alarm çalınca hatırlatma hâlâ geçerliyse bildirim gösterir
- `alarm/RescheduleReceiver.kt` (reReminder'dan): yeniden başlatma (kilit açılmadan da), güncelleme, saat/saat dilimi değişimi, izin değişimi → tüm alarmlar yeniden kurulur; kapalıyken kaçırılanlar için tek seferlik **sessiz** bildirim
- `notification/Notifications.kt`: 3 kanal (Hatırlatmalar, Önceden hatırlatmalar, Kaçırılanlar); bildirimde **Tamamlandı · 10 dk ertele · 1 saat**; sessiz saatler açıksa ses çıkarmaz
- `notification/ActionReceiver.kt` (Remember'dan): düğmeler uygulamayı açmadan çalışır
- `snooze/SnoozePresets.kt` (Remember'dan): Birazdan / 1 saat sonra / Bu akşam / Yarın sabah (Adım 5–6'da menüde kullanılacak)
- `util/TimeText.kt`: Türkçe saat ve gün metinleri ("Bugün, 12:00", "Pazartesi", "1 Aralık", 12 saat modunda ÖÖ/ÖS)
- `KairosApp` + `AppGraph`: uygulama genelinde tek örnekler; repository her değişiklikte alarmları günceller
- Veritabanı ve ayarlar **cihaz korumalı depolamada** (KURALLAR §3.5: kilit açılmadan önce de alarm kurulabilsin)
- `Reminder`'a `last_notified_at` eklendi (yeniden başlatmada aynı hatırlatma iki kez bildirilmesin)
- Manifest: POST_NOTIFICATIONS, SCHEDULE_EXACT_ALARM, RECEIVE_BOOT_COMPLETED, WAKE_LOCK, VIBRATE; 3 alıcı
- Durum çubuğu simgesi `ic_notification` (kadran bölmeleri)

**Doğrulama** — 71 testin hepsi geçti ✓
- `AlarmPlannerTest` (9): seyahatte duvar saati korunuyor, yaz saati boşluğu, önceden hatırlatma varsayılan kapalı, düzenlenen hatırlatmanın eski alarmı yok sayılıyor
- `ReminderFlowTest` (5, Robolectric, gerçek Android bileşenleri): ekle → kesin alarm kuruldu; alarm çaldı → bildirim + 3 düğme; Tamamlandı → hatırlatma bitti, bildirim kalktı, alarm iptal; Ertele → yeni alarm; düzenleme sonrası eski alarm bir şey göstermiyor; yeniden başlatma → hepsi yeniden kuruldu
- `SnoozePresetsTest` (4): erteleme seçenekleri, Türkçe metinler, gece yarısını aşan sessiz saatler

**Notlar / açık konular**
- Bildirim ve kesin alarm **izinleri henüz istenmiyor** (Adım 9). O zamana kadar Android 13+ cihazda bildirim görünmez
- ~~Cihaz korumalı depolama~~ → sonradan proje sahibi kararıyla normal alana taşındı
- Testlerde ortaya çıkan sorun düzeltildi: veritabanı ve ayarlar statik tekil nesneydi; artık `AppGraph`'e ait
- Hâlâ gerçek cihazda denenmedi

## 2026-11-19 — Adım 3: Veri katmanı ✓
**Yapılanlar**
- Room 2.7.1 + KSP, kotlinx.serialization eklendi; şema `app/schemas/` altına dışa aktarılıyor (sürüm 1)
- `data/Reminder.kt`: tarih + günün dakikası olarak saklanır (saat dilimi/yaz saati değişse de 12:00 → 12:00). Tekrar, önceden hatırlatma, önem, ısrarcı mod varsayılan kapalı/normal
- `data/Recurrence.kt`: Remember'dan uyarlandı (günlük / haftalık gün seçimli / aylık ayın günü veya N'inci haftanın günü / yıllık; tarih veya sayıyla bitiş). Saatlik tekrar çıkarıldı. NOTICE.md'ye işlendi
- `data/ReminderDao.kt`, `KairosDatabase.kt`, `ReminderRepository.kt`: ekle, düzenle, tamamla (tekrarlayan bir sonraki tarihe taşınır), ertele, sil; değiştiren her işlem "Geri al" için önceki kaydı döndürür; sesli özet için gün sayıları
- `data/ReminderBuckets.kt`: Gecikmiş / Bugün / Yarın / Bu hafta / Daha sonra gruplaması (ertelenen gecikmiş sayılmaz)
- `data/settings/AppSettings.kt` + `SettingsStore.kt`: tüm ayarlar (görünüm, günlük özet, yeni hatırlatma, bildirimler, liste, ilk açılış). **Opsiyonel her şey varsayılan kapalı**
- `data/TimeSuggestion.kt`: son kullanılan saat; bugün ve saat geçmişse bir sonraki tam saat; 23:00 sonrası yarına geçer

**Doğrulama** — 53 testin hepsi geçti ✓
- `RecurrenceRuleTest` (12): hafta içi, iki haftada bir Pzt+Per, ayın 31'i kısa aylarda kaymıyor, ayın son cuması, artık yıl, bitişler, JSON
- `TimeSuggestionTest` (7): son kullanılan saat, geçmiş saat → sonraki tam saat, gece yarısı → yarın, sabit saat modu
- `ReminderBucketsTest` (3), `ReminderRepositoryTest` (7, gerçek Room veritabanıyla): tamamla/geri al, tekrarlayanın ilerlemesi, sil/geri al, erteleme temizliği, özet sayıları
- `AppSettingsDefaultsTest` (11): KURALLAR §1.2'deki her "varsayılan kapalı" kuralı tek tek denetleniyor; tüm ayarlar yazılıp okununca aynı kalıyor

**Notlar**
- Aylık tekrarda `monthlyMode` boş bırakılırsa 31'inden kısa aylarda gün kayabilir. Ekleme ekranı (Adım 6) aylık seçildiğinde her zaman `ByDayOfMonth(gün)` yazmalı
- `Appearance` sınıfı `SettingsStore.kt`'den `AppSettings.kt`'ye taşındı

## 2026-11-19 — Adım 2: Tema sistemi ✓
**Yapılanlar**
- `ui/theme/Palettes.kt`: 5 tema (Banker, Lacivert, Bordo, Taş, Grafit) × açık/koyu = 10 renk tablosu; `ThemeMode` (Açık / Koyu / Telefonla aynı, varsayılan "Telefonla aynı"); varsayılan tema Banker
- `ui/theme/Theme.kt`: `KairosTheme`, `Kairos.colors`. Material'in tüm renk yuvaları KAİROS renklerine bağlandı; varsayılan mor hiçbir bileşende görünemez
- `ui/theme/Type.kt`: Schibsted Grotesk (değişken ağırlık) tüm metinlerde, Barlow Semi Condensed saatlerde (`TimeStyles`, eşit genişlikte rakamlar)
- Yazı tipleri `res/font/` altında, OFL lisans metinleri `licenses/` altında, `NOTICE.md` güncellendi
- `data/settings/SettingsStore.kt`: DataStore, tema ve mod seçimi kalıcı
- `ui/settings/ThemePicker.kt`: Ayarlar'da kullanılacak tema seçici (her daire temanın açık ve koyu yarısını gösterir)
- `MainActivity`: kayıtlı temayla açılır; ayar okunana kadar çizim yapmaz (yanlış tema yanıp sönmez); durum çubuğu ikonları temaya göre açık/koyu
- `ui/preview/ThemePreviewScreen.kt`: **GEÇİCİ** doğrulama ekranı, Adım 5'te Bugün ekranıyla değişecek

**Doğrulama**
- `PaletteRulesTest` (3 test): 10 tablonun hepsinde metin kontrastı WCAG eşiklerini geçiyor, mor/indigo yok, Material moru yok ✓
- `ThemeScreenshotTest` (10 test): her tema hâli görüntülendi → `app/screenshots/tema_*.png`; yazı tipleri ve Türkçe karakterler doğru ✓
- `assembleDebug` başarılı ✓

**Notlar / açık konular**
- Bordo açık temanın "gecikmiş" rengi yanlışlıkla #9A4A28 yazılmıştı; kurallardaki #A0522D'nin testi geçtiği görülünce kurala geri dönüldü
- Taş koyu temada, seçicideki Taş dairesi zemine çok yakın; Adım 7'de (Ayarlar) daireye belirgin bir kenar eklenecek
- Türetilen koyu tonlar proje sahibinin görsel onayını bekliyor

## 2026-11-19 — Adım 1: Proje iskeleti ✓
**Yapılanlar**
- Gradle Kotlin DSL + version catalog (`gradle/libs.versions.toml`), wrapper 8.14.3
- `app` modülü: paket `app.kairos`, minSdk 26, target/compileSdk 36, Java 17, Compose
- `MainActivity` (geçici yer tutucu ekran, Banker zemin rengi)
- Açılış penceresi teması: açıkta Banker zemini, koyu modda Grafit zemini (`res/values*/themes.xml`)
- Uygulama simgesi: Banker yeşili zemin üzerinde kadran bölmeleri ve pirinç ibre (vektör, gradyan yok)
- `LICENSE` (GPL-3.0), `NOTICE.md`, `.gitignore`, `local.properties` (git dışı)

**Doğrulama**
- `./gradlew assembleDebug` → BUILD SUCCESSFUL, uyarı yok, APK 10 MB (debug)
- Henüz cihazda/emülatörde çalıştırılmadı

## 2026-11-19 — Adım 0: Kaynak kodlar ✓
- reReminder (a963087) ve Remember (80d099c) `kaynak/` altına indirildi (git dışı, sadece okuma)
- Alınacak 19 dosya `kaynak/secilenler/` altına ayrıldı; dosya → KAİROS eşleşmesi `kaynak/KAYNAKLAR.md`'de
- Tasks.org'dan `VoiceOutputAssistant.java` ve iki ayar XML'i alındı
- Kaynak dosyalarda dosya başı telif satırı yok; uyarlarken depo + commit notu eklenecek

## 2026-11-19 — Adım 0: Belgeler
**Yapılanlar**
- ~4.400 GitHub deposu tarandı, rakip uygulamalar ve Android kuralları araştırıldı → `ARASTIRMA.md`
- Tasarım yönü belirlendi ve taslak tuval yayınlandı: https://claude.ai/artifact/6gy8Qg6Sw9YPwtnnrKcB5s (kimlik panosu + Bugün, Ekle, Ayarlar, Bugün-Grafit ekranları)
- Proje sahibi kararları: uygulama public (GPL kod alınabilir), tekrar ve sesli özet sadece istenirse, tüm temalar kullanıcıya sunulacak
- `KURALLAR.md`, `PLAN.md`, `ILERLEME.md`, `CLAUDE.md` oluşturuldu

**Açık konular**
- Grafit dışındaki temaların koyu hâlleri, Grafit'in açık hâli henüz tasarlanmadı (Adım 2'de renk tablosu olarak üretilecek)
