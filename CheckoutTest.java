package com.tests;

import org.testng.annotations.Test;

import com.Base.BaseClass;
import com.Pages.CheckoutPage;


public class CheckoutTest extends BaseClass {

    @Test
    public void checkoutTest() throws InterruptedException {

        CheckoutPage cp = new CheckoutPage(driver);

        cp.clickProceed();

        Thread.sleep(3000);

        cp.clickContinue();

        Thread.sleep(3000);


    }
}