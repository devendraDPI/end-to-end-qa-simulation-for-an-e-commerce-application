package com.toolshop.framework.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.toolshop.framework.base.BaseTest;
import com.toolshop.framework.pages.CheckoutPage;
import com.toolshop.framework.pages.HomePage;
import com.toolshop.framework.pages.LoginPage;
import com.toolshop.framework.pages.ProductDetailsPage;
import com.toolshop.framework.pages.RegisterPage;
import com.toolshop.framework.utils.RetryAnalyzerUtil;

public class ProductCheckoutTest extends BaseTest {
    @Test(description = "Verify user is able to add product to cart and checkout", groups = "productCheckoutFlowTest", retryAnalyzer = RetryAnalyzerUtil.class)
    public void verifyProductCheckout() {
        HomePage homePage = new HomePage(driver);
        RegisterPage registerPage = new RegisterPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        ProductDetailsPage productDetailsPage = new ProductDetailsPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);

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

        // Search product
        String productName = "Safety Goggles";
        homePage.searchForProduct(productName);

        // Open product details page
        productDetailsPage.openProductDetails(productName);

        // Add product to cart
        productDetailsPage.addProductToCart(productName);

        // Go to cart
        productDetailsPage.goToCart();

        // Cart: proceed to checkout
        checkoutPage.proceedToCheckout1();

        // Sign in: proceed to checkout
        checkoutPage.proceedToCheckout2();

        // Billing Address: proceed to checkout
        checkoutPage.proceedToCheckout3();

        // Select payment method
        checkoutPage.selectPayment("Cash On Delivery");

        Assert.assertTrue(checkoutPage.isOrderPlaced());
    }
}
