package com.toolshop.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.toolshop.framework.base.BasePage;
import com.toolshop.framework.utils.WaitUtil;

public class LoginPage extends BasePage {
    // Constructor
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // WebElements, Locators strategies
    @FindBy(id = "email")
    private WebElement emailTextBox;

    @FindBy(id = "password")
    private WebElement passwordTextBox;

    @FindBy(xpath = "//input[contains(@data-test, 'login-submit')]")
    private WebElement loginButton;

    // Methods
    public void login(String email, String password) {
        try {
            log.info("Log in user with email: {}", email);
            enterText(emailTextBox, email);
            enterText(passwordTextBox, password);
            clickOnElement(loginButton);
            WaitUtil.fluentWait(driver, userProfileMenu, timeOut, 100);
        } catch (Exception e) {
            log.error("Failed to login with email: {}", email, e);
        }
    }
}
