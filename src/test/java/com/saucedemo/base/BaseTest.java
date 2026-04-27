package com.saucedemo.base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.saucedemo.utils.ExtentReportManager;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {

    // ── Shared across all test classes ──
    protected WebDriver driver;
    protected ExtentTest test;

    // Static so only one report instance exists across all test classes
    protected static ExtentReports extent;

    // ── Constants used by all test classes ──
    protected static final String BASE_URL     = "https://www.saucedemo.com";
    protected static final String VALID_USER   = "standard_user";
    protected static final String VALID_PASS   = "secret_sauce";
    protected static final String LOCKED_USER  = "locked_out_user";
    protected static final String INVALID_PASS = "wrong_password";

    // ── Runs ONCE before all tests — create the report file ──
    @BeforeSuite
    public void setUpReport() {
        extent = ExtentReportManager.getReportInstance();
        System.out.println("Extent Report initialised.");
    }

    // ── Runs before EVERY test — open fresh browser ──
    @BeforeMethod
    public void setUp(Method method) {
        // Auto-download correct ChromeDriver
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();

	    //Disable password manager completely
	    Map<String, Object> prefs = new HashMap<>();
	    prefs.put("credentials_enable_service", false);
	    prefs.put("profile.password_manager_enabled", false);
	    prefs.put("profile.password_manager_leak_detection", false); // ⭐ IMPORTANT

	    options.setExperimentalOption("prefs", prefs);

	    //Optional but helpful
	    options.addArguments("--disable-notifications");
	    options.addArguments("--disable-infobars");

	    driver = new ChromeDriver(options);

        // NOTE: No implicitlyWait here intentionally.
        // We use ONLY explicit waits (WebDriverWait) in page classes.
        // Mixing implicit + explicit waits causes unpredictable timing bugs.

        driver.get(BASE_URL);

        // Create a test node in the HTML report
        test = extent.createTest(method.getName());
        System.out.println("Browser launched: " + method.getName());
    }

    // ── Runs after EVERY test — log result and close browser ──
    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            test.fail(result.getThrowable());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test passed.");
        } else {
            test.skip("Test skipped.");
        }

        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed: " + result.getName());
        }
    }

    // ── Runs ONCE after all tests — save the HTML report ──
    @AfterSuite
    public void tearDownReport() {
        if (extent != null) {
            extent.flush();
            System.out.println("Extent Report saved to /reports/TestReport.html");
        }
    }
}