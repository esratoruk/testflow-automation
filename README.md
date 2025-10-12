# QTrip Test Automation Framework

QTrip web uygulaması için Maven, TestNG ve Selenium WebDriver kullanılarak geliştirilmiş profesyonel test otomasyon framework'ü.

## Özellikler

- **Page Object Model (POM)** tasarım deseni ile sürdürülebilir test kodu
- **TestNG** framework'ü ile test yürütme ve raporlama
- **Selenium WebDriver 4.15.0** ile tarayıcı otomasyonu
- **Maven** ile bağımlılık yönetimi ve build otomasyonu
- **Data-Driven Testing** ile JSON tabanlı test verisi yönetimi
- **Jackson** ile JSON veri işleme
- **WebDriverWait** ile güvenilir element bekleme
- **Cross-browser** test desteği (Chrome, Firefox, Edge)
- **Parallel test execution** desteği

## Gereksinimler

- **Java 11** veya üzeri
- **Maven 3.6** veya üzeri
- **Chrome** tarayıcısı (en son sürüm)
- **Git** (versiyon kontrolü için)

## Kurulum

1. **Repository'yi klonlayın**
   ```bash
   git clone https://github.com/kullanici-adi/testflow-automation.git
   cd testflow-automation
   ```

2. **Bağımlılıkları yükleyin**
   ```bash
   mvn clean install
   ```

3. **Test ayarlarını yapılandırın**
   - `src/test/resources/config.properties` dosyasını test ortamı ayarlarınızla güncelleyin
   - `src/test/resources/data/` klasöründeki JSON dosyalarındaki test verilerini kontrol edin

## Testleri Çalıştırma

### Tüm testleri çalıştır
```bash
mvn clean test
```

### Belirli test sınıflarını çalıştır
```bash
# Giriş testleri
mvn test -Dtest=LoginTest

# Kayıt testleri
mvn test -Dtest=RegisterTest

# Rezervasyon testleri
mvn test -Dtest=ReservationTest

# Arama testleri
mvn test -Dtest=SearchTest

# Filtre testleri
mvn test -Dtest=FiltersTest

# Framework doğrulama testi
mvn test -Dtest=FrameworkTest
```

### Çoklu test çalıştırma
```bash
# Birden fazla test sınıfı
mvn test -Dtest=LoginTest,RegisterTest,ReservationTest

# Belirli paket
mvn test -Dtest="com.qa.tests.*Test"
```

### Belirli bir tarayıcı ile çalıştır
`config.properties` dosyasındaki `browser` özelliğini güncelleyin:
```properties
browser=chrome
```

## Proje Yapısı

```
src/
├── main/
│   └── java/
│       └── com/qa/
│           └── App.java           # Ana uygulama sınıfı
└── test/
    ├── java/com/qa/
    │   ├── base/                  # Temel test sınıfları
    │   │   └── BaseTest.java      # WebDriver kurulumu
    │   ├── pages/                 # Page Object Model sınıfları
    │   │   ├── BasePage.java      # Temel sayfa sınıfı
    │   │   ├── LoginPage.java     # Giriş sayfası
    │   │   ├── RegisterPage.java  # Kayıt sayfası
    │   │   ├── HomePage.java      # Ana sayfa
    │   │   ├── AdventuresResultsPage.java  # Sonuçlar sayfası
    │   │   ├── AdventureDetailPage.java    # Detay sayfası
    │   │   ├── ReservationsPage.java       # Rezervasyonlar sayfası
    │   │   └── FiltersPanel.java           # Filtre paneli
    │   ├── tests/                 # Test sınıfları
    │   │   ├── FrameworkTest.java # Framework doğrulama
    │   │   ├── LoginTest.java     # Giriş testleri
    │   │   ├── RegisterTest.java  # Kayıt testleri
    │   │   ├── SearchTest.java    # Arama testleri
    │   │   ├── FiltersTest.java   # Filtre testleri
    │   │   ├── ResultsSearchTest.java      # Sonuç içi arama
    │   │   ├── DetailNavTest.java          # Detay navigasyon
    │   │   ├── ReservationTest.java        # Rezervasyon testleri
    │   │   ├── ReservationCancelTest.java  # Rezervasyon iptal
    │   │   └── ReservationValidationTest.java # Rezervasyon validasyon
    │   └── utils/                 # Yardımcı sınıflar
    │       ├── ConfigReader.java  # Konfigürasyon okuma
    │       └── DataReader.java    # JSON veri okuma
    └── resources/
        ├── config.properties      # Yapılandırma ayarları
        ├── data/                  # Test verileri (JSON)
        │   ├── users.json         # Giriş test verileri
        │   ├── register-users.json # Kayıt test verileri
        │   ├── cities.json        # Şehir test verileri
        │   ├── filters.json       # Filtre test verileri
        │   ├── search-terms.json  # Arama terim testleri
        │   └── reservation-data.json # Rezervasyon test verileri
        └── testng.xml             # TestNG suite yapılandırması
```

## Yapılandırma

### config.properties
```properties
# QTrip uygulaması URL'leri
baseUrl=https://qtripdynamic-qa-frontend.vercel.app
loginUrl=https://qtripdynamic-qa-frontend.vercel.app/pages/login
registerUrl=https://qtripdynamic-qa-frontend.vercel.app/pages/register

# Tarayıcı yapılandırması
browser=chrome

# Bekleme zaman aşımları
implicitWaitSeconds=5
```

