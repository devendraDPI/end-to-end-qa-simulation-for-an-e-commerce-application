package com.toolshop.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.toolshop.framework.base.BasePage;
import com.toolshop.framework.utils.DropdownUtil;
import com.toolshop.framework.utils.WaitUtil;

public class RegisterPage extends BasePage {
    // Fields
    private static String generatedEmail;

    // Constructor
    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    // WebElements, Locators strategies
    @FindBy(id = "first_name")
    private WebElement firstNameTextBox;

    @FindBy(id = "last_name")
    private WebElement lastNameTextBox;

    @FindBy(id = "dob")
    private WebElement dobTextBox;

    @FindBy(id = "street")
    private WebElement streetTextBox;

    @FindBy(id = "postal_code")
    private WebElement postalCodeTextBox;

    @FindBy(id = "city")
    private WebElement cityTextBox;

    @FindBy(id = "state")
    private WebElement stateTextBox;

    @FindBy(id = "country")
    private WebElement countryDropdown;

    @FindBy(id = "phone")
    private WebElement phoneTextBox;

    @FindBy(id = "email")
    private WebElement emailTextBox;

    @FindBy(id = "password")
    private WebElement passwordTextBox;

    @FindBy(xpath = "//button[contains(@data-test, 'register-submit')]")
    private WebElement registerButton;

    @FindBy(xpath = "//input[contains(@data-test, 'login-submit')]")
    private WebElement loginButton;

    // Methods
    public void navigateToRegisterPage() {
        try {
            log.info("Navigate to Register Page: {}", registerUrl);
            driver.get(registerUrl);
        } catch (Exception e) {
            log.error("Failed to navigate to Register Page", e);
        }
    }

    public void enterPersonalDetails(String firstName, String lastName, String dob, String phone, String email, String password) {
        try {
            log.info("Enter personal details: First Name [{}], Last Name [{}], Date Of Birth [{}], Phone [{}], E-Mail [{}]", firstName, lastName, dob, phone, email);
            generatedEmail = System.currentTimeMillis() + email;
            enterText(firstNameTextBox, firstName);
            enterText(lastNameTextBox, lastName);
            enterText(dobTextBox, dob);
            enterText(phoneTextBox, phone);
            enterText(emailTextBox, generatedEmail);
            enterText(passwordTextBox, password);
        } catch (Exception e) {
            log.error("Failed to enter personal details", e);
        }
    }

    public void enterAddress(String street, String postalCode, String city, String state, String country) {
        try {
            log.info("Enter address details: Street [{}], Postal Code [{}], City [{}], State [{}], Country [{}]", street, postalCode, city, state, country);
            enterText(streetTextBox, street);
            enterText(postalCodeTextBox, postalCode);
            enterText(cityTextBox, city);
            enterText(stateTextBox, state);
            DropdownUtil.selectByVisibleText(countryDropdown, country);
        } catch (Exception e) {
            log.error("Failed to enter address details", e);
        }
    }

    public void clickOnRegisterButton() {
        try {
            log.info("Click on Register button");
            clickOnElement(registerButton);
            WaitUtil.fluentWait(driver, loginButton, timeOut, 100);
        } catch (Exception e) {
            log.error("Failed to click on Register button", e);
        }
    }

    public boolean isUserRegister() {
        try {
            boolean isRedirected = driver.getCurrentUrl().contains("/auth/login");
            log.info("User redirected to login page after registration: {}", isRedirected);
            return isRedirected;
        } catch (Exception e) {
            log.error("Failed to check register redirect", e);
            return false;
        }
    }

    public static String getGeneratedEmail() {
        return generatedEmail;
    }
}
