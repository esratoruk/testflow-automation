package com.qa.pages;

import com.qa.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

/**
 * QTrip ana sayfa için Page Object sınıfı
 * Şehir arama ve navigasyon işlemleri
 */
public class HomePage extends BasePage {

    private By searchInput = By.id("autocomplete");
    private By autocompleteResults = By.id("results");
    private By autocompleteItem = By.cssSelector("#results li, #results a");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Ana sayfayı açar
     * @param url açılacak URL
     */
    public void open(String url) {
        driver.get(url);
    }

    /**
     * Şehir arar ve sonuçlara gider
     * @param city aranacak şehir adı
     */
    public void searchCity(String city) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            
            wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
            driver.findElement(searchInput).clear();
            type(searchInput, city);
            Thread.sleep(2000);
            
            try {
                wait.until(ExpectedConditions.presenceOfElementLocated(autocompleteResults));
                wait.until(ExpectedConditions.elementToBeClickable(autocompleteItem));
                click(autocompleteItem);
            } catch (Exception e) {
                String adventuresUrl = driver.getCurrentUrl().replace("/index.html", "").replace("/#", "") + "/pages/adventures/?city=" + city.toLowerCase();
                driver.get(adventuresUrl);
            }
            
            Thread.sleep(2000);
            
        } catch (Exception e) {
            System.out.println("Şehir arama hatası: " + e.getMessage());
        }
    }

    /**
     * Ana sayfanın yüklendiğini kontrol eder
     * @return sayfa yüklendiyse true
     */
    public boolean isLoaded() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}

