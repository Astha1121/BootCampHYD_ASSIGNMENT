package com.Base;

import java.io.IOException;
import java.time.Duration;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseClass {

    public static WebDriver driver;

    @BeforeMethod
    public void setup() throws IOException {
        // Launch Browser
        
        driver = new ChromeDriver();
        driver.get("https://www.nykaafashion.com/");

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        
    }

    @AfterMethod
    public void tearDown() {

        //driver.quit();
        
    }
}