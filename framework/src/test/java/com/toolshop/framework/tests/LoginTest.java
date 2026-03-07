package com.toolshop.framework.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.toolshop.framework.base.BaseTest;
import com.toolshop.framework.pages.HomePage;
import com.toolshop.framework.pages.LoginPage;

public class LoginTest extends BaseTest {
    @Test(description = "Verify user is able to login", groups = "loginFlow")
    public void verifyUserLogin() {
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        homePage.navigateToHomePage();
        homePage.navigateToLoginPage();
        loginPage.login("customer@practicesoftwaretesting.com", "welcome01");

        Assert.assertTrue(homePage.isUserLoggedIn());
    }
}
