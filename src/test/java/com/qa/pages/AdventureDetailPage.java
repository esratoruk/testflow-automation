package com.qa.pages;

import com.qa.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

/**
 * Adventure detay sayfası Page Object
 */
public class AdventureDetailPage extends BasePage {

    private By adventureName = By.id("adventure-name");
    private By photoGallery = By.id("photo-gallery");
    private By adventureDetailCard = By.cssSelector(".adventure-detail-card");
    
    // Rezervasyon formu element lokatörleri
    private By nameInput = By.name("name");
    private By dateInput = By.name("date");
    private By personsInput = By.name("person");
    private By reservationCost = By.id("reservation-cost");
    private By reserveButton = By.cssSelector("button.reserve-button");
    private By successMessage = By.id("reserved-banner");
    private By reservationsLink = By.xpath("//a[contains(text(), 'Reservations')]");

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
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.presenceOfElementLocated(adventureName));
            wait.until(ExpectedConditions.presenceOfElementLocated(photoGallery));
            Thread.sleep(3000);
            
            By reservationPanel = By.id("reservation-panel-available");
            wait.until(ExpectedConditions.presenceOfElementLocated(reservationPanel));
            wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput));
            
        } catch (Exception e) {
            System.out.println("Sayfa yükleme bekleme hatası: " + e.getMessage());
        }
    }

    /**
     * Rezervasyon formunda isim alanına yazar
     * @param name yazılacak isim
     */
    public void enterName(String name) {
        try {
            By reservationPanelAvailable = By.id("reservation-panel-available");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            
            wait.until(driver -> {
                try {
                    String display = driver.findElement(reservationPanelAvailable).getCssValue("display");
                    return !"none".equals(display);
                } catch (Exception e) {
                    return false;
                }
            });
            
            wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput));
            type(nameInput, name);
        } catch (Exception e) {
            System.out.println("İsim girme hatası: " + e.getMessage());
        }
    }

    /**
     * Rezervasyon tarihini seçer
     * @param date yyyy-mm-dd formatında tarih
     */
    public void selectDate(String date) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.visibilityOfElementLocated(dateInput));
            type(dateInput, date);
        } catch (Exception e) {
            System.out.println("Tarih seçme hatası: " + e.getMessage());
        }
    }

    /**
     * Kişi sayısını ayarlar
     * @param count kişi sayısı
     */
    public void setPersons(int count) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement personsField = wait.until(ExpectedConditions.visibilityOfElementLocated(personsInput));
            personsField.clear();
            personsField.sendKeys(String.valueOf(count));
            Thread.sleep(500);
        } catch (Exception e) {
            System.out.println("Kişi sayısı ayarlama hatası: " + e.getMessage());
        }
    }

    /**
     * Reserve butonuna tıklar
     */
    public void clickReserve() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.elementToBeClickable(reserveButton));
            click(reserveButton);
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println("Rezervasyon butonu tıklama hatası: " + e.getMessage());
        }
    }

    /**
     * Rezervasyon başarı mesajının görünür olup olmadığını kontrol eder
     * @return başarı mesajı görünürse true
     */
    public boolean isSuccessVisible() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Header'daki Reservations linkine tıklar
     */
    public void goToReservations() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.elementToBeClickable(reservationsLink));
            click(reservationsLink);
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println("Reservations link tıklama hatası: " + e.getMessage());
        }
    }
}

