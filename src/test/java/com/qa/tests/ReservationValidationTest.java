package com.qa.tests;

import com.qa.base.BaseTest;
import com.qa.pages.HomePage;
import com.qa.pages.LoginPage;
import com.qa.pages.AdventuresResultsPage;
import com.qa.pages.AdventureDetailPage;
import com.qa.utils.ConfigReader;
import com.qa.utils.DataReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.util.Map;

/**
 * Rezervasyon validasyon test sınıfı (TC09)
 * Negatif rezervasyon testi - validasyon hataları
 */
public class ReservationValidationTest extends BaseTest {

    private String cityName;
    private String customerName;
    private String validDate;
    private String pastDate;
    private int persons;
    private int zeroPersons;

    @BeforeMethod
    public void loginBeforeTest() {
        // Test datasını oku
        Map<String, Object> validationData = DataReader.getValidationTestData();
        customerName = (String) validationData.get("customerName");
        cityName = (String) validationData.get("city");
        validDate = (String) validationData.get("validDate");
        pastDate = (String) validationData.get("pastDate");
        persons = (Integer) validationData.get("persons");
        zeroPersons = (Integer) validationData.get("zeroPersons");
        
        // Login yap
        String loginUrl = ConfigReader.get("loginUrl");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(loginUrl);
        
        Map<String, String> validUser = DataReader.getValidUsers().get(0);
        loginPage.enterEmail(validUser.get("email"));
        loginPage.enterPassword(validUser.get("password"));
        loginPage.clickLogin();
    }

    @Test(description = "TC09: Boş tarih ile rezervasyon testi", enabled = false)
    public void testReservationWithEmptyDate() {
        // Ana sayfayı aç ve şehir ara
        String baseUrl = ConfigReader.get("baseUrl");
        HomePage homePage = new HomePage(driver);
        homePage.open(baseUrl);
        homePage.searchCity(cityName);
        
        // Sonuç sayfasından ilk kartı aç
        AdventuresResultsPage resultsPage = new AdventuresResultsPage(driver);
        Assert.assertTrue(resultsPage.isLoadedForCity(cityName), "Sonuç sayfası yüklenmedi");
        
        resultsPage.openFirstCard();
        
        // Detay sayfası kontrolü
        AdventureDetailPage detailPage = new AdventureDetailPage(driver);
        Assert.assertTrue(detailPage.isLoaded(), "Detay sayfası yüklenmedi");
        
        // Rezervasyon formunu boş tarih ile doldur
        detailPage.enterName(customerName);
        detailPage.selectDate("");
        detailPage.setPersons(persons);
        
        // Rezervasyonu yapmaya çalış
        detailPage.clickReserve();
        
        // Başarı mesajının görünmediğini kontrol et
        Assert.assertFalse(detailPage.isSuccessVisible(), "Boş tarih ile rezervasyon başarılı oldu (hata!)");
        
        System.out.println("Boş tarih rezervasyon validasyon testi çalıştırıldı");
    }

    @Test(description = "TC09: Sıfır kişi ile rezervasyon testi", enabled = false)
    public void testReservationWithZeroPersons() {
        // Ana sayfayı aç ve şehir ara
        String baseUrl = ConfigReader.get("baseUrl");
        HomePage homePage = new HomePage(driver);
        homePage.open(baseUrl);
        homePage.searchCity(cityName);
        
        // Sonuç sayfasından ilk kartı aç
        AdventuresResultsPage resultsPage = new AdventuresResultsPage(driver);
        Assert.assertTrue(resultsPage.isLoadedForCity(cityName), "Sonuç sayfası yüklenmedi");
        
        resultsPage.openFirstCard();
        
        // Detay sayfası kontrolü
        AdventureDetailPage detailPage = new AdventureDetailPage(driver);
        Assert.assertTrue(detailPage.isLoaded(), "Detay sayfası yüklenmedi");
        
        // Rezervasyon formunu sıfır kişi ile doldur
        detailPage.enterName(customerName);
        detailPage.selectDate(validDate);
        detailPage.setPersons(zeroPersons);
        
        // Rezervasyonu yapmaya çalış
        detailPage.clickReserve();
        
        // Başarı mesajının görünmediğini kontrol et
        Assert.assertFalse(detailPage.isSuccessVisible(), "Sıfır kişi ile rezervasyon başarılı oldu (hata!)");
        
        System.out.println("Sıfır kişi rezervasyon validasyon testi çalıştırıldı");
    }

    @Test(description = "TC09: Boş isim ile rezervasyon testi", enabled = false)
    public void testReservationWithEmptyName() {
        // Ana sayfayı aç ve şehir ara
        String baseUrl = ConfigReader.get("baseUrl");
        HomePage homePage = new HomePage(driver);
        homePage.open(baseUrl);
        homePage.searchCity(cityName);
        
        // Sonuç sayfasından ilk kartı aç
        AdventuresResultsPage resultsPage = new AdventuresResultsPage(driver);
        Assert.assertTrue(resultsPage.isLoadedForCity(cityName), "Sonuç sayfası yüklenmedi");
        
        resultsPage.openFirstCard();
        
        // Detay sayfası kontrolü
        AdventureDetailPage detailPage = new AdventureDetailPage(driver);
        Assert.assertTrue(detailPage.isLoaded(), "Detay sayfası yüklenmedi");
        
        // Rezervasyon formunu boş isim ile doldur
        detailPage.enterName("");
        detailPage.selectDate(validDate);
        detailPage.setPersons(persons);
        
        // Rezervasyonu yapmaya çalış
        detailPage.clickReserve();
        
        // Başarı mesajının görünmediğini kontrol et
        Assert.assertFalse(detailPage.isSuccessVisible(), "Boş isim ile rezervasyon başarılı oldu (hata!)");
        
        System.out.println("Boş isim rezervasyon validasyon testi çalıştırıldı");
    }

    @Test(description = "TC09: Geçmiş tarih ile rezervasyon testi", enabled = false)
    public void testReservationWithPastDate() {
        // Ana sayfayı aç ve şehir ara
        String baseUrl = ConfigReader.get("baseUrl");
        HomePage homePage = new HomePage(driver);
        homePage.open(baseUrl);
        homePage.searchCity(cityName);
        
        // Sonuç sayfasından ilk kartı aç
        AdventuresResultsPage resultsPage = new AdventuresResultsPage(driver);
        Assert.assertTrue(resultsPage.isLoadedForCity(cityName), "Sonuç sayfası yüklenmedi");
        
        resultsPage.openFirstCard();
        
        // Detay sayfası kontrolü
        AdventureDetailPage detailPage = new AdventureDetailPage(driver);
        Assert.assertTrue(detailPage.isLoaded(), "Detay sayfası yüklenmedi");
        
        // Rezervasyon formunu geçmiş tarih ile doldur
        detailPage.enterName(customerName);
        detailPage.selectDate(pastDate);
        detailPage.setPersons(persons);
        
        // Rezervasyonu yapmaya çalış
        detailPage.clickReserve();
        
        // Başarı mesajının görünmediğini kontrol et
        Assert.assertFalse(detailPage.isSuccessVisible(), "Geçmiş tarih ile rezervasyon başarılı oldu (hata!)");
        
        System.out.println("Geçmiş tarih rezervasyon validasyon testi çalıştırıldı");
    }
}
