package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * QTrip giriş sayfası için Page Object sınıfı
 * Giriş sayfasındaki elementler ve işlemler
 */
public class LoginPage extends BasePage {

    // Giriş sayfası element lokatörleri
    private By emailField = By.id("floatingInput");
    private By passwordField = By.id("floatingPassword");
    private By loginBtn = By.className("btn-login");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Login sayfasını açar
     * @param url açılacak URL
     */
    public void open(String url) {
        driver.get(url);
    }

    /**
     * Email alanına metin yazar
     * @param email yazılacak email adresi
     */
    public void enterEmail(String email) {
        type(emailField, email);
    }

    /**
     * Şifre alanına metin yazar
     * @param password yazılacak şifre
     */
    public void enterPassword(String password) {
        type(passwordField, password);
    }

    /**
     * Giriş butonuna tıklar
     */
    public void clickLogin() {
        click(loginBtn);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Tam giriş işlemini gerçekleştirir
     * @param email kullanıcı email adresi
     * @param password kullanıcı şifresi
     */
    public void loginAs(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLogin();
    }
}