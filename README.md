# QTrip Test Otomasyon Framework'ü

QTrip web uygulaması için Maven, TestNG ve Selenium WebDriver kullanılarak geliştirilmiş profesyonel test otomasyon framework'ü.

##  Özellikler

- **Page Object Model (POM)** tasarım deseni ile sürdürülebilir test kodu
- **TestNG** framework'ü ile test yürütme ve raporlama
- **Selenium WebDriver 4.15.0** ile tarayıcı otomasyonu
- **Maven** ile bağımlılık yönetimi ve build otomasyonu
- **WebDriverManager** ile otomatik driver yönetimi
- **Jackson** ile JSON veri işleme
- **Özelleştirilebilir** test yürütme via properties dosyaları

##  Gereksinimler

- Java 11 veya üzeri
- Maven 3.6 veya üzeri
- Chrome tarayıcısı (en son sürüm)

##  Kurulum

1. **Repository'yi klonlayın**
   ```bash
   git clone <repository-url>
   cd testflow-automation
   ```

2. **Bağımlılıkları yükleyin**
   ```bash
   mvn clean install
   ```

3. **Test ayarlarını yapılandırın**
   - `src/test/resources/config.properties` dosyasını test ortamı ayarlarınızla güncelleyin
   - Gerekirse `src/test/resources/data/users.json` dosyasındaki test verilerini değiştirin

## Testleri Çalıştırma

### Tüm testleri çalıştır
```bash
mvn clean test
```

### Belirli bir test sınıfını çalıştır
```bash
# Giriş testleri
mvn test -Dtest=LoginTest

# Kayıt testleri
mvn test -Dtest=RegisterTest

# Framework doğrulama testi
mvn test -Dtest=FrameworkTest
```

### Belirli bir tarayıcı ile çalıştır
`config.properties` dosyasındaki `browser` özelliğini güncelleyin:
```properties
browser=chrome
```

## 📁 Proje Yapısı

```
src/
├── main/
│   └── java/
│       └── com/qa/
└── test/
    ├── java/com/qa/
    │   ├── base/           # Temel test sınıfları
    │   ├── pages/          # Page Object Model sınıfları
    │   ├── tests/          # Test sınıfları
    │   └── utils/          # Yardımcı sınıflar
    └── resources/
        ├── config.properties   # Yapılandırma ayarları
        ├── data/
        │   ├── users.json          # Giriş test verileri
        │   └── register-users.json # Kayıt test verileri
        └── testng.xml          # TestNG suite yapılandırması
```

##  Yapılandırma

### config.properties
```properties
# QTrip uygulaması URL'leri
baseUrl=https://qtripdynamic-qa-frontend.vercel.app/pages/login
registerUrl=https://qtripdynamic-qa-frontend.vercel.app/pages/register/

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

##  Test Raporları

Test yürütme raporları şu konumlarda oluşturulur:
- `target/surefire-reports/` - Detaylı test raporları
- `target/surefire-reports/index.html` - HTML test raporu

##  Framework Bileşenleri

### Temel Sınıflar
- **BaseTest**: WebDriver kurulumu ve temizliği ile temel test sınıfı
- **BasePage**: Yaygın WebDriver işlemleri ile temel sayfa sınıfı

### Sayfa Nesneleri
- **LoginPage**: QTrip giriş sayfası etkileşimlerini yönetir
- **RegisterPage**: QTrip kayıt sayfası etkileşimlerini yönetir

### Yardımcı Araçlar
- **ConfigReader**: Properties dosyalarından yapılandırma okur
- **DataReader**: JSON test verisi yükleme işlemlerini yönetir

##  Test Kapsamı

### Framework Doğrulama
- Framework kurulumunu ve tarayıcı başlatılmasını doğrular
- Yapılandırma yükleme işlemlerini test eder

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

---
