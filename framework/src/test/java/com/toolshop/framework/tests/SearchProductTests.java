package com.toolshop.framework.tests;

import java.util.Random;

import org.slf4j.Logger;
import org.testng.annotations.Test;

import com.toolshop.framework.dataProvider.TestDataProvider;
import com.toolshop.framework.utils.LogUtil;

public class SearchProductTests {
    protected Logger log = LogUtil.getLogger(SearchProductTests.class);

    @Test(dataProvider = "searchProductData", dataProviderClass = TestDataProvider.class)
    public void multipleProductSearch(String productName) {
        try {
            Thread.sleep(new Random().nextInt(3000 - 1000 + 1) + 1000); // Simulate product searches
            log.info("Search for product Name: ['{}']", productName);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
