package com.Factory;

import org.openqa.selenium.WebDriver;

public class Factory {

    public static WebDriver driver;

    // Set Driver
    public static void setDriver(WebDriver driverInstance) {
        driver = driverInstance;
    }

    // Get Driver
    public static WebDriver getDriver() {
        return driver;
    }

}