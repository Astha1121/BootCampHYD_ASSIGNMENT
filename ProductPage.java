package com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ProductPage {

    WebDriver driver;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    By product = By.xpath("//*[@id=\"product-list-wrap\"]/div[1]/div/div[1]/a/div[1]/img");

    By preview = By.xpath("//*[@id=\"product-list-wrap\"]/div[1]/div/div[2]/div/button[2]");

    By size = By.xpath("(//span[@class='fill']");

    By addToBag = By.xpath("//*[@id=\"product-list-wrap\"]/div[1]/div/div[2]/div/button/span");

    By bag = By.xpath("//*[@id=\"header-bag-icon\"]/svg");

    public void hoverProduct() {
        WebElement element = driver.findElement(product);
        Actions act = new Actions(driver);
        act.moveToElement(element).perform();
    }

    public void previewSize() {
        driver.findElement(preview).click();
    }

    public void selectSize() {
        driver.findElement(size).click();
    }

    public void clickAddToBag() {
        driver.findElement(addToBag).click();
    }

    public void openBag() {
        driver.findElement(bag).click();
    }
}