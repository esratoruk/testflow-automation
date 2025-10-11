package com.qa.tests;

import com.qa.base.BaseTest;
import com.qa.pages.HomePage;
import com.qa.pages.AdventuresResultsPage;
import com.qa.utils.ConfigReader;
import com.qa.utils.DataReader;
import com.fasterxml.jackson.databind.JsonNode;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * Şehir arama işlevselliği test sınıfı (TC05)
 * QTrip uygulaması için şehir arama ve sonuç sayfası yüklenme testleri
 */
public class SearchTest extends BaseTest {

    @DataProvider(name = "cities")
    public Object[][] getCities() {
        JsonNode root = DataReader.readJson("src/test/resources/data/cities.json");
        JsonNode cities = root.get("cities");
        Object[][] data = new Object[cities.size()][2];

        for (int i = 0; i < cities.size(); i++) {
            data[i][0] = cities.get(i).get("name").asText();
            data[i][1] = cities.get(i).get("displayName").asText();
        }
        return data;
    }

    @Test(dataProvider = "cities", description = "TC05: Şehir arama ve sonuç sayfası yükleme testi")
    public void testCitySearch(String cityName, String displayName) {
        String baseUrl = ConfigReader.get("baseUrl");
        HomePage homePage = new HomePage(driver);
        homePage.open(baseUrl);
        
        Assert.assertTrue(homePage.isLoaded(), "Ana sayfa yüklenmedi");
        
        homePage.searchCity(cityName);
        
        AdventuresResultsPage resultsPage = new AdventuresResultsPage(driver);
        boolean isLoaded = resultsPage.isLoadedForCity(cityName);
        Assert.assertTrue(isLoaded, "Sonuç sayfası " + displayName + " için yüklenmedi");
        
        int resultCount = resultsPage.getResultCount();
        Assert.assertTrue(resultCount >= 0, "Sonuç sayısı negatif olamaz");
        
        System.out.println("Şehir arama testi çalıştırıldı: " + cityName + " (" + displayName + ")");
    }

}

