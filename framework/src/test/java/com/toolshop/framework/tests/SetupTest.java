package com.toolshop.framework.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.toolshop.framework.base.BaseTest;
import com.toolshop.framework.pages.HomePage;

public class SetupTest extends BaseTest {
    @Test(description = "Validate application setup by launching ToolShop.", groups = { "smoke" })
    public void verifyHomePageUrl() {
        HomePage homePage = new HomePage(driver);

        homePage.navigateToHomePage();

        String actualUrl = driver.getCurrentUrl();
        String expectedUrl = url;

        Assert.assertEquals(actualUrl, expectedUrl, "Application did not launch correctly. URL mismatch.");
    }
}
