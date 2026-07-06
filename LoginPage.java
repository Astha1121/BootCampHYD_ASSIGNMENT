package com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    By signIn = By.xpath("//*[@id=\"header_id\"]/div[2]/div/div[2]/div[1]/div[1]/button");

    By firstMobile = By.xpath("//*[@id=\"header_id\"]/div[2]/div/div[2]/div[1]/div[2]/div[2]/span/div[2]/div/div/input");
    By sendOtp = By.xpath("//*[@id=\"header_id\"]/div[2]/div/div[2]/div[1]/div[2]/div[2]/div/button");

    By secondMobile = By.xpath("//*[@id=\"app\"]/div[1]/div/div[2]/div[2]/form/div/span/div[2]/div/div/input");
    By getOtp = By.xpath("//*[@id=\"app\"]/div[1]/div/div[2]/div[2]/form/div/div/button");

    public void clickSignIn() {
        driver.findElement(signIn).click();
    }

    public void enterFirstMobile(String mobile) {
        driver.findElement(firstMobile).clear();
        driver.findElement(firstMobile).sendKeys(mobile);
    }

    public void clickSendOTP() {
        driver.findElement(sendOtp).click();
    }

    public void enterSecondMobile(String mobile) {
        driver.findElement(secondMobile).clear();
        driver.findElement(secondMobile).sendKeys(mobile);
    }

    public void clickGetOTP() {
        driver.findElement(getOtp).click();
    }
}