package com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    By proceed = By.xpath("//*[@id=\"portal-root\"]/div/div[1]/div/div[4]/div[2]/div[2]/button");
    
    By clickContinue = By.xpath("//*[@id=\"app\"]/div/div/div/div/div[1]/div[2]/div[2]/div[1]/div/div[2]/div[2]/div[2]/div[3]/div/div/div[3]/div[2]/div/div[1]/div/div[1]/p");

    public void clickProceed() {
        driver.findElement(proceed).click();
    }
    
    public void clickContinue() {
        driver.findElement(clickContinue).click();
    }

    public void clickPlaceOrder() {
        driver.findElement(proceed).click();
    }

}