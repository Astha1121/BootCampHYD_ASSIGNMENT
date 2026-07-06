
package com.tests;

import org.testng.annotations.Test;

import com.Base.BaseClass;
import com.Pages.SearchPage;

public class SearchProductTest extends BaseClass {

    @Test
    public void searchProductTest() throws InterruptedException {

        SearchPage sp = new SearchPage(driver);

        sp.enterProduct("Denim Shorts");

        Thread.sleep(3000);

        sp.pressEnter();

        Thread.sleep(5000);

    }
}