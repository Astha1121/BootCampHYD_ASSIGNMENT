package com.Utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadConfig {

    Properties prop;

    public ReadConfig() {

        prop = new Properties();

        try {

            FileInputStream fis = new FileInputStream("src/test/resources/config/config.properties");

            prop.load(fis);

        } catch (IOException e) {

            e.printStackTrace();
        }

    }

    public String getBrowser() {
        return prop.getProperty("browser");
    }

    public String getURL() {
        return prop.getProperty("url");
    }

    public String getMobile() {
        return prop.getProperty("mobile");
    }

    public String getTimeout() {
        return prop.getProperty("timeout");
    }

}