package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    // Helper method — logs in, adds a product, goes to cart, clicks checkout
    private CheckoutPage reachCheckoutStepOne() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(VALID_USER, VALID_PASS);

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addProductToCart("sauce-labs-backpack");
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCheckout();

        return new CheckoutPage(driver);
    }

    // ── Test 1: Complete full checkout flow end to end ──
    @Test(priority = 1, description = "Full checkout flow completes successfully")
    public void testCompleteCheckoutFlow() {
        test.info("Starting full end-to-end checkout flow");

        CheckoutPage checkoutPage = reachCheckoutStepOne();

        // Step one — fill details
        checkoutPage.fillCheckoutDetails("Gurleen", "Chhabra", "411001");
        test.info("Checkout details filled — First: Gurleen, Last: Chhabra, ZIP: 411001");

        // Step two — verify summary page loaded
        Assert.assertTrue(
            checkoutPage.getCurrentUrl().contains("checkout-step-two"),
            "Should be on order summary page after filling details"
        );
        test.info("Order summary page loaded. Total: " + checkoutPage.getTotalPrice());

        // Finish the order
        checkoutPage.clickFinish();

        // Verify confirmation page
        String confirmationHeader = checkoutPage.getConfirmationHeader();
        test.info("Confirmation header: " + confirmationHeader);

        Assert.assertEquals(
            confirmationHeader, "Thank you for your order!",
            "Order confirmation header mismatch"
        );
        test.pass("Full checkout flow completed. Order confirmed successfully.");
    }

    // ── Test 2: Checkout with empty first name shows error ──
    @Test(priority = 2, description = "Empty first name shows validation error")
    public void testCheckoutWithEmptyFirstName() {
        test.info("Testing checkout with empty first name");

        CheckoutPage checkoutPage = reachCheckoutStepOne();
        checkoutPage.fillCheckoutDetails("", "Chhabra", "411001");

        Assert.assertTrue(
            checkoutPage.isErrorDisplayed(),
            "Error not displayed for empty first name"
        );

        String error = checkoutPage.getErrorMessage();
        test.info("Error message: " + error);

        Assert.assertTrue(
            error.contains("First Name is required"),
            "Wrong error message. Got: " + error
        );
        test.pass("Validation correctly blocked checkout with empty first name.");
    }

    // ── Test 3: Checkout with empty last name shows error ──
    @Test(priority = 3, description = "Empty last name shows validation error")
    public void testCheckoutWithEmptyLastName() {
        test.info("Testing checkout with empty last name");

        CheckoutPage checkoutPage = reachCheckoutStepOne();
        checkoutPage.fillCheckoutDetails("Gurleen", "", "411001");

        Assert.assertTrue(
            checkoutPage.isErrorDisplayed(),
            "Error not displayed for empty last name"
        );

        String error = checkoutPage.getErrorMessage();
        test.info("Error message: " + error);

        Assert.assertTrue(
            error.contains("Last Name is required"),
            "Wrong error message. Got: " + error
        );
        test.pass("Validation correctly blocked checkout with empty last name.");
    }

    // ── Test 4: Checkout with empty postal code shows error ──
    @Test(priority = 4, description = "Empty postal code shows validation error")
    public void testCheckoutWithEmptyPostalCode() {
        test.info("Testing checkout with empty postal code");

        CheckoutPage checkoutPage = reachCheckoutStepOne();
        checkoutPage.fillCheckoutDetails("Gurleen", "Chhabra", "");

        Assert.assertTrue(
            checkoutPage.isErrorDisplayed(),
            "Error not displayed for empty postal code"
        );

        String error = checkoutPage.getErrorMessage();
        test.info("Error message: " + error);

        Assert.assertTrue(
            error.contains("Postal Code is required"),
            "Wrong error message. Got: " + error
        );
        test.pass("Validation correctly blocked checkout with empty postal code.");
    }

    // ── Test 5: Cancel from checkout returns to cart ──
    @Test(priority = 5, description = "Cancel button on checkout returns to cart page")
    public void testCancelCheckout() {
        test.info("Testing cancel button on checkout page");

        CheckoutPage checkoutPage = reachCheckoutStepOne();
        checkoutPage.clickCancel();

        Assert.assertTrue(
            checkoutPage.getCurrentUrl().contains("cart"),
            "Cancel should return to cart page"
        );
        test.pass("Cancel correctly returned to cart page.");
    }

    // ── Test 6: Back to products after order completion ──
    @Test(priority = 6, description = "Back to products button works after order placed")
    public void testBackToProductsAfterOrder() {
        test.info("Completing order and testing Back to Products button");

        CheckoutPage checkoutPage = reachCheckoutStepOne();
        checkoutPage.fillCheckoutDetails("Gurleen", "Chhabra", "411001");
        checkoutPage.clickFinish();

        // Verify confirmation shown first
        Assert.assertEquals(
            checkoutPage.getConfirmationHeader(),
            "Thank you for your order!"
        );

        // Click back to products
        checkoutPage.clickBackToProducts();

        Assert.assertTrue(
            checkoutPage.getCurrentUrl().contains("inventory"),
            "Back to Products should navigate to inventory"
        );
        test.pass("Back to Products correctly navigated to inventory page.");
    }
}