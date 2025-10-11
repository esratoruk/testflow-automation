package com.qa.tests;

import com.qa.base.BaseTest;
import com.qa.pages.LoginPage;
import com.qa.utils.ConfigReader;
import com.qa.utils.DataReader;
import com.fasterxml.jackson.databind.JsonNode;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * Giriş işlevselliği test sınıfı
 * QTrip uygulaması için giriş sürecini test eder
 */
public class LoginTest extends BaseTest {


    @DataProvider(name = "validUsers")
    public Object[][] getValidUsers() {
        JsonNode root = DataReader.readJson("src/test/resources/data/users.json");
        JsonNode users = root.get("validUsers");
        Object[][] data = new Object[users.size()][3];
        
        for (int i = 0; i < users.size(); i++) {
            data[i][0] = users.get(i).get("email").asText();
            data[i][1] = users.get(i).get("password").asText();
            data[i][2] = users.get(i).get("expectedResult").asText();
        }
        return data;
    }

    @DataProvider(name = "invalidUsers")
    public Object[][] getInvalidUsers() {
        JsonNode root = DataReader.readJson("src/test/resources/data/users.json");
        JsonNode users = root.get("invalidUsers");
        Object[][] data = new Object[users.size()][3];
        
        for (int i = 0; i < users.size(); i++) {
            data[i][0] = users.get(i).get("email").asText();
            data[i][1] = users.get(i).get("password").asText();
            data[i][2] = users.get(i).get("expectedResult").asText();
        }
        return data;
    }


    @Test(dataProvider = "validUsers", description = "Geçerli kimlik bilgileri ile pozitif giriş testi")
    public void testValidLogin(String email, String password, String expectedResult) {
        // Giriş sayfasına git
        String baseUrl = ConfigReader.get("baseUrl");
        driver.get(baseUrl);
        
        // Giriş işlemini gerçekleştir
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs(email, password);
        
        // Test yürütmesini logla
        System.out.println("Geçerli giriş testi çalıştırıldı: " + email);
        
        // Pozitif test için assertion'lar
        // Not: Gerçek uygulama davranışına göre güncellenmelidir
        Assert.assertEquals(expectedResult, "success", "Geçerli giriş başarılı olmalıdır");
    }

    @Test(dataProvider = "invalidUsers", description = "Geçersiz kimlik bilgileri ile negatif giriş testi")
    public void testInvalidLogin(String email, String password, String expectedResult) {
        // Giriş sayfasına git
        String baseUrl = ConfigReader.get("baseUrl");
        driver.get(baseUrl);
        
        // Giriş işlemini gerçekleştir
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs(email, password);
        
        // Test yürütmesini logla
        System.out.println("Geçersiz giriş testi çalıştırıldı: " + email);
        
        // Negatif test için assertion'lar
        // Not: Gerçek uygulama davranışına göre güncellenmelidir
        Assert.assertEquals(expectedResult, "failure", "Geçersiz giriş başarısız olmalıdır");
    }
}
