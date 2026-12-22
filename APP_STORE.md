# Kadran (eski adıyla KAIROS) — App Store yayın rehberi

22 Aralık 2026 · Ürün kararı (proje sahibi): Kadran, **Eskiz Studio** markasıyla **ücretsiz** yayımlanır. Reklam, uygulama içi satın alma, abonelik, hesap ve sunucu yok. Amaç App Store'da yayında olması.

**Yayın kararı:** Proje sahibi önce **şahıs şirketini** kuracak, uygulama şirket kurulduktan sonra yayına alınacak. O zamana kadar yalnızca proje sahibinin kendi iPhone'unda test yapılır.

Bu dosya yayına kadar yapılacak her şeyi sırasıyla verir: önce **§A Şimdi: telefonda test**, sonra **§B Şirket kurulunca**, sonra App Store Connect'te sorulan her sorunun doğru cevabı (§1–§8).

---

## A. ŞİMDİ: kendi iPhone'unda test (ücretsiz, şirket beklemez)
Paket kimliği `studio.eskiz.kadran.dev`. Ücretsiz kişisel ekiple kurulur; asıl kimlik (`studio.eskiz.kadran`) bu sırada hiçbir hesaba kaydolmaz.

1. Xcode > Settings > Accounts > **+** > Apple Account: kendi Apple kimliğin.
2. `ios/Kairos.xcodeproj` dosyasını aç.
3. Soldaki mavi **Kairos** > **Kairos** hedefi > **Signing & Capabilities**:
   - "Automatically manage signing" işaretli,
   - **Team: "Adın (Personal Team)"**. ortağın ekibini seçme.
4. iPhone'u kabloyla bağla, telefonda **Güven**'e dokun.
5. iPhone: Ayarlar > Gizlilik ve Güvenlik > **Geliştirici Modu** > Aç. Telefon yeniden başlar, onayla. Seçenek görünmüyorsa önce 6. adımı dene.
6. Xcode'un üst çubuğunda **kendi iPhone'unu** seç, ▶ (⌘R).
7. "Güvenilmeyen geliştirici" çıkarsa iPhone: Ayarlar > Genel > **VPN ve Aygıt Yönetimi** > Apple kimliğin > **Güven**, sonra ▶.

Notlar:
- Ücretsiz kurulum **7 gün** geçerli. Süre dolunca Xcode'dan yeniden ▶ demek yeterli, veriler silinmez.
- Telefon iOS 17 ya da daha yeni olmalı.

**Test listesi.** Her maddenin sonucunu yaz, sorun çıkanlar düzeltilir. Ayrıntılı liste §8'de.
1. 2 dk sonrasına hatırlatma kur, uygulamayı kapat, telefonu kilitle. Bildirim zamanında geliyor mu, başlık Türkçe okunuyor mu?
2. Telefon sessizdeyken okunmamalı.
3. Bildirimi basılı tut: "Tamamlandı" ve "15 dk ertele" uygulama açılmadan çalışıyor mu?
4. "Her gün" tekrarlı bir hatırlatmayı tamamla. Ertesi güne geçiyor mu?
5. İki üç cümlelik uzun bir başlık yaz. Okuma kesiliyor mu?
6. Telefonu yeniden başlat. Kurulu hatırlatma yine geliyor mu?
7. Ayarlar > Erişilebilirlik > Seslendirilen İçerik > Sesler > Türkçe'den "Gelişmiş" bir ses indir. Fark var mı?
8. Ana ekranda simge (açık, koyu, renklendirilmiş) düzgün görünüyor mu? iPhone'da ana ekranı basılı tut > Düzenle > Özelleştir ile hâller arasında geçilebilir.

---

## B. ŞİRKET KURULUNCA (sırasıyla)

