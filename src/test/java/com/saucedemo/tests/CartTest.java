package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    // Helper method — logs in before cart tests
    private InventoryPage loginAndGetInventory() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(VALID_USER, VALID_PASS);
        return new InventoryPage(driver);
    }

    // ── Test 1: Add one product and verify cart count ──
    @Test(priority = 1, description = "Adding one product updates cart badge to 1")
    public void testAddOneProductToCart() {
        test.info("Logging in and adding one product to cart");

        InventoryPage inventoryPage = loginAndGetInventory();
        inventoryPage.addProductToCart("sauce-labs-backpack");

        String cartCount = inventoryPage.getCartCount();
        test.info("Cart badge count: " + cartCount);

        Assert.assertEquals(cartCount, "1",
            "Cart count should be 1 after adding one product");
        test.pass("Cart badge correctly shows 1 after adding one product.");
    }

    // ── Test 2: Add multiple products and verify cart count ──
    @Test(priority = 2, description = "Adding multiple products updates cart count correctly")
    public void testAddMultipleProductsToCart() {
        test.info("Logging in and adding multiple products");

        InventoryPage inventoryPage = loginAndGetInventory();
        inventoryPage.addProductToCart("sauce-labs-backpack");
        inventoryPage.addProductToCart("sauce-labs-bike-light");
        inventoryPage.addProductToCart("sauce-labs-bolt-t-shirt");

        String cartCount = inventoryPage.getCartCount();
        test.info("Cart badge count: " + cartCount);

        Assert.assertEquals(cartCount, "3",
            "Cart count should be 3 after adding 3 products");
        test.pass("Cart badge correctly shows 3 after adding 3 products.");
    }

    // ── Test 3: Verify product appears in cart page ──
    @Test(priority = 3, description = "Added product is visible on the cart page")
    public void testProductAppearsInCart() {
        test.info("Adding backpack and verifying it appears on cart page");

        InventoryPage inventoryPage = loginAndGetInventory();
        inventoryPage.addProductToCart("sauce-labs-backpack");
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage(driver);

        Assert.assertTrue(
            cartPage.isProductInCart("Sauce Labs Backpack"),
            "Sauce Labs Backpack not found in cart"
        );
        test.pass("Sauce Labs Backpack correctly visible on cart page.");
    }

    // ── Test 4: Remove item from cart ──
    @Test(priority = 4, description = "Removing all items empties the cart")
    public void testRemoveAllItemsFromCart() {
        test.info("Adding products then removing all from cart");

        InventoryPage inventoryPage = loginAndGetInventory();
        inventoryPage.addProductToCart("sauce-labs-backpack");
        inventoryPage.addProductToCart("sauce-labs-bike-light");
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.removeAllItems();

        Assert.assertTrue(
            cartPage.isCartEmpty(),
            "Cart should be empty after removing all items"
        );
        test.pass("All items removed successfully. Cart is empty.");
    }

    // ── Test 5: Continue shopping returns to inventory ──
    @Test(priority = 5, description = "Continue Shopping button returns to inventory page")
    public void testContinueShoppingFromCart() {
        test.info("Going to cart and clicking Continue Shopping");

        InventoryPage inventoryPage = loginAndGetInventory();
        inventoryPage.addProductToCart("sauce-labs-backpack");
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickContinueShopping();

        Assert.assertTrue(
            cartPage.getCurrentUrl().contains("inventory"),
            "Should return to inventory page after Continue Shopping"
        );
        test.pass("Continue Shopping correctly returned to inventory page.");
    }
}