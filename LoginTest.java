package com.tests;

import org.testng.annotations.Test;

import com.Base.BaseClass;
import com.Pages.LoginPage;

public class LoginTest extends BaseClass {

    @Test
    public void loginTest() throws InterruptedException {

        LoginPage lp = new LoginPage(driver);

        lp.clickSignIn();
        Thread.sleep(2000);

        lp.enterFirstMobile("7643863115");
        Thread.sleep(2000);

        lp.clickSendOTP();
        Thread.sleep(5000);

        lp.enterSecondMobile("7643863115");
        Thread.sleep(2000);

        lp.clickGetOTP();

        Thread.sleep(10000);
    }
}