### B1. Şirket ve marka
- [ ] **Şahıs şirketi.** Unvanında "Eskiz Studio" ibaresi olsun (örnek: "Ad Soyad – Eskiz Studio"). Böylece uygulamadaki "© Eskiz Studio" ve "Yayıncı: Eskiz Studio" ifadeleri hukuken de doğru olur. Mali müşavirle netleştir.
- [ ] **TÜRKPATENT.** "Kadran" ve "Eskiz Studio" için sınıf 9 ve 42 sorgusu. Uygunsa marka başvurusu. Sorgu Excel'i İndirilenler'e kaydedilirse Claude inceler.
  - "Kadran" alınmışsa yedek adlar: `ios/appstore/METADATA.md`.
  - Ad değişirse uygulamada değişecek yerler: `CFBundleDisplayName`, bildirimdeki yedek başlık, gizlilik metni, web sayfaları.
- [ ] Destek e-postası (eskiz@eskizstudio.com.tr) hangi hizmette? Yurt dışındaysa KVKK md. 9 (yurt dışına aktarım) değerlendirilir.

### B2. Apple Developer hesabı (proje sahibinin kendi bireysel hesabı)
Şahıs şirketi Apple'da kurumsal hesap açamaz. Apple tek kişilik işletmeleri bireysel hesaba yönlendiriyor (bkz. §6a).
- [ ] developer.apple.com/programs/enroll > Individual. 18 yaş üstü, iki adımlı doğrulama açık Apple kimliği.
- [ ] Ücret yıllık 99 USD. Türkiye'den ödeyenler forumlarda yaklaşık 1.029 TL bildiriyor. Ödeme sonrası onay günler sürebiliyor.
- [ ] App Store'da satıcı adı proje sahibinin **kendi adı soyadı** olur. Marka, uygulamada ve sayfalarda "Eskiz Studio" olarak görünür.
- [ ] İleride limited şirket kurulursa: bireysel hesap kurumsala çevrilebilir, uygulamalar hesapta kalır, satıcı adı şirket unvanına geçer.
- [ ] Ortağın hesabından da Eskiz markasıyla uygulama yayınlanacaksa proje sahibi ortağa **yazılı marka kullanım izni** verir (Apple 5.2.1).

### B3. Uygulamadaki ve sayfalardaki kimlik bilgileri (Claude yapar)
Şirket unvanı ve proje sahibinin adı soyadı gelince:
- [ ] Telif: `INFOPLIST_KEY_NSHumanReadableCopyright` → "© 2026 <unvan ya da Eskiz Studio>".
- [ ] Gizlilik politikası, uygulama içi (`PrivacyView`) ve web: "Veri sorumlusu: <ad soyad / unvan> (Eskiz Studio)", iletişim adresi.
- [ ] Gizlilik ve destek sayfalarını **eskizstudio.com.tr** üzerine taşımak (marka ve yapay zekâ görünürlüğü). Sitenin barındırma bilgisi gerekir. Taşınmazsa GitHub Pages adresleri geçerli kalır.
- [ ] Destek sayfasına **5651 md. 3 tanıtıcı bilgiler** (ad/unvan, iletişim).
- [ ] Web sayfalarındaki ad "Kadran" (yerelde hazır, `docs/`). Marka sorgusu temizse herkese açık siteye gönderilir.
- [ ] Testler, yayın derlemesi, ILERLEME kaydı.

### B4. App Store Connect ve yükleme
- [ ] Xcode > Signing: Team = proje sahibinin **ücretli** hesabı. Yayın kimliği `studio.eskiz.kadran` ilk kez burada kaydolur.
- [ ] App Store Connect > Uygulamalar > **+** > Yeni Uygulama:
  - Platform iOS, ad **"Kadran: Sesli Hatırlatıcı"**, birincil dil Türkçe,
  - paket kimliği `studio.eskiz.kadran`, SKU `kadran-ios-1`.
- [ ] Bütün metinler `ios/appstore/METADATA.md`'den kopyalanır: alt başlık, anahtar kelimeler, açıklama, tanıtım metni, URL'ler, İngilizce inceleme notu.
- [ ] Yaş derecelendirmesi: hepsi "Hayır" → 4+. App Privacy: **Data Not Collected**. Fiyat: Ücretsiz. Bölge: yalnızca **Türkiye** (önerilen).
- [ ] Ekran görüntüleri: `ios/appstore/ekran-6.9/` (01–05). Simgede değişiklik ekran görüntülerini etkilemez.
- [ ] Xcode > Product > **Archive** > Distribute App > App Store Connect > Upload.
- [ ] TestFlight'ta kendi telefonuna kur, §A test listesini bir kez daha yap.
- [ ] Sürümü seç > **İncelemeye Gönder**. Yayın: "Onaylanınca elle yayınla" seçilirse yayın anı sende olur.
- [ ] Onay gelince yayınla. Reddedilirse ret mesajı Claude'a verilir, düzeltilip yeniden gönderilir.

