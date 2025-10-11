package com.qa.base;

import com.qa.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

/**
 * Tüm test sınıfları için temel sınıf
 * WebDriver kurulumu ve temizliği sağlar
 */
public class BaseTest {
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        String browser = ConfigReader.get("browser");
        // Basit tek tarayıcı kurulumu; daha sonra genişletilebilir
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        String waitStr = ConfigReader.get("implicitWaitSeconds");
        if (waitStr != null) {
            long secs = Long.parseLong(waitStr.trim());
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(secs));
        }
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
