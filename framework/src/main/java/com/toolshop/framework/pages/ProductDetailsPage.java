package com.toolshop.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.toolshop.framework.base.BasePage;
import com.toolshop.framework.utils.WaitUtil;

public class ProductDetailsPage extends BasePage {
    // Constructor
    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    // WebElements, Locators strategies
    @FindBy(xpath = "//a[contains(@href, '/product')]")
    private WebElement productCard;

    @FindBy(id = "btn-add-to-cart")
    private WebElement addToCartButton;

    @FindBy(xpath = "//div[contains(@class, 'toast-message')]")
    private WebElement tostMessage;

    @FindBy(xpath = "//button[contains(@data-test, 'proceed-1')]")
    private WebElement proceedToCheckoutButton;

    // Methods
    public void openProductDetails(String productName) {
        try {
            log.info("Open product details: {}", productName);
            clickOnElement(productCard);
            WaitUtil.fluentWait(driver, addToCartButton, timeOut, 100);
        } catch (Exception e) {
            log.error("Failed to open product details", e);
        }
    }

    public void addProductToCart(String productName) {
        try {
            log.info("Add product to cart: {}", productName);
            clickOnElement(addToCartButton);
            WaitUtil.fluentWait(driver, tostMessage, timeOut, 100);
        } catch (Exception e) {
            log.error("Failed to add product to cart", e);
        }
    }

    public void goToCart() {
        try {
            log.info("Go to cart");
            clickOnElement(cart);
            WaitUtil.fluentWait(driver, proceedToCheckoutButton, timeOut, 100);
        } catch (Exception e) {
            log.error("Failed to navigate to cart", e);
        }
    }
}
