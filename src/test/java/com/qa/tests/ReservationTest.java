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
import org.testng.annotations.Test;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Map;

/**
 * Rezervasyon E2E test sınıfı
 */
public class ReservationTest extends BaseTest {

    @Test(description = "Rezervasyon E2E testi")
    public void testReservationE2E() {
        Map<String, Object> reservationData = DataReader.getReservations().get(0);
        String customerName = (String) reservationData.get("customerName");
        int persons = (Integer) reservationData.get("persons");
        String cityName = (String) reservationData.get("city");
        
        String loginUrl = ConfigReader.get("loginUrl");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(loginUrl);
        
        Map<String, String> validUser = DataReader.getValidUsers().get(0);
        loginPage.enterEmail(validUser.get("email"));
        loginPage.enterPassword(validUser.get("password"));
        loginPage.clickLogin();
        
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        String baseUrl = ConfigReader.get("baseUrl");
        HomePage homePage = new HomePage(driver);
        homePage.open(baseUrl);
        homePage.searchCity(cityName);
        
        AdventuresResultsPage resultsPage = new AdventuresResultsPage(driver);
        Assert.assertTrue(resultsPage.isLoadedForCity(cityName), "Sonuç sayfası yüklenmedi");
        
        int resultCount = resultsPage.getResultCount();
        Assert.assertTrue(resultCount > 0, "Kart bulunamadı");
        
        resultsPage.openFirstCard();
        
        AdventureDetailPage detailPage = new AdventureDetailPage(driver);
        Assert.assertTrue(detailPage.isLoaded(), "Detay sayfası yüklenmedi");
        
        detailPage.waitForPageLoad();
        
        String adventureName = detailPage.getAdventureName();
        
        detailPage.enterName(customerName);
        
        LocalDate tomorrow = LocalDate.now().plusDays(1);
        String tomorrowDate = tomorrow.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        detailPage.selectDate(tomorrowDate);
        
        detailPage.setPersons(persons);
        detailPage.clickReserve();
        
        Assert.assertTrue(detailPage.isSuccessVisible(), "Rezervasyon başarı mesajı görünmedi");
        
        detailPage.goToReservations();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        ReservationsPage reservationsPage = new ReservationsPage(driver);
        Assert.assertTrue(reservationsPage.isLoaded(), "Reservations sayfası yüklenmedi");
        
        int reservationCount = reservationsPage.getReservationCount();
        Assert.assertTrue(reservationCount > 0, "Rezervasyon listesi boş");
        
        if (!adventureName.isEmpty()) {
            Assert.assertTrue(reservationsPage.hasLatestReservationFor(adventureName), 
                             "En son rezervasyon doğru adventure için değil");
        }
        
        System.out.println("Rezervasyon E2E testi çalıştırıldı: " + adventureName + " (" + cityName + ", " + customerName + ", " + persons + " kişi)");
    }
}
