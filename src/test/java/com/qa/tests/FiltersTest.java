package com.qa.tests;

import com.qa.base.BaseTest;
import com.qa.pages.HomePage;
import com.qa.pages.AdventuresResultsPage;
import com.qa.pages.FiltersPanel;
import com.qa.utils.ConfigReader;
import com.qa.utils.DataReader;
import com.fasterxml.jackson.databind.JsonNode;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * Filtreleme işlevselliği test sınıfı (TC06)
 * Duration ve Category filtrelerinin çalışmasını test eder
 */
public class FiltersTest extends BaseTest {

    @DataProvider(name = "filterScenarios")
    public Object[][] getFilterScenarios() {
        JsonNode root = DataReader.readJson("src/test/resources/data/filters.json");
        JsonNode scenarios = root.get("testScenarios");
        Object[][] data = new Object[scenarios.size()][4];

        for (int i = 0; i < scenarios.size(); i++) {
            data[i][0] = scenarios.get(i).get("testName").asText();
            data[i][1] = scenarios.get(i).get("duration").asText();
            data[i][2] = scenarios.get(i).get("category").asText();
            data[i][3] = scenarios.get(i).get("expectedBehavior").asText();
        }
        return data;
    }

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

    @Test(dataProvider = "filterScenarios", description = "TC06: Duration ve Category filtre testi")
    public void testFiltersAndClear(String testName, String duration, String category, String expectedBehavior) {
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
        
        FiltersPanel filtersPanel = new FiltersPanel(driver);
        
        if (!duration.isEmpty()) {
            filtersPanel.filterByDuration(duration);
        }
        
        if (!category.isEmpty()) {
            filtersPanel.filterByCategory(category);
        }
        
        int afterFilterCount = resultsPage.getResultCount();
        Assert.assertTrue(afterFilterCount <= initialCount, "Filtre sonucu ilk sonuçtan fazla olamaz");
        
        filtersPanel.clearAll();
        
        int afterClearCount = resultsPage.getResultCount();
        Assert.assertTrue(afterClearCount >= afterFilterCount, "Temizleme sonrası sonuç sayısı artmalı");
        
        System.out.println("Filtre testi çalıştırıldı: " + testName);
    }

    @Test(dataProvider = "cities", description = "TC06: Sadece Duration filtre testi")
    public void testDurationFilterOnly(String cityName) {
        JsonNode root = DataReader.readJson("src/test/resources/data/filters.json");
        String durationFilter = root.get("durationFilters").get(0).get("displayName").asText();
        
        String baseUrl = ConfigReader.get("baseUrl");
        HomePage homePage = new HomePage(driver);
        homePage.open(baseUrl);
        homePage.searchCity(cityName);
        
        AdventuresResultsPage resultsPage = new AdventuresResultsPage(driver);
        FiltersPanel filtersPanel = new FiltersPanel(driver);
        
        int initialCount = resultsPage.getResultCount();
        filtersPanel.filterByDuration(durationFilter);
        int afterFilter = resultsPage.getResultCount();
        
        Assert.assertTrue(afterFilter <= initialCount, "Duration filtresi çalışmadı");
        
        System.out.println("Duration filtre testi çalıştırıldı: " + cityName);
    }

    @Test(dataProvider = "cities", description = "TC06: Sadece Category filtre testi")
    public void testCategoryFilterOnly(String cityName) {
        JsonNode root = DataReader.readJson("src/test/resources/data/filters.json");
        String categoryFilter = root.get("categoryFilters").get(1).get("displayName").asText();
        
        String baseUrl = ConfigReader.get("baseUrl");
        HomePage homePage = new HomePage(driver);
        homePage.open(baseUrl);
        homePage.searchCity(cityName);
        
        AdventuresResultsPage resultsPage = new AdventuresResultsPage(driver);
        FiltersPanel filtersPanel = new FiltersPanel(driver);
        
        int initialCount = resultsPage.getResultCount();
        filtersPanel.filterByCategory(categoryFilter);
        int afterFilter = resultsPage.getResultCount();
        
        Assert.assertTrue(afterFilter <= initialCount, "Category filtresi çalışmadı");
        
        System.out.println("Category filtre testi çalıştırıldı: " + cityName);
    }
}

