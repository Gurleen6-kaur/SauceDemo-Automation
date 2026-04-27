package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    // ── Test 1: Valid login ──
    @Test(priority = 1, description = "Valid login navigates to inventory page")
    public void testValidLogin() {
        test.info("Logging in with standard_user / secret_sauce");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(VALID_USER, VALID_PASS);

        String url = driver.getCurrentUrl();
        test.info("URL after login: " + url);

        Assert.assertTrue(url.contains("inventory"),
            "Expected inventory page URL. Got: " + url);

        test.pass("Valid login passed. On inventory page.");
    }

    // ── Test 2: Locked user gets error ──
    @Test(priority = 2, description = "Locked user sees error message")
    public void testLockedUserLogin() {
        test.info("Logging in with locked_out_user");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(LOCKED_USER, VALID_PASS);

        Assert.assertTrue(loginPage.isErrorDisplayed(),
            "Error message not shown for locked user");

        String error = loginPage.getErrorMessage();
        test.info("Error: " + error);

        Assert.assertTrue(error.contains("locked out"),
            "Wrong error for locked user. Got: " + error);

        test.pass("Locked user correctly blocked.");
    }

    // ── Test 3: Wrong password gets error ──
    @Test(priority = 3, description = "Wrong password shows error message")
    public void testInvalidPasswordLogin() {
        test.info("Logging in with wrong password");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(VALID_USER, INVALID_PASS);

        Assert.assertTrue(loginPage.isErrorDisplayed(),
            "Error message not shown for wrong password");

        String error = loginPage.getErrorMessage();
        test.info("Error: " + error);

        Assert.assertTrue(error.contains("Username and password do not match"),
            "Wrong error message. Got: " + error);

        test.pass("Wrong password correctly rejected.");
    }

    // ── Test 4: Empty username and password ──
    @Test(priority = 4, description = "Empty fields show validation error")
    public void testEmptyCredentials() {
        test.info("Logging in with empty username and password");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", "");

        Assert.assertTrue(loginPage.isErrorDisplayed(),
            "Error message not shown for empty fields");

        String error = loginPage.getErrorMessage();
        test.info("Error: " + error);

        Assert.assertTrue(error.contains("Username is required"),
            "Wrong error for empty fields. Got: " + error);

        test.pass("Empty credentials correctly rejected.");
    }

    // ── Test 5: Data-driven — multiple valid users ──
    @Test(priority = 5, dataProvider = "validUsers",
          description = "Multiple valid SauceDemo users can log in")
    public void testMultipleValidUsers(String username, String password) {
        test.info("Logging in with: " + username);

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"),
            "Login failed for user: " + username);

        test.pass("Login successful for: " + username);
    }

    @DataProvider(name = "validUsers")
    public Object[][] validUsersData() {
        return new Object[][] {
            { "standard_user",            "secret_sauce" },
            { "problem_user",             "secret_sauce" },
            { "performance_glitch_user",  "secret_sauce" }
        };
    }
}