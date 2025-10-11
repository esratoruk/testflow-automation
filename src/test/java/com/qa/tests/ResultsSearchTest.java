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
 * Sonuç içi arama işlevselliği test sınıfı (TC06b)
 * "Search adventures" input ile sonuçlar içinde arama testi
 */
public class ResultsSearchTest extends BaseTest {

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

    @DataProvider(name = "searchTerms")
    public Object[][] getSearchTerms() {
        JsonNode root = DataReader.readJson("src/test/resources/data/search-terms.json");
        JsonNode terms = root.get("validSearchTerms");
        Object[][] data = new Object[terms.size()][3];

        for (int i = 0; i < terms.size(); i++) {
            data[i][0] = terms.get(i).get("term").asText();
            data[i][1] = terms.get(i).get("expectedBehavior").asText();
            data[i][2] = terms.get(i).get("shouldReduceResults").asBoolean();
        }
        return data;
    }

    @Test(dataProvider = "searchTerms", description = "TC06b: Sonuç içi arama ve temizleme testi", enabled = false)
    public void testSearchWithinResults(String searchTerm, String expectedBehavior, boolean shouldReduceResults) {
        JsonNode root = DataReader.readJson("src/test/resources/data/cities.json");
        String cityName = root.get("cities").get(0).get("name").asText();
        
        String baseUrl = ConfigReader.get("baseUrl");
        HomePage homePage = new HomePage(driver);
        homePage.open(baseUrl);
        homePage.searchCity(cityName);
        
        AdventuresResultsPage resultsPage = new AdventuresResultsPage(driver);
        Assert.assertTrue(resultsPage.isLoadedForCity(cityName), "Sonuç sayfası yüklenmedi");
        
        int initialCount = resultsPage.getResultCount();
        Assert.assertTrue(initialCount > 0, "İlk sonuç bulunamadı");
        
        resultsPage.searchWithinResults(searchTerm);
        
        int afterSearchCount = resultsPage.getResultCount();
        Assert.assertTrue(afterSearchCount <= initialCount, "Arama sonrası sonuç sayısı ilk sonuçtan fazla olamaz");
        
        resultsPage.clearSearchWithinResults();
        
        int afterClearCount = resultsPage.getResultCount();
        Assert.assertTrue(afterClearCount >= afterSearchCount, "Temizleme sonrası sonuç sayısı artmalı");
        
        System.out.println("Sonuç içi arama testi çalıştırıldı: " + searchTerm);
    }

    @Test(dataProvider = "cities", description = "TC06b: Farklı arama terimleri ile test", enabled = false)
    public void testMultipleSearchTerms(String cityName) {
        JsonNode root = DataReader.readJson("src/test/resources/data/search-terms.json");
        JsonNode terms = root.get("validSearchTerms");
        
        String baseUrl = ConfigReader.get("baseUrl");
        HomePage homePage = new HomePage(driver);
        homePage.open(baseUrl);
        homePage.searchCity(cityName);
        
        AdventuresResultsPage resultsPage = new AdventuresResultsPage(driver);
        int initialCount = resultsPage.getResultCount();
        
        for (int i = 0; i < terms.size() && i < 2; i++) {
            String term = terms.get(i).get("term").asText();
            resultsPage.searchWithinResults(term);
            int afterSearchCount = resultsPage.getResultCount();
            Assert.assertTrue(afterSearchCount <= initialCount, term + " arama çalışmadı");
            resultsPage.clearSearchWithinResults();
        }
        
        System.out.println("Çoklu arama terimi testi çalıştırıldı: " + cityName);
    }
}

