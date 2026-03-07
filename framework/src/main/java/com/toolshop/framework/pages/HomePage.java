package com.toolshop.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.toolshop.framework.base.BasePage;

public class HomePage extends BasePage {
    // Constructor
    public HomePage(WebDriver driver) {
        super(driver);
    }

    // WebElements, Locators strategies
    @FindBy(id = "search-query")
    private WebElement searchTextBox;

    @FindBy(xpath = "//button[contains(@data-test, 'search-submit')]")
    private WebElement searchButton;

    @FindBy(xpath = "//a[contains(@href, 'login')]")
    private WebElement signInLink;

    @FindBy(xpath = "//a[contains(@data-test, 'sign-out')]")
    private WebElement signOutLink;

    // Methods
    public void navigateToHomePage() {
        try {
            log.info("Navigate to Home Page: {}", baseUrl);
            driver.get(baseUrl);
        } catch (Exception e) {
            log.error("Failed to navigate to Home Page", e);
        }
    }

    public void navigateToLoginPage() {
        try {
            log.info("Navigate to Login Page: {}", signInLink);
            clickOnElement(signInLink);
        } catch (Exception e) {
            log.error("Failed to navigate to Login Page", e);
        }
    }

    public void logout() {
        try {
            log.info("Log out user");
            clickOnElement(userProfileMenu);
            clickOnElement(signOutLink);
        } catch (Exception e) {
            log.error("Failed to logout", e);
        }
    }

    public boolean isUserLoggedIn() {
        try {
            boolean isUserProfileMenuVisible = userProfileMenu.isDisplayed();
            log.info("User profile menu visible: {}", isUserProfileMenuVisible);
            return isUserProfileMenuVisible;
        } catch (Exception e) {
            log.error("Failed to check login status", e);
            return false;
        }
    }

    public boolean isSignInVisible() {
        try {
            boolean isUserProfileMenuVisible = signInLink.isDisplayed();
            log.info("User profile menu visible: {}", isUserProfileMenuVisible);
            return isUserProfileMenuVisible;
        } catch (Exception e) {
            log.error("Failed to check login status", e);
            return false;
        }
    }

    public void searchForProduct(String productName) {
        try {
            log.info("Search for product: {}", productName);
            enterText(searchTextBox, productName);
            clickOnElement(searchButton);
        } catch (Exception e) {
            log.error("Failed to search for product: {}", productName, e);
        }
    }
}