### B5. Yayından sonra
- [ ] eskizstudio.com.tr'de "Uygulamalarımız" sayfası: App Store bağlantısı ve yapısal veri (yayıncı: Eskiz Studio).
- [ ] Destek e-postalarını takip et. Gizlilik politikasına göre yazışmalar talep sonuçlandıktan sonra **en geç 1 yıl içinde silinir**, buna uyulmalı.

---

## 1. Yayından önce bilgisayarda
- [x] **Xcode 26'ya güncelle** (22 Aralık: Xcode 27.3 kuruldu). 28 Nisan 2026'dan beri App Store'a yüklenen uygulamalar Xcode 26 ve iOS 26 SDK ile derlenmek zorunda. Bu Mac'te Xcode 16.4 var. [Apple: Upcoming Requirements](https://developer.apple.com/support/upcoming-requirements/)
- [x] Xcode 27 ile derlendi, iOS 27.3 simülatöründe 25 test geçti (22 Aralık). Sistem düğmelerindeki cam görünümü proje sahibinin kararıyla kabul edildi (KURALLAR değişiklik geçmişi). iOS 27 SDK'da cam kapatılamıyor.
- [ ] İmza ve yükleme hesap sahibi tarafından (bireysel hesap, proje sahibi "Developer" rolünde). Yayın paket kimliği `studio.eskiz.kadran` (kalıcı). Debug kimliği `studio.eskiz.kadran.dev`: proje sahibi kendi Apple kimliğiyle telefona kurarken asıl kimliği kendi kişisel ekibine kaydetmez. App Store Connect'te yeni uygulama açılınca hesap sahibi proje sahibinin erişimine bu uygulamayı da eklemeli; yeni uygulamalar ona kendiliğinden görünmez.
- [ ] Fiziksel iPhone'da dene (bkz. §6).
- [ ] Product > Archive > Distribute App > App Store Connect.

## 2. Apple Developer hesabı
- [ ] Program üyeliği aktif (yıllık ücret Apple'a ödenir; ücretsiz uygulama için başka ödeme yok).
- [ ] Ücretsiz uygulama için **Paid Apps Agreement gerekmez**; yalnızca standart Apple Developer Program sözleşmesi kabul edilmiş olmalı.
- [ ] Satıcı adı: kuruluş hesabıysa şirketin tüzel adı, bireysel hesapsa kişinin adı görünür. "Eskiz Studio" bir şirket değilse App Store'da satıcı olarak hesap sahibinin adı görünür; uygulama içindeki "Yayıncı: Eskiz Studio" ifadesi bununla çelişmez.

## 3. App Store Connect — uygulama kaydı
| Alan | KAIROS için |
|---|---|
| Ad | KAIROS: Sesli Hatırlatıcı ("KAIROS" tek başına alınmış: "KAIROS - Focus & App Blocker" var; yedekler `ios/appstore/METADATA.md`) |
| Alt başlık | Hatırlatmanızı saatinde okur (tüm metinler: `ios/appstore/METADATA.md`) |
| Birincil dil | Türkçe |
| Paket kimliği | studio.eskiz.kadran |
| SKU | kadran-ios-1 |
| Kategori | Verimlilik (Productivity) |
| Fiyat | Ücretsiz (0) |
| Bölgeler | Önerilen: yalnızca Türkiye (arayüz yalnızca Türkçe). Tüm ülkeler seçilirse §5'teki AB beyanı gerekir. |
| Telif | **Değişmeli:** Eskiz Studio şirket değil. Telif ve satıcı gerçek kişinin adıyla olmalı (bkz. §6a). |
| Gizlilik politikası URL | https://beratoprak.github.io/kairos-destek/gizlilik.html |
| Destek URL | https://beratoprak.github.io/kairos-destek/destek.html |
| Pazarlama URL (isteğe bağlı) | https://beratoprak.github.io/kairos-destek/ |

## 4. Sorulara verilecek cevaplar
- **Uygulama Gizliliği (App Privacy):** "Data Not Collected" (Veri toplanmıyor). Uygulama ağ bağlantısı kurmaz, SDK içermez. `PrivacyInfo.xcprivacy` buna uygun: izleme yok, toplanan veri türü yok; UserDefaults gerekçesi CA92.1.
- **Şifreleme (Export Compliance):** Uygulama şifreleme kullanmıyor. Info.plist'te `ITSAppUsesNonExemptEncryption = NO` ayarlı; Connect bu soruyu sormaz.
- **Yaş derecelendirmesi:** Tüm sorulara "Hayır/Yok" → 4+.
- **Reklam kimliği (IDFA):** Kullanılmıyor.
- **Uygulama içi satın alma / abonelik:** Yok.
- **Sign in with Apple / hesap silme:** Hesap olmadığı için gerekmez (Yönerge 5.1.1(v) yalnızca hesap oluşturan uygulamalar için).
- **İçerik hakları:** Üçüncü taraf içerik yok. Yazı tipleri ve simgeler iOS sistemine ait (SF Pro, New York, SF Symbols).

## 5. Türkiye ve diğer yasal konular
- **KVKK (6698):** Eskiz Studio hiçbir kişisel veri toplamaz, işlemez, aktarmaz; veriler kullanıcının cihazında kalır. Bu durum gizlilik politikasında açıkça yazılı (uygulama içi + web). VERBİS kaydı, açık rıza metni ya da aydınlatma süreci gerektiren bir işleme yok.
- **6563 sayılı Elektronik Ticaret Kanunu / İYS:** Ticari elektronik ileti gönderilmiyor; uygulanmaz.
- **6502 sayılı Tüketicinin Korunması Hakkında Kanun:** Ücretsiz uygulama, satış yok; mesafeli satış yükümlülükleri doğmaz. Satış olsaydı App Store işlemleri Apple üzerinden yürürdü.
- **5651 / içerik:** Kullanıcılar arası paylaşım ya da yayın yok.
- **AB Dijital Hizmetler Yasası (DSA):** Yalnızca AB ülkelerinde yayımlanırsa App Store Connect'te "tacir" durumu beyan edilir. Ücretsiz ve ticari olmayan bu uygulama için "tacir değil" beyanı uygundur; Türkiye'ye özel yayında gerekmez.
- **Lisans:** iOS kodu (`ios/`) bu proje için sıfırdan yazıldı; Android'deki GPL-3.0 üçüncü taraf kodlardan (reReminder, Remember, Tasks.org) hiçbir dosya içermez. Telif sahibi kendi kodunu App Store'da dağıtabilir. Android tarafı GPL-3.0 olarak kalır. İleride başkasının GPL kodu iOS'a eklenirse bu durum yeniden değerlendirilmeli.

## 6. App Review'a hazırlık (red riskini azaltan noktalar)
- **Yönerge 4.3(b) (Haziran 2026'da sıkılaştı):** Zamanlayıcı ve hatırlatıcı gibi kalabalık kategorilerde yalnızca "belirgin biçimde farklı ya da daha iyi" uygulamalar kabul ediliyor. İnceleme notu farkı madde madde anlatıyor (`METADATA.md`).
- **Yönerge 2.3.1(a):** Özellikler, özellikle kolay fark edilmeyenler, inceleme notunda açıkça anlatılmalı. Sesli okuma ve bildirim düğmeleri notta anlatıldı.
- **Yönerge 2.5.19 (gizli özellik yasağı):** Ekran görüntüsü için eklenen örnek veri ve sahte saat yalnızca DEBUG derlemede var. Release ikili dosyasında olmadıkları doğrulandı (22 Aralık).
- **Yönerge 2.3.7:** Ad, alt başlık ve anahtar kelimelerde fiyat ifadesi ve başka marka adı yok.
- **Yönerge 4.2 (asgari işlev):** Basit hatırlatıcılar "sistemdeki Hatırlatıcılar'ın kopyası" diye reddedilebilir. KAIROS'u ayıran özellikler inceleme notunda belirtilmeli: hatırlatmanın başlığını saatinde Türkçe sesle okuması, saat cetveli, zaman çizgisi ve "Sıradaki" geri sayımı, bildirimden tamamla/ertele, tekrar seçenekleri.
- **Yönerge 2.1 (eksiksizlik):** Boş ekran, yer tutucu metin, çalışmayan düğme yok. Gizlilik politikası uygulama içinde (Ayarlar > Gizlilik politikası) ve web'de.
- **Yönerge 5.1.1 (izinler):** Bildirim izni ilk açılışta değil, ilk hatırlatma kaydedilince istenir. İzin reddedilse de uygulama çalışır; Ayarlar'da durum ve iPhone Ayarları bağlantısı var.
- **İnceleme notu (kopyala-yapıştır):**
  Güncel ve İngilizce not: `ios/appstore/METADATA.md` > "İnceleme notu". Ekip İngilizce çalıştığı için not İngilizce.
- **Ekran görüntüleri:** 6,9 inç iPhone (1320×2868 ya da 1290×2796) en az 1 adet. Hazır: `ios/appstore/ekran-6.9/` (önerilen sıra 01–05; 06 isteğe bağlı). Yeniden çekmek: `TEST_RUNNER_KAIROS_STORE_SHOTS=<klasör> xcodebuild ... -only-testing:KairosUITests/StoreScreenshots test` (önce `simctl status_bar ... --time 09:41`).

## 6a. Hukuki risk değerlendirmesi (Türkiye) — 22 Aralık 2026
Bu bir hukuki görüş değildir. Riskli noktalar ve alınan önlemler aşağıda. Şüphe olan yerlerde bir avukata danışılmalı.

| Konu | Risk | Durum / önlem |
|---|---|---|
| **Marka (6769 sayılı SMK md. 29–30)** | Türkiye'de aynı adın yazılım sınıflarında (Nice 9, 42) tescilli olması, KAIROS adını kullanmayı tecavüz riskine sokar. Ticari ölçekte marka tecavüzünün hapis ve adli para cezası var (md. 30). | **TÜRKPATENT sorgusu yapıldı (22.12.2026, 56 kayıt).** Riskli kayıtlar: **2020/69792 "kairos", Hirschmann Automation and Control GmbH, sınıf 09/38, tescilli.** ABD kaydına göre ağ donanımı (yönlendirici, anahtar), Türkiye'deki mal listesi görülmedi. **2007/12159 "kairos", Kalite Sistem Danışmanlık Ltd., sınıf 35/41/42, tescilli.** Başvuru aşamasında: 2026/831214 "ikairospro" (sınıf 9), 2026/877306 "k.k's kaiross" (sınıf 9). Karar proje sahibinde: ad değişikliği ya da marka vekili görüşü. |
| **KVKK (6698) aydınlatma (md. 10, ceza md. 18)** | Destek e-postasıyla kişisel veri işleniyor ama eski politika "hiç işlemeyiz" diyordu. Aydınlatma yükümlülüğü ihlalinin idari para cezası var. | **Giderildi.** Uygulama içi ve web politikasına e-posta bölümü eklendi: amaç, hukuki sebep, saklama süresi, md. 11 hakları, 30 gün yanıt. Saklama süresi (1 yıl) taahhüt sayılır, uygulanmalı. |
| **KVKK veri sorumlusu kimliği** | Aydınlatmada veri sorumlusunun kimliği yazılmalı. "Eskiz Studio" bir şirket değilse veri sorumlusu gerçek kişidir. | **Açık.** Proje sahibinin cevabına göre politika güncellenecek. |
| **KVKK yurt dışına aktarım (md. 9)** | E-posta hizmeti yurt dışı sunucuda tutuluyorsa (Gmail, Outlook vb.) bu bir aktarımdır. | **Açık.** eskizstudio.com.tr e-postasının hangi sağlayıcıda olduğu öğrenilmeli. Yurt dışıysa standart sözleşme ya da istisna değerlendirilmeli. |
| **VERBİS** | Kayıt yükümlülüğü. | Gerekmez görünüyor: 50'den az çalışan, 100 milyon TL altı bilanço, özel nitelikli veri işlenmiyor. |
| **5651 sayılı Kanun md. 3 (tanıtıcı bilgi)** | İçerik sağlayıcı, web sitesinde tanıtıcı bilgilerini bulundurmalı. Uymamanın idari para cezası var. | **Açık.** Destek sayfasına "Tanıtıcı bilgiler" bölümü eklenecek (ad/unvan ve iletişim). Hangi kimlik yazılacağı proje sahibine soruldu. |
| **Reklam mevzuatı (6502, Ticari Reklam Yön.)** | Yanıltıcı ya da kanıtsız iddia. | **Giderildi.** Mağaza metinlerinde "en iyi" gibi ifadeler yok, yalnızca uygulamada gerçekten olan özellikler yazıldı. |
| **6563 / İYS** | Ticari ileti. | Uygulanmaz, ileti gönderilmiyor. |
| **FSEK (5846)** | Üçüncü kişi eseri. | Yazı tipleri ve simgeler Apple sistemine ait ve Apple platformları için lisanslı. Uygulama simgesi proje sahibine ait. Örnek veriler kurgusal. |
| **Vergi** | Gelir. | Ücretsiz, gelir yok, uygulamadan doğan bir vergi yükümlülüğü yok. |
| **Hesap ve fikri mülkiyet (Apple 5.2.1)** | Uygulama, fikri mülkiyetin sahibi ya da lisans alan tarafından gönderilmeli. Developer hesabı arkadaşa ait. | **Açık.** Hesap Eskiz Studio'nun değil kişisel hesapsa, uygulamanın sahibinin kim olduğu ve hesap sahibinin yayınlama yetkisi kısa bir yazılı mutabakatla belirlenmeli. Uygulama hangi hesapta yayınlanırsa satıcı olarak o görünür. |

## 7. Web sayfaları (gizlilik ve destek) ✓ yayında
- Kaynak: `docs/` (bu depo) → yayın deposu: https://github.com/beratoprak/kairos-destek (herkese açık, yalnızca bu sayfalar; uygulama kodu içermez), GitHub Pages.
- Gizlilik: https://beratoprak.github.io/kairos-destek/gizlilik.html
- Destek: https://beratoprak.github.io/kairos-destek/destek.html (e-posta: eskiz@eskizstudio.com.tr)
- Sayfa değişirse `docs/` güncellenir ve kairos-destek deposuna aynı dosyalar gönderilir; uygulama içi metin (`PrivacyView`) ile aynı tutulur.

## 8. Fiziksel iPhone kabul listesi
- [x] Ekle, tamamla, ertele, tekrar (22 Aralık, iPhone 13 / iOS 27.2.1).
- [x] Bildirim: uygulama kapalıyken ve kilit ekranında; "Tamamlandı" ve "15 dk ertele" düğmeleri (22 Aralık).
- [ ] Sesli okuma: kısa ve uzun Türkçe başlık; telefon sessizken okunmaması; Odak açıkken davranış; "Gelişmiş" Türkçe ses indirildikten sonra ses kalitesi.
- [ ] Koyu görünüm, en büyük yazı boyutu, VoiceOver ile ekle-tamamla akışı.
- [x] Telefonu yeniden başlatma: bildirim sesli geliyor (22 Aralık, ses dosyası koruması düzeltildi).
- [ ] Saat dilimi değişikliği, uygulamayı silip kurma.

## Durum
- iPhone uygulaması: tasarım (3. tur, onaylandı) ve işleyiş tamam; 16 birim + 9 arayüz testi geçiyor; erişilebilirlik denetimi temiz.
- Web sayfaları yayında (22 Aralık 2026).
- Bekleyen: macOS 26.6+ ve Xcode güncellemesi, imzalama (Apple hesabının Xcode'a eklenmesi), fiziksel iPhone testi, App Store Connect kaydı.
