package com.toolshop.framework.tests;

import java.util.Random;

import org.slf4j.Logger;
import org.testng.annotations.Test;

import com.toolshop.framework.dataProvider.TestDataProvider;
import com.toolshop.framework.utils.LogUtil;

public class UserLoginTests {
    protected Logger log = LogUtil.getLogger(UserLoginTests.class);

    @Test(dataProvider = "loginData", dataProviderClass = TestDataProvider.class)
    public void multipleLoginTest(String loginName, String password) {
        try {
            Thread.sleep(new Random().nextInt(4000 - 1000 + 1) + 1000); // Simulate login
            log.info("Logging application with Login Name: ['{}'], Password: ['{}']", loginName, password);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
