package com.toolshop.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.toolshop.framework.base.BasePage;
import com.toolshop.framework.utils.DropdownUtil;
import com.toolshop.framework.utils.WaitUtil;

public class CheckoutPage extends BasePage {
    // Constructor
    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    // WebElements, Locators strategies
    @FindBy(xpath = "//button[contains(@data-test, 'proceed-1')]")
    private WebElement proceedToCheckoutButton1;

    @FindBy(xpath = "//button[contains(@data-test, 'proceed-2')]")
    private WebElement proceedToCheckoutButton2;

    @FindBy(xpath = "//button[contains(@data-test, 'proceed-3')]")
    private WebElement proceedToCheckoutButton3;

    @FindBy(xpath = "//button[contains(@data-test, 'finish')]")
    private WebElement confirmButton;

    @FindBy(id = "payment-method")
    private WebElement paymentTypeDropdown;

    @FindBy(xpath = "//div[contains(@data-test, 'payment-success-message')]")
    private WebElement paymentSuccessMessage;

    @FindBy(id = "order-confirmation")
    private WebElement orderConfirmationMessage;

    // Methods
    public void proceedToCheckout1() {
        try {
            log.info("Proceed to checkout 1");
            clickOnElement(proceedToCheckoutButton1);
            WaitUtil.fluentWait(driver, proceedToCheckoutButton2, timeOut, 100);
        } catch (Exception e) {
            log.error("Failed to proceed checkout 1", e);
        }
    }

    public void proceedToCheckout2() {
        try {
            log.info("Proceed to checkout 2");
            clickOnElement(proceedToCheckoutButton2);
            WaitUtil.fluentWait(driver, proceedToCheckoutButton3, timeOut, 100);
        } catch (Exception e) {
            log.error("Failed to proceed checkout 2", e);
        }
    }

    public void proceedToCheckout3() {
        try {
            log.info("Proceed to checkout 3");
            clickOnElement(proceedToCheckoutButton3);
            WaitUtil.fluentWait(driver, confirmButton, timeOut, 100);
        } catch (Exception e) {
            log.error("Failed to proceed checkout 3", e);
        }
    }

    public void selectPayment(String paymentType) {
        try {
            log.info("Selecting payment type: {}", paymentType);
            if (paymentType.equalsIgnoreCase("Cash on Delivery")) {
                clickOnElement(paymentTypeDropdown);
                DropdownUtil.selectByVisibleText(paymentTypeDropdown, paymentType);
                clickOnElement(confirmButton);
            } else {
                log.warn("Payment not implemented");
            }
            WaitUtil.fluentWait(driver, paymentSuccessMessage, timeOut, 100);
            clickOnElement(confirmButton);
            WaitUtil.fluentWait(driver, orderConfirmationMessage, timeOut, 100);
        } catch (Exception e) {
            log.error("Failed to select payment type", e);
        }
    }

    public boolean isOrderPlaced() {
        try {
            boolean isMessageDisplayed = orderConfirmationMessage.isDisplayed();
            log.info("Order placed success message displayed: {}", isMessageDisplayed);
            return isMessageDisplayed;
        } catch (Exception e) {
            log.error("Failed to place order", e);
            return false;
        }
    }
}
