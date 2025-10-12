package com.qa.pages;

import com.qa.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.List;

/**
 * QTrip macera sonuçları sayfası için Page Object sınıfı
 * Arama sonuçları, filtreleme ve sonuç içi arama işlemleri
 */
public class AdventuresResultsPage extends BasePage {

    private By pageTitle = By.xpath("//h1[contains(text(), 'Explore all adventures')]");
    private By adventureCards = By.cssSelector("#data > div");
    private By searchWithinInput = By.id("search-adventures");
    private By searchClearButton = By.xpath("//input[@id='search-adventures']/../div[contains(text(), 'Clear')]");
    private By firstCard = By.cssSelector("#data > div:first-child");

    public AdventuresResultsPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Belirtilen şehir için sonuç sayfasının yüklendiğini kontrol eder
     * @param city şehir adı
     * @return sayfa yüklendiyse true
     */
    public boolean isLoadedForCity(String city) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.urlContains("?city=" + city.toLowerCase()));
            wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Sonuç sayısını döndürür
     * @return kart adedi
     */
    public int getResultCount() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(adventureCards));
            
            List<WebElement> cards = driver.findElements(adventureCards);
            return cards.size();
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * Sonuçlar içinde arama yapar
     * @param query arama terimi
     */
    public void searchWithinResults(String query) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.visibilityOfElementLocated(searchWithinInput));
            
            WebElement input = driver.findElement(searchWithinInput);
            input.clear();
            input.sendKeys(query);
            Thread.sleep(2000);
            
        } catch (Exception e) {
            System.out.println("Sonuç içi arama hatası: " + e.getMessage());
        }
    }

    /**
     * Sonuç içi aramayı temizler
     */
    public void clearSearchWithinResults() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.elementToBeClickable(searchClearButton));
            click(searchClearButton);
            Thread.sleep(2000);
            
        } catch (Exception e) {
            System.out.println("Arama temizleme hatası: " + e.getMessage());
        }
    }

    /**
     * İlk kartı açar
     */
    public void openFirstCard() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.elementToBeClickable(firstCard));
            click(firstCard);
            Thread.sleep(1000);
            
        } catch (Exception e) {
            System.out.println("İlk kart açma hatası: " + e.getMessage());
        }
    }
}

