package com.qa.tests;

import com.qa.base.BaseTest;
import com.qa.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Framework kurulum doğrulama testi
 * Bu test, test otomasyon framework'ünün doğru şekilde yapılandırıldığını sağlar
 */
public class FrameworkTest extends BaseTest {

    @Test(description = "Framework kurulumunu ve tarayıcı başlatılmasını doğrula")
    public void testFrameworkSetup() {
        // Framework kurulumunu doğrulamak için bir test sayfasına git
        driver.get("https://www.google.com");
        String title = driver.getTitle();
        
        // Framework durumunu logla
        System.out.println("Framework testi başarıyla çalıştırıldı!");
        System.out.println("Sayfa başlığı: " + title);
        
        // Framework yapılandırmasını doğrula
        Assert.assertTrue(title.contains("Google"), "Sayfa başlığı 'Google' içermelidir");
        Assert.assertNotNull(driver, "WebDriver başlatılmış olmalıdır");
        
        // Yapılandırmanın yüklendiğini doğrula
        String baseUrl = ConfigReader.get("baseUrl");
        Assert.assertNotNull(baseUrl, "Base URL yapılandırılmış olmalıdır");
    }
}
