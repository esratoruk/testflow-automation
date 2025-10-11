package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Tüm sayfa sınıfları için temel sınıf
 * Yaygın WebDriver işlemlerini sağlar
 */
public class BasePage {

    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Element bulma işlemi
     * @param locator element lokatörü
     * @return bulunan WebElement
     */
    protected WebElement find(By locator) {
        return driver.findElement(locator);
    }

    /**
     * Element tıklama işlemi
     * @param locator tıklanacak element lokatörü
     */
    protected void click(By locator) {
        find(locator).click();
    }

    /**
     * Element metin yazma işlemi
     * @param locator metin yazılacak element lokatörü
     * @param text yazılacak metin
     */
    protected void type(By locator, String text) {
        find(locator).sendKeys(text);
    }

    /**
     * Element metnini alma işlemi
     * @param locator metni alınacak element lokatörü
     * @return element metni
     */
    protected String getText(By locator) {
        return find(locator).getText();
    }
}
