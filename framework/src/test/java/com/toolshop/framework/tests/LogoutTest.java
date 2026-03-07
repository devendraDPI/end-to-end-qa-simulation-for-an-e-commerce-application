package com.toolshop.framework.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.toolshop.framework.base.BaseTest;
import com.toolshop.framework.pages.HomePage;
import com.toolshop.framework.pages.LoginPage;
import com.toolshop.framework.pages.RegisterPage;

public class LogoutTest extends BaseTest {
    @Test(description = "Verify user is able to logout", groups = "logoutFlow")
    public void verifyUserLogout() {
        HomePage homePage = new HomePage(driver);
        RegisterPage registerPage = new RegisterPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        // Register
        registerPage.navigateToRegisterPage();
        registerPage.enterPersonalDetails("Aarav", "Sharma", "1995-08-15", "9876543210", "aarav.sharma95@gmail.com", "Aarav@964");
        registerPage.enterAddress("24 MG Road, Andheri East", "400069", "Mumbai", "Maharashtra", "India");
        registerPage.clickOnRegisterButton();

        Assert.assertTrue(registerPage.isUserRegister());

        // Login
        homePage.navigateToHomePage();
        homePage.navigateToLoginPage();
        loginPage.login(RegisterPage.getGeneratedEmail(), "Aarav@964");

        Assert.assertTrue(homePage.isUserLoggedIn());

        // Navigate to home page
        homePage.navigateToHomePage();

        // Logout user
        homePage.logout();

        Assert.assertTrue(homePage.isSignInVisible());
    }
}
