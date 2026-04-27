package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EndToEndTest extends BaseTest {

    /**
     * COMPLETE END TO END FLOW
     * Browser opens ONCE and goes through the full purchase journey:
     * Login → Add to Cart → Go to Cart → Checkout → Place Order → Confirm
     */
    @Test(description = "Complete end to end purchase flow")
    public void testCompletePurchaseFlow() {

        // ─────────────────────────────────────
        // STEP 1 — LOGIN
        // ─────────────────────────────────────
        test.info("STEP 1: Logging in with standard_user");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(VALID_USER, VALID_PASS);

        // Verify login was successful
        Assert.assertTrue(
            driver.getCurrentUrl().contains("inventory"),
            "Login failed — not on inventory page"
        );
        test.pass("Login successful — on inventory page");

        // ─────────────────────────────────────
        // STEP 2 — ADD PRODUCTS TO CART
        // ─────────────────────────────────────
        test.info("STEP 2: Adding products to cart");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addProductToCart("sauce-labs-backpack");
        inventoryPage.addProductToCart("sauce-labs-bike-light");
        inventoryPage.addProductToCart("sauce-labs-bolt-t-shirt");

        // Verify cart badge shows 3
        String cartCount = inventoryPage.getCartCount();
        test.info("Cart badge count: " + cartCount);

        Assert.assertEquals(cartCount, "3",
            "Cart count should be 3 after adding 3 products"
        );
        test.pass("3 products added to cart successfully");

        // ─────────────────────────────────────
        // STEP 3 — GO TO CART
        // ─────────────────────────────────────
        test.info("STEP 3: Navigating to cart page");

        inventoryPage.goToCart();

        Assert.assertTrue(
            driver.getCurrentUrl().contains("cart"),
            "Not on cart page"
        );
        test.pass("Cart page opened successfully");

        // ─────────────────────────────────────
        // STEP 4 — VERIFY PRODUCTS IN CART
        // ─────────────────────────────────────
        test.info("STEP 4: Verifying products are visible in cart");

        CartPage cartPage = new CartPage(driver);

        Assert.assertEquals(cartPage.getCartItemCount(), 3,
            "Cart should have 3 items"
        );
        Assert.assertTrue(
            cartPage.isProductInCart("Sauce Labs Backpack"),
            "Backpack not found in cart"
        );
        test.pass("All 3 products verified in cart");

        // ─────────────────────────────────────
        // STEP 5 — PROCEED TO CHECKOUT
        // ─────────────────────────────────────
        test.info("STEP 5: Clicking checkout button");

        cartPage.clickCheckout();

        Assert.assertTrue(
            driver.getCurrentUrl().contains("checkout-step-one"),
            "Not on checkout step one page"
        );
        test.pass("Checkout step one page loaded");

        // ─────────────────────────────────────
        // STEP 6 — FILL CHECKOUT DETAILS
        // ─────────────────────────────────────
        test.info("STEP 6: Filling checkout details");

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillCheckoutDetails("Gurleen", "Chhabra", "411001");

        Assert.assertTrue(
            driver.getCurrentUrl().contains("checkout-step-two"),
            "Not on order summary page"
        );
        test.info("Order total: " + checkoutPage.getTotalPrice());
        test.pass("Checkout details filled — on order summary page");

        // ─────────────────────────────────────
        // STEP 7 — PLACE THE ORDER
        // ─────────────────────────────────────
        test.info("STEP 7: Clicking Finish to place order");

        checkoutPage.clickFinish();

        // ─────────────────────────────────────
        // STEP 8 — VERIFY ORDER CONFIRMATION
        // ─────────────────────────────────────
        test.info("STEP 8: Verifying order confirmation");

        String confirmationHeader = checkoutPage.getConfirmationHeader();
        test.info("Confirmation message: " + confirmationHeader);

        Assert.assertEquals(
            confirmationHeader,
            "Thank you for your order!",
            "Order confirmation message mismatch"
        );
        test.pass("ORDER PLACED SUCCESSFULLY — End to end flow completed!");
    }
}