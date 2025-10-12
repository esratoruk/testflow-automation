package com.qa.pages;

import com.qa.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import java.time.Duration;

/**
 * QTrip filtreleme paneli için Page Object sınıfı
 * Duration ve Category filtreleme işlemleri
 */
public class FiltersPanel extends BasePage {

    private By durationDropdown = By.id("duration-select");
    private By categoryDropdown = By.id("category-select");
    private By durationClearButton = By.xpath("//select[@id='duration-select']/../div[contains(text(), 'Clear')]");
    private By categoryClearButton = By.xpath("//select[@id='category-select']/../div[contains(text(), 'Clear')]");

    public FiltersPanel(WebDriver driver) {
        super(driver);
    }

    /**
     * Duration filtresini uygular
     * @param rangeText filtre metni (örn: "2-6 Hours")
     */
    public void filterByDuration(String rangeText) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.presenceOfElementLocated(durationDropdown));
            
            WebElement dropdown = driver.findElement(durationDropdown);
            Select select = new Select(dropdown);
            select.selectByVisibleText(rangeText);
            Thread.sleep(2000);
            
        } catch (Exception e) {
            System.out.println("Duration filtresi hatası: " + e.getMessage());
        }
    }

    /**
     * Category filtresini uygular
     * @param catText kategori metni (örn: "Cycling Routes")
     */
    public void filterByCategory(String catText) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.presenceOfElementLocated(categoryDropdown));
            
            WebElement dropdown = driver.findElement(categoryDropdown);
            Select select = new Select(dropdown);
            select.selectByVisibleText(catText);
            Thread.sleep(2000);
            
        } catch (Exception e) {
            System.out.println("Category filtresi hatası: " + e.getMessage());
        }
    }

    /**
     * Tüm filtreleri temizler
     */
    public void clearAll() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            
            try {
                wait.until(ExpectedConditions.elementToBeClickable(durationClearButton));
                click(durationClearButton);
                Thread.sleep(1000);
            } catch (Exception e) {
            }
            
            try {
                wait.until(ExpectedConditions.elementToBeClickable(categoryClearButton));
                click(categoryClearButton);
                Thread.sleep(1000);
            } catch (Exception e) {
            }
            
            Thread.sleep(1000);
            
        } catch (Exception e) {
            System.out.println("Filtre temizleme hatası: " + e.getMessage());
        }
    }
}
