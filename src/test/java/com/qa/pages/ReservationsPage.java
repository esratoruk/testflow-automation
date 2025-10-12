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
 * Rezervasyonlar sayfası Page Object
 */
public class ReservationsPage extends BasePage {

    private By reservationTable = By.id("reservation-table");
    private By reservationRows = By.cssSelector("#reservation-table tr");
    private By cancelButton = By.id("cancel-adventure");
    private By noReservationsMessage = By.id("no-reservation-banner");
    private By pageTitle = By.xpath("//h1[contains(text(), 'Your Reservations')]");

    public ReservationsPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Sayfa yüklendi mi?
     */
    public boolean isLoaded() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            
            String currentUrl = driver.getCurrentUrl();
            boolean urlCheck = currentUrl.contains("/reservations") || currentUrl.contains("/bookings");
            boolean titleCheck = false;
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle));
                titleCheck = true;
            } catch (Exception e) {
                titleCheck = false;
            }
            
            return urlCheck || titleCheck;
            
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Rezervasyon sayısı
     */
    public int getReservationCount() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.presenceOfElementLocated(reservationTable));
            
            List<WebElement> rows = driver.findElements(reservationRows);
            return rows.size();
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * Adventure için rezervasyon var mı?
     */
    public boolean hasLatestReservationFor(String adventureName) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.presenceOfElementLocated(reservationTable));
            
            List<WebElement> rows = driver.findElements(reservationRows);
            if (rows.size() > 0) {
                WebElement latestRow = rows.get(0);
                String rowText = latestRow.getText().toLowerCase();
                return rowText.contains(adventureName.toLowerCase());
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Son rezervasyonu iptal et
     */
    public void cancelLatest() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.presenceOfElementLocated(reservationTable));
            
            List<WebElement> cancelButtons = driver.findElements(cancelButton);
            if (cancelButtons.size() > 0) {
                WebElement firstCancelBtn = cancelButtons.get(0);
                wait.until(ExpectedConditions.elementToBeClickable(firstCancelBtn));
                firstCancelBtn.click();
                Thread.sleep(2000);
            }
        } catch (Exception e) {
            System.out.println("Rezervasyon iptal etme hatası: " + e.getMessage());
        }
    }

    /**
     * Rezervasyon listesi boş mu?
     */
    public boolean isEmpty() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(noReservationsMessage));
                return true;
            } catch (Exception e) {
                return getReservationCount() == 0;
            }
        } catch (Exception e) {
            return getReservationCount() == 0;
        }
    }
}
