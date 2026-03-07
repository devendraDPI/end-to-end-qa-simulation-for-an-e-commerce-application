package com.toolshop.framework.utils;

import java.io.IOException;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
    private ExtentManager() {
        /* This utility class should not be instantiated */
    }

    private static ExtentReports extent;

    public static ExtentReports getExtent() {
        if (extent == null) {
            ExtentSparkReporter reporter = new ExtentSparkReporter("reports/ExtentReport.html");
            try {
                reporter.loadXMLConfig("src\\main\\resources\\extentConfig.xml");
            } catch (IOException e) {
                e.printStackTrace();
            }
            extent = new ExtentReports();
            extent.attachReporter(reporter);
        }
        return extent;
    }
}
