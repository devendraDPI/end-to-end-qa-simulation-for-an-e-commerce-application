package com.toolshop.framework.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.toolshop.framework.utils.ConfigUtil;

import tools.jackson.databind.JsonNode;

public class BaseTest {
    // Fields
    protected WebDriver driver;
    JsonNode jn = ConfigUtil.getConfig();
    protected String url = jn.get("baseUrl").asString();
    protected String defaultBrowser = jn.get("defaultBrowser").asString();

    // Methods
    @BeforeClass
    public void setUp() {
        String browser = System.getProperty("browser", defaultBrowser);

        switch (browser.toLowerCase()) {
            case "firefox" -> driver = new FirefoxDriver();
            case "edge" -> driver = new EdgeDriver();
            default -> driver = new ChromeDriver();
        }

        driver.manage().window().maximize();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
