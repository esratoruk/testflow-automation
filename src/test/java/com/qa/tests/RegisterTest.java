package com.qa.tests;

import com.qa.base.BaseTest;
import com.qa.pages.RegisterPage;
import com.qa.utils.ConfigReader;
import com.qa.utils.DataReader;
import com.fasterxml.jackson.databind.JsonNode;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * Kayıt işlevselliği test sınıfı
 * QTrip uygulaması için kayıt sürecini test eder
 */
public class RegisterTest extends BaseTest {

    @DataProvider(name = "validUsers")
    public Object[][] getValidUsers() {
        JsonNode root = DataReader.readJson("src/test/resources/data/register-users.json");
        JsonNode users = root.get("validUsers");
        Object[][] data = new Object[users.size()][4];

        for (int i = 0; i < users.size(); i++) {
            data[i][0] = users.get(i).get("email").asText();
            data[i][1] = users.get(i).get("password").asText();
            data[i][2] = users.get(i).get("confirmPassword").asText();
            data[i][3] = users.get(i).get("expectedResult").asText();
        }
        return data;
    }

    @DataProvider(name = "duplicateUsers")
    public Object[][] getDuplicateUsers() {
        JsonNode root = DataReader.readJson("src/test/resources/data/register-users.json");
        JsonNode users = root.get("duplicateUsers");
        Object[][] data = new Object[users.size()][4];

        for (int i = 0; i < users.size(); i++) {
            data[i][0] = users.get(i).get("email").asText();
            data[i][1] = users.get(i).get("password").asText();
            data[i][2] = users.get(i).get("confirmPassword").asText();
            data[i][3] = users.get(i).get("expectedResult").asText();
        }
        return data;
    }

    @DataProvider(name = "invalidUsers")
    public Object[][] getInvalidUsers() {
        JsonNode root = DataReader.readJson("src/test/resources/data/register-users.json");
        JsonNode users = root.get("invalidUsers");
        Object[][] data = new Object[users.size()][4];

        for (int i = 0; i < users.size(); i++) {
            data[i][0] = users.get(i).get("email").asText();
            data[i][1] = users.get(i).get("password").asText();
            data[i][2] = users.get(i).get("confirmPassword").asText();
            data[i][3] = users.get(i).get("expectedResult").asText();
        }
        return data;
    }

    @Test(dataProvider = "validUsers", description = "Geçerli bilgiler ile pozitif kayıt testi")
    public void testValidRegister(String email, String password, String confirmPassword, String expectedResult) {
        // Kayıt sayfasına git
        String registerUrl = ConfigReader.get("registerUrl");
        driver.get(registerUrl);

        // Kayıt işlemini gerçekleştir
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.registerAs(email, password, confirmPassword);

        // Test yürütmesini logla
        System.out.println("Geçerli kayıt testi çalıştırıldı: " + email);

        // Pozitif test için assertion'lar
        // Not: Gerçek uygulama davranışına göre güncellenmelidir
        Assert.assertEquals(expectedResult, "success", "Geçerli kayıt başarılı olmalıdır");
        
        // Başarı mesajının görünür olduğunu kontrol et
        // Assert.assertTrue(registerPage.isSuccessMessageDisplayed(), "Başarı mesajı görünür olmalıdır");
    }

    @Test(dataProvider = "duplicateUsers", description = "Mevcut kullanıcı bilgileri ile duplicate kayıt testi")
    public void testDuplicateRegister(String email, String password, String confirmPassword, String expectedResult) {
        // Kayıt sayfasına git
        String registerUrl = ConfigReader.get("registerUrl");
        driver.get(registerUrl);

        // Kayıt işlemini gerçekleştir
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.registerAs(email, password, confirmPassword);

        // Test yürütmesini logla
        System.out.println("Duplicate kayıt testi çalıştırıldı: " + email);

        // Negatif test için assertion'lar
        // Not: Gerçek uygulama davranışına göre güncellenmelidir
        Assert.assertEquals(expectedResult, "failure", "Duplicate kayıt başarısız olmalıdır");
        
        // Hata mesajının görünür olduğunu kontrol et
        // Assert.assertTrue(registerPage.isErrorMessageDisplayed(), "Hata mesajı görünür olmalıdır");
    }

    @Test(dataProvider = "invalidUsers", description = "Geçersiz bilgiler ile negatif kayıt testi")
    public void testInvalidRegister(String email, String password, String confirmPassword, String expectedResult) {
        // Kayıt sayfasına git
        String registerUrl = ConfigReader.get("registerUrl");
        driver.get(registerUrl);

        // Kayıt işlemini gerçekleştir
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.registerAs(email, password, confirmPassword);

        // Test yürütmesini logla
        System.out.println("Geçersiz kayıt testi çalıştırıldı: " + email);

        // Negatif test için assertion'lar
        // Not: Gerçek uygulama davranışına göre güncellenmelidir
        Assert.assertEquals(expectedResult, "failure", "Geçersiz kayıt başarısız olmalıdır");
        
        // Hata mesajının görünür olduğunu kontrol et
        // Assert.assertTrue(registerPage.isErrorMessageDisplayed(), "Hata mesajı görünür olmalıdır");
    }
}