### testng.xml
```xml
<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd" >
<suite name="TestFlow Suite" parallel="false">
  <test name="UI Tests">
    <packages>
      <package name="com.qa.tests"/>
    </packages>
  </test>
</suite>
```

## Test Raporları

Test yürütme raporları şu konumlarda oluşturulur:
- `target/surefire-reports/` - Detaylı test raporları
- `target/surefire-reports/index.html` - HTML test raporu
- `target/surefire-reports/emailable-report.html` - E-posta ile gönderilebilir rapor

## Framework Bileşenleri

### Temel Sınıflar
- **BaseTest**: WebDriver kurulumu ve temizliği ile temel test sınıfı
- **BasePage**: Yaygın WebDriver işlemleri ile temel sayfa sınıfı

### Page Object Model Sınıfları
- **LoginPage**: QTrip giriş sayfası etkileşimlerini yönetir
- **RegisterPage**: QTrip kayıt sayfası etkileşimlerini yönetir
- **HomePage**: Ana sayfa şehir arama işlemleri
- **AdventuresResultsPage**: Sonuçlar sayfası ve filtreleme
- **AdventureDetailPage**: Detay sayfası ve rezervasyon formu
- **ReservationsPage**: Rezervasyon listesi ve iptal işlemleri
- **FiltersPanel**: Duration ve Category filtreleme

### Yardımcı Araçlar
- **ConfigReader**: Properties dosyalarından yapılandırma okur
- **DataReader**: JSON test verisi yükleme işlemlerini yönetir

## Test Kapsamı

### Framework Doğrulama (FrameworkTest)
- ✅ Framework kurulumunu ve tarayıcı başlatılmasını doğrular
- ✅ Yapılandırma yükleme işlemlerini test eder

### Giriş Testleri (LoginTest)
- ✅ **Pozitif Test**: Geçerli email ve şifre ile başarılı giriş
- ❌ **Negatif Testler**: 
  - Geçersiz email/şifre kombinasyonları
  - Hatalı email formatı
  - Kayıtlı olmayan kullanıcılar

### Kayıt Testleri (RegisterTest)
- ✅ **Pozitif Testler**: Geçerli bilgilerle yeni kullanıcı kaydı
  - Email, şifre ve şifre onayı doğrulaması
  - Güçlü şifre gerekliliği (özel karakter + rakam)
- ❌ **Duplicate Testler**: 
  - Zaten kayıtlı email ile kayıt denemesi
  - Duplicate kullanıcı kontrolü
- ❌ **Negatif Testler**:
  - Boş email alanı
  - Geçersiz email formatı
  - Şifre uyumsuzluğu (password ≠ confirmPassword)
  - Zayıf şifre (özel karakter veya rakam eksik)

### Arama Testleri (SearchTest)
- ✅ **Şehir Arama**: Bengaluru, Singapore, Malaysia şehirleri için arama
- ✅ **Sonuç Doğrulama**: Beklenen adventure sayısı kontrolü
- ✅ **Çoklu Şehir Testi**: Data-driven test ile farklı şehirler

### Filtre Testleri (FiltersTest)
- ✅ **Duration Filtresi**: 2-6 Hours, 6-12 Hours, 12+ Hours
- ✅ **Category Filtresi**: Cycling Routes, Adventure Sports, Water Sports
- ✅ **Kombine Filtreler**: Duration + Category birlikte kullanım
- ✅ **Filtre Temizleme**: Tüm filtrelerin temizlenmesi

### Sonuç İçi Arama (ResultsSearchTest)
- ⚠️ **Search Within Results**: Sonuçlar içinde arama (localStorage cache sorunu nedeniyle skip)

### Detay Navigasyon (DetailNavTest)
- ✅ **Adventure Detayı**: Kartlardan detay sayfasına navigasyon
- ✅ **Çoklu Şehir Navigasyon**: Farklı şehirlerden detay sayfaları

### Rezervasyon Testleri
#### Pozitif E2E Rezervasyon (ReservationTest)
- ✅ **Tam Rezervasyon Akışı**: Login → Arama → Detay → Rezervasyon → Doğrulama
- ✅ **Rezervasyon Doğrulama**: Reservations sayfasında rezervasyon varlığı

#### Rezervasyon İptal (ReservationCancelTest)
- ✅ **İptal Akışı**: Mevcut rezervasyonu iptal etme
- ✅ **İptal Doğrulama**: Rezervasyon sayısının azalması

#### Rezervasyon Validasyon (ReservationValidationTest)
- ⚠️ **Negatif Testler**: Boş tarih, sıfır kişi, geçmiş tarih (Uygulama client-side validasyon yapmadığı için skip)

---

## Test İstatistikleri

| Test Kategorisi | Toplam Test | Başarılı | Skip | Başarı Oranı |
|-----------------|-------------|----------|------|--------------|
| Framework | 1 | 1 | 0 | 100% |
| Login | 4 | 4 | 0 | 100% |
| Register | 7 | 7 | 0 | 100% |
| Search | 3 | 3 | 0 | 100% |
| Filters | 6 | 6 | 0 | 100% |
| Results Search | 2 | 0 | 2 | Skip |
| Detail Navigation | 3 | 3 | 0 | 100% |
| Reservation | 3 | 1 | 2 | 33% |
| **TOPLAM** | **29** | **25** | **4** | **86%** |

---

## Geliştirici

**Esra Toruk** - [GitHub](https://github.com/esratoruk)

---
