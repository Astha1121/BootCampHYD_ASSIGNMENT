package com.tests;

import org.testng.annotations.Test;

import com.Base.BaseClass;
import com.Pages.ProductPage;

public class AddToCartTest extends BaseClass {

    @Test
    public void addToCartTest() throws InterruptedException {

        ProductPage pp = new ProductPage(driver);

        Thread.sleep(3000);

        pp.hoverProduct();

        Thread.sleep(2000);

        pp.previewSize();

        Thread.sleep(2000);

        pp.selectSize();

        Thread.sleep(2000);

        pp.clickAddToBag();

        Thread.sleep(3000);

        pp.openBag();
    }
}