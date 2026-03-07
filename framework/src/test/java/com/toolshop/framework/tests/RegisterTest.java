package com.toolshop.framework.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.toolshop.framework.base.BaseTest;
import com.toolshop.framework.pages.RegisterPage;

public class RegisterTest extends BaseTest {
    @Test(description = "Verify user is able to register", groups = "registrationFlow")
    public void verifyUserRegistration() {
        RegisterPage registerPage = new RegisterPage(driver);

        registerPage.navigateToRegisterPage();
        registerPage.enterPersonalDetails("Aarav", "Sharma", "1995-08-15", "9876543210", "aarav.sharma95@gmail.com", "Aarav@964");
        registerPage.enterAddress("24 MG Road, Andheri East", "400069", "Mumbai", "Maharashtra", "India");
        registerPage.clickOnRegisterButton();

        Assert.assertTrue(registerPage.isUserRegister());
    }
}
