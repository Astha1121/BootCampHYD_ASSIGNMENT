package com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class SearchPage {

    WebDriver driver;

    public SearchPage(WebDriver driver) {
        this.driver = driver;
    }

    By searchBox = By.xpath("//input[@placeholder='Search on Nykaa']");
    By firstSuggestion = By.xpath("//*[@id=\"product-list-wrap\"]/div[3]/div/div[2]/div/button[2]/span");

    public void enterProduct(String product) {
        driver.findElement(searchBox).sendKeys(product);
    }

    public void clickFirstSuggestion() {
        driver.findElement(firstSuggestion).click();
    }

    public void pressEnter() {
        driver.findElement(searchBox).sendKeys(Keys.ENTER);
    }
}