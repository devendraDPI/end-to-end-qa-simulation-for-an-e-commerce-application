package com.toolshop.framework.dataProvider;

import org.testng.annotations.DataProvider;

public class TestDataProvider {
    @DataProvider(name = "loginData")
    public static Object[][] loginTestData() {
        return new Object[][] {
                // Valid users
                { "test.user.01", "tesT@User01.26" },
                { "test.user.02", "tesT@User02.26" },

                // Invalid username
                { "wrong.user", "tesT@User01.26" },
                { "invalid_user", "tesT@User01.26" },

                // Invalid password
                { "test.user.01", "wrongPassword" },
                { "test.user.01", "123456" },

                // Empty values
                { "", "tesT@User01.26" },
                { "test.user.01", "" },
                { "", "" },

                // Null values
                { null, "tesT@User01.26" },
                { "test.user.01", null },
                { null, null },
                { "", null },
                { null, "" },

                // Whitespaces
                { " ", "tesT@User01.26" },
                { "test.user.01", " " },
                { " ", " " },

                // Leading spaces
                { " test.user.01", "tesT@User01.26" },
                { "  test.user.01", "tesT@User01.26" },

                // Trailing spaces
                { "test.user.01 ", "tesT@User01.26" },
                { "test.user.01  ", "tesT@User01.26" },

                // Password spaces
                { "test.user.01", " tesT@User01.26" },
                { "test.user.01", "tesT@User01.26 " },

                // Case sensitivity
                { "TEST.USER.01", "tesT@User01.26" },
                { "test.user.01", "TEST@USER01.26" },

                // Special characters
                { "test@user!", "tesT@User01.26" },
                { "test.user.01", "@@@@@@" },

                // Long values
                { "verylongusernametestautomationframework", "tesT@User01.26" },
                { "test.user.01", "verylongpasswordautomationframework123456" },

                // SQL injection attempts
                { "' OR '1'='1", "tesT@User01.26" },
                { "test.user.01", "' OR '1'='1" },

                // Script injection
                { "<script>", "tesT@User01.26" },
                { "test.user.01", "<script>alert(1)</script>" }
        };
    }

    @DataProvider(name = "searchProductData")
    public static Object[][] searchProductTestData() {
        return new Object[][] {
            // Valid product searches
            {"hammer"},
            {"screwdriver"},
            {"pliers"},
            {"wrench"},

            // Partial product names
            {"ham"},
            {"screw"},
            {"plier"},

            // Case variations
            {"HAMMER"},
            {"Hammer"},
            {"hAmMeR"},

            // Leading/trailing spaces
            {" hammer"},
            {"hammer "},
            {" hammer "},

            // Multiple words
            {"drill machine"},
            {"electric drill"},

            // Numbers
            {"123"},
            {"tool 123"},

            // Special characters
            {"@#$%"},
            {"hammer!"},
            {"*tool*"},

            // Empty search
            {""},

            // Null search
            {null},

            // Whitespace only
            {" "},
            {"   "},

            // Very long search string
            {"verylongproductnamefortestingsearchfunctionalityautomationframeworktest"},

            // SQL injection attempts
            {"' OR '1'='1"},
            {"DROP TABLE products"},

            // Script injection
            {"<script>alert(1)</script>"},

            // Non-English characters
            {"工具"},
            {"продукт"}
        };
    }
}