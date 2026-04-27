package com.saucedemo.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager {

    private static ExtentReports extent;

    // Singleton — only one instance created no matter how many times called
    public static ExtentReports getReportInstance() {
        if (extent == null) {
            String reportPath = System.getProperty("user.dir") + "/reports/TestReport.html";

            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            spark.config().setTheme(Theme.STANDARD);
            spark.config().setDocumentTitle("SauceDemo Test Report");
            spark.config().setReportName("SauceDemo Automation Results");
            spark.config().setTimeStampFormat("dd MMM yyyy HH:mm:ss");

            extent = new ExtentReports();
            extent.attachReporter(spark);

            extent.setSystemInfo("Project",     "SauceDemo Automation");
            extent.setSystemInfo("Tester",      "Gurleen Kaur Chhabra");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Browser",     "Chrome");
            extent.setSystemInfo("Framework",   "Selenium + Java + TestNG + POM");
        }
        return extent;
    }
}