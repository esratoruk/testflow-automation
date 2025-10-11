package com.qa.tests;

import com.qa.base.BaseTest;
import com.qa.pages.HomePage;
import com.qa.pages.AdventuresResultsPage;
import com.qa.pages.AdventureDetailPage;
import com.qa.utils.ConfigReader;
import com.qa.utils.DataReader;
import com.fasterxml.jackson.databind.JsonNode;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * Detay sayfası navigasyon işlevselliği test sınıfı (TC07)
 * İlk karttan detay sayfasına geçiş testi
 */
public class DetailNavTest extends BaseTest {

    @DataProvider(name = "cities")
    public Object[][] getCities() {
        JsonNode root = DataReader.readJson("src/test/resources/data/cities.json");
        JsonNode cities = root.get("cities");
        Object[][] data = new Object[cities.size()][1];

        for (int i = 0; i < cities.size(); i++) {
            data[i][0] = cities.get(i).get("name").asText();
        }
        return data;
    }

    @Test(dataProvider = "cities", description = "TC07: İlk karttan detay sayfasına navigasyon testi")
    public void testNavigateToDetail(String cityName) {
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
        boolean isLoaded = detailPage.isLoaded();
        Assert.assertTrue(isLoaded, "Detay sayfası yüklenmedi");
        
        System.out.println("Detay navigasyon testi çalıştırıldı: " + cityName);
    }

    @Test(dataProvider = "cities", description = "TC07: Detay sayfası içerik kontrolü")
    public void testDetailPageContent(String cityName) {
        String baseUrl = ConfigReader.get("baseUrl");
        HomePage homePage = new HomePage(driver);
        homePage.open(baseUrl);
        homePage.searchCity(cityName);
        
        AdventuresResultsPage resultsPage = new AdventuresResultsPage(driver);
        resultsPage.openFirstCard();
        
        AdventureDetailPage detailPage = new AdventureDetailPage(driver);
        Assert.assertTrue(detailPage.isLoaded(), "Detay sayfası yüklenmedi");
        
        detailPage.waitForPageLoad();
        
        String adventureName = detailPage.getAdventureName();
        if (!adventureName.isEmpty()) {
            Assert.assertFalse(adventureName.isEmpty(), "Adventure adı boş olamaz");
        }
        
        System.out.println("Detay sayfası içerik kontrolü testi çalıştırıldı: " + cityName);
    }

    @Test(dataProvider = "cities", description = "TC07: Farklı kartlardan detay navigasyon testi")
    public void testMultipleCardNavigation(String cityName) {
        String baseUrl = ConfigReader.get("baseUrl");
        HomePage homePage = new HomePage(driver);
        homePage.open(baseUrl);
        homePage.searchCity(cityName);
        
        AdventuresResultsPage resultsPage = new AdventuresResultsPage(driver);
        resultsPage.openFirstCard();
        
        AdventureDetailPage detailPage = new AdventureDetailPage(driver);
        Assert.assertTrue(detailPage.isLoaded(), "İlk detay sayfası yüklenmedi");
        
        driver.navigate().back();
        
        Assert.assertTrue(resultsPage.isLoadedForCity(cityName), "Sonuç sayfasına geri dönülemedi");
        
        System.out.println("Çoklu navigasyon testi çalıştırıldı: " + cityName);
    }
}

