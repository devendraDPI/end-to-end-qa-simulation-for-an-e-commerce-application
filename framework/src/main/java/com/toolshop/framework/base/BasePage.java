package com.toolshop.framework.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.slf4j.Logger;

import com.toolshop.framework.utils.ConfigUtil;
import com.toolshop.framework.utils.LogUtil;
import com.toolshop.framework.utils.WaitUtil;

import tools.jackson.databind.JsonNode;

public class BasePage {
    // Fields
    protected WebDriver driver;
    protected Logger log;
    JsonNode jn = ConfigUtil.getConfig();
    protected String baseUrl = jn.get("baseUrl").asString();
    protected String registerUrl = jn.get("registerUrl").asString();
    protected int timeOut = jn.get("timeout").asInt(10);

    // Constructor
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.log = LogUtil.getLogger(this.getClass());
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, timeOut), this);
    }

    // WebElements, Locators strategies
    @FindBy(id = "menu")
    protected WebElement userProfileMenu;

    @FindBy(xpath = "//a[contains(@href, '/checkout')]")
    protected WebElement cart;

    // Methods
    protected void clickOnElement(WebElement element) {
        try {
            log.info("Click on element: {}", element);
            element.click();
        } catch (Exception e) {
            log.error("Failed to click on element: {}", element, e);
        }
    }

    protected void enterText(WebElement element, String text) {
        try {
            log.info("Typing '{}' into element: '{}'", text, element);
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
            log.error("Failed to type '{}' into element: {}", text, element, e);
        }
    }
}
