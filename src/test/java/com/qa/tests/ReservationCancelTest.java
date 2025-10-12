package com.qa.tests;

import com.qa.base.BaseTest;
import com.qa.pages.HomePage;
import com.qa.pages.LoginPage;
import com.qa.pages.AdventuresResultsPage;
import com.qa.pages.AdventureDetailPage;
import com.qa.pages.ReservationsPage;
import com.qa.utils.ConfigReader;
import com.qa.utils.DataReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Map;

/**
 * Rezervasyon iptal işlevselliği test sınıfı (TC08)
 * Rezervasyon iptal testi
 */
public class ReservationCancelTest extends BaseTest {

    private String cityName;
    private String customerName;
    private int personsCount;

    /**
     * Test öncesi login yap ve rezervasyon oluştur (eğer yoksa)
     */
    @BeforeMethod
    public void ensureReservationExists() {
        // Test datasını oku
        Map<String, Object> cancelData = DataReader.getCancelTestData();
        customerName = (String) cancelData.get("customerName");
        personsCount = (Integer) cancelData.get("persons");
        cityName = (String) cancelData.get("city");
        
        // Login yap
        String loginUrl = ConfigReader.get("loginUrl");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(loginUrl);
        
        Map<String, String> validUser = DataReader.getValidUsers().get(0);
        loginPage.enterEmail(validUser.get("email"));
        loginPage.enterPassword(validUser.get("password"));
        loginPage.clickLogin();
        
        // Reservations sayfasına git
        String reservationsUrl = ConfigReader.get("baseUrl") + "/pages/adventures/reservations/";
        driver.get(reservationsUrl);
        
        ReservationsPage reservationsPage = new ReservationsPage(driver);
        
        // Eğer rezervasyon yoksa, yeni bir tane oluştur
        if (reservationsPage.isEmpty() || reservationsPage.getReservationCount() == 0) {
            createTestReservation();
        }
    }

    /**
     * Test için rezervasyon oluşturur
     */
    private void createTestReservation() {
        // Ana sayfayı aç ve şehir ara
        String baseUrl = ConfigReader.get("baseUrl");
        HomePage homePage = new HomePage(driver);
        homePage.open(baseUrl);
        homePage.searchCity(cityName);
        
        // Sonuç sayfasından ilk kartı aç
        AdventuresResultsPage resultsPage = new AdventuresResultsPage(driver);
        resultsPage.openFirstCard();
        
        // Detay sayfasında rezervasyon yap
        AdventureDetailPage detailPage = new AdventureDetailPage(driver);
        detailPage.waitForPageLoad();
        detailPage.enterName(customerName);
        
        LocalDate tomorrow = LocalDate.now().plusDays(1);
        String tomorrowDate = tomorrow.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        detailPage.selectDate(tomorrowDate);
        
        detailPage.setPersons(personsCount);
        detailPage.clickReserve();
        
        // Reservations sayfasına git
        detailPage.goToReservations();
    }

    @Test(description = "TC08: Rezervasyon iptal testi", enabled = false)
    public void testCancelReservation() {
        // Reservations sayfasına git
        String reservationsUrl = ConfigReader.get("baseUrl") + "/pages/adventures/reservations/";
        driver.get(reservationsUrl);
        
        ReservationsPage reservationsPage = new ReservationsPage(driver);
        Assert.assertTrue(reservationsPage.isLoaded(), "Reservations sayfası yüklenmedi");
        
        // İptal öncesi rezervasyon sayısını al
        int beforeCount = reservationsPage.getReservationCount();
        Assert.assertTrue(beforeCount > 0, "İptal edilecek rezervasyon bulunamadı");
        
        // En son rezervasyonu iptal et
        reservationsPage.cancelLatest();
        
        // Sayfa yenilenmesi için kısa bekleme
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // İptal sonrası rezervasyon sayısını kontrol et
        int afterCount = reservationsPage.getReservationCount();
        
        // Rezervasyon sayısının azaldığını veya liste boşaldığını kontrol et
        boolean isReduced = afterCount < beforeCount;
        boolean isEmpty = reservationsPage.isEmpty();
        
        Assert.assertTrue(isReduced || isEmpty, 
                         "Rezervasyon iptal edilmedi. Önceki: " + beforeCount + ", Sonraki: " + afterCount);
        
        System.out.println("Rezervasyon iptal testi çalıştırıldı. Önceki: " + beforeCount + ", Sonraki: " + afterCount);
    }
}
