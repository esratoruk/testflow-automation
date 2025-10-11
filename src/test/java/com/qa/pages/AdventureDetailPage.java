package com.qa.pages;

import com.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

/**
 * QTrip macera detay sayfası için Page Object sınıfı
 * Detay sayfası doğrulama işlemleri
 */
public class AdventureDetailPage extends BasePage {

    private By adventureName = By.id("adventure-name");
    private By photoGallery = By.id("photo-gallery");
    private By adventureDetailCard = By.cssSelector(".adventure-detail-card");

    public AdventureDetailPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Detay sayfasının yüklendiğini kontrol eder
     * @return sayfa yüklendiyse true
     */
    public boolean isLoaded() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            
            String currentUrl = driver.getCurrentUrl();
            boolean urlCheck = currentUrl.contains("/pages/adventures/detail") || 
                             currentUrl.contains("/adventures/detail") ||
                             currentUrl.contains("adventure=");
            
            boolean elementCheck = false;
            try {
                wait.until(ExpectedConditions.presenceOfElementLocated(adventureName));
                elementCheck = true;
            } catch (Exception e) {
                try {
                    wait.until(ExpectedConditions.presenceOfElementLocated(adventureDetailCard));
                    elementCheck = true;
                } catch (Exception ex) {
                    elementCheck = false;
                }
            }
            
            return urlCheck || elementCheck;
            
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Adventure adını alır
     * @return adventure adı
     */
    public String getAdventureName() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.visibilityOfElementLocated(adventureName));
            return getText(adventureName);
        } catch (Exception e) {
            return "";
        }
    }
    

    /**
     * Sayfanın tamamen yüklenmesini bekler
     */
    public void waitForPageLoad() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.presenceOfElementLocated(adventureName));
            wait.until(ExpectedConditions.presenceOfElementLocated(photoGallery));
            Thread.sleep(1500);
            
        } catch (Exception e) {
            System.out.println("Sayfa yükleme bekleme hatası: " + e.getMessage());
        }
    }
}

