package com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    By signIn = By.xpath("//button[text()='Sign in']");

    By searchBox = By.xpath("//input[@placeholder='Search on Nykaa Fashion']");

    By searchButton = By.xpath("//button[@type='submit']");

    public void clickSignIn() {
        driver.findElement(signIn).click();
    }

    public void enterProduct(String product) {
        driver.findElement(searchBox).sendKeys(product);
    }

    public void clickSearch() {
        driver.findElement(searchButton).click();
    }

}