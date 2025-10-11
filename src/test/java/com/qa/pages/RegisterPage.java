package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

/**
 * QTrip kayıt sayfası için Page Object sınıfı
 * Kayıt sayfasındaki elementler ve işlemler
 */
public class RegisterPage extends BasePage {

    // Kayıt sayfası element lokatörleri - QTrip register sayfasının gerçek yapısına göre
    private By emailField = By.id("floatingInput");
    private By passwordField = By.name("password");
    private By confirmPasswordField = By.name("confirmpassword");
    private By registerBtn = By.className("btn-login");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Email alanına metin yazar
     * @param email yazılacak email adresi
     */
    public void enterEmail(String email) {
        if (email != null && !email.isEmpty()) {
            try {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
                wait.until(ExpectedConditions.presenceOfElementLocated(emailField));
                type(emailField, email);
            } catch (Exception e) {
                System.out.println("Email field not found: " + e.getMessage());
            }
        }
    }

    /**
     * Şifre alanına metin yazar
     * @param password yazılacak şifre
     */
    public void enterPassword(String password) {
        if (password != null && !password.isEmpty()) {
            try {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
                wait.until(ExpectedConditions.presenceOfElementLocated(passwordField));
                type(passwordField, password);
            } catch (Exception e) {
                System.out.println("Password field not found: " + e.getMessage());
            }
        }
    }

    /**
     * Şifre onay alanına metin yazar
     * @param confirmPassword yazılacak şifre onayı
     */
    public void enterConfirmPassword(String confirmPassword) {
        if (confirmPassword != null && !confirmPassword.isEmpty()) {
            try {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
                wait.until(ExpectedConditions.presenceOfElementLocated(confirmPasswordField));
                type(confirmPasswordField, confirmPassword);
            } catch (Exception e) {
                System.out.println("Confirm password field not found: " + e.getMessage());
            }
        }
    }

    /**
     * Kayıt butonuna tıklar
     */
    public void clickRegister() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.elementToBeClickable(registerBtn));
            click(registerBtn);
        } catch (Exception e) {
            System.out.println("Register button not found: " + e.getMessage());
        }
    }

    /**
     * Tam kayıt işlemini gerçekleştirir
     * QTrip register sayfası sadece email, password ve confirmPassword kullanır
     * @param email kullanıcı email adresi
     * @param password kullanıcı şifresi
     * @param confirmPassword şifre onayı
     */
    public void registerAs(String email, String password, String confirmPassword) {
        enterEmail(email);
        enterPassword(password);
        enterConfirmPassword(confirmPassword);
        clickRegister();
    }

    /**
     * Başarılı kayıt mesajını kontrol eder
     * @return başarı mesajı varsa true
     */
    public boolean isSuccessMessageDisplayed() {
        try {
            // Başarı mesajının görünür olup olmadığını kontrol et
            // Gerçek uygulama davranışına göre güncellenmelidir
            return driver.getCurrentUrl().contains("success") || 
                   driver.getPageSource().contains("successfully registered");
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Hata mesajını kontrol eder
     * @return hata mesajı varsa true
     */
    public boolean isErrorMessageDisplayed() {
        try {
            // Hata mesajının görünür olup olmadığını kontrol et
            // Gerçek uygulama davranışına göre güncellenmelidir
            return driver.getPageSource().contains("error") || 
                   driver.getPageSource().contains("already exists") ||
                   driver.getPageSource().contains("invalid");
        } catch (Exception e) {
            return false;
        }
    }
}
