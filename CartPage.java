package com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    By shoppingBag = By.xpath("//span[text()='Bag']");
    By productName = By.xpath("//div[@class='css-1n2i8jv']");
    By productPrice = By.xpath("//span[@class='css-111z9ua']");
    By proceedButton = By.xpath("//span[text()='Proceed']");

    public void openShoppingBag() {
        driver.findElement(shoppingBag).click();
    }

    public String getProductName() {
        return driver.findElement(productName).getText();
    }

    public String getProductPrice() {
        return driver.findElement(productPrice).getText();
    }

    public void clickProceed() {
        driver.findElement(proceedButton).click();
    }
}