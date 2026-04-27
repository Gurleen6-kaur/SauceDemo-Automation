package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InventoryTest extends BaseTest {

    // Helper — login first, then return inventory page object
    private InventoryPage loginAndGetInventory() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(VALID_USER, VALID_PASS);
        return new InventoryPage(driver);
    }

    // ── Test 1: Page title should be "Products" ──
    @Test(priority = 1, description = "Inventory page title shows Products")
    public void testInventoryPageTitle() {
        test.info("Verifying page title on inventory page");

        InventoryPage inventoryPage = loginAndGetInventory();
        String title = inventoryPage.getPageTitle();
        test.info("Title found: " + title);

        Assert.assertEquals(title, "Products",
            "Page title should be 'Products'");

        test.pass("Page title is correctly 'Products'");
    }

    // ── Test 2: Exactly 6 products should be displayed ──
    @Test(priority = 2, description = "Inventory page shows exactly 6 products")
    public void testTotalProductsCount() {
        test.info("Counting products on inventory page");

        InventoryPage inventoryPage = loginAndGetInventory();
        int count = inventoryPage.getTotalProductsCount();
        test.info("Products found: " + count);

        Assert.assertEquals(count, 6,
            "Should display exactly 6 products");

        test.pass("Inventory page correctly shows 6 products");
    }

    // ── Test 3: Cart badge hidden when nothing added ──
    @Test(priority = 3, description = "Cart badge not visible when cart is empty")
    public void testCartBadgeHiddenOnLoad() {
        test.info("Checking cart badge is hidden before adding anything");

        InventoryPage inventoryPage = loginAndGetInventory();

        Assert.assertFalse(inventoryPage.isCartBadgeDisplayed(),
            "Cart badge should not be visible when cart is empty");

        test.pass("Cart badge correctly hidden on empty cart");
    }

    // ── Test 4: Adding one product shows badge as 1 ──
    @Test(priority = 4, description = "Adding one product shows cart badge as 1")
    public void testAddOneProduct() {
        test.info("Adding one product and verifying cart badge");

        InventoryPage inventoryPage = loginAndGetInventory();
        inventoryPage.addProductToCart("sauce-labs-backpack");

        String count = inventoryPage.getCartCount();
        test.info("Cart badge: " + count);

        Assert.assertEquals(count, "1",
            "Cart badge should show 1 after adding one product");

        test.pass("Cart badge correctly shows 1");
    }

    // ── Test 5: Adding 3 products shows badge as 3 ──
    @Test(priority = 5, description = "Adding 3 products shows cart badge as 3")
    public void testAddThreeProducts() {
        test.info("Adding 3 products and verifying cart badge");

        InventoryPage inventoryPage = loginAndGetInventory();
        inventoryPage.addProductToCart("sauce-labs-backpack");
        inventoryPage.addProductToCart("sauce-labs-bike-light");
        inventoryPage.addProductToCart("sauce-labs-bolt-t-shirt");

        String count = inventoryPage.getCartCount();
        test.info("Cart badge: " + count);

        Assert.assertEquals(count, "3",
            "Cart badge should show 3 after adding 3 products");

        test.pass("Cart badge correctly shows 3");
    }

    // ── Test 6: Inventory page URL contains inventory ──
    @Test(priority = 6, description = "Inventory page URL contains inventory keyword")
    public void testInventoryPageURL() {
        test.info("Verifying URL after login");

        InventoryPage inventoryPage = loginAndGetInventory();
        String url = inventoryPage.getCurrentUrl();
        test.info("URL: " + url);

        Assert.assertTrue(url.contains("inventory"),
            "URL should contain inventory after login");

        test.pass("Inventory page URL is correct");
    }

    // ── Test 7: Logout returns to login page ──
    @Test(priority = 7, description = "Logout from inventory returns to login page")
    public void testLogout() {
        test.info("Testing logout from inventory page");

        InventoryPage inventoryPage = loginAndGetInventory();
        inventoryPage.logout();

        String url = driver.getCurrentUrl();
        test.info("URL after logout: " + url);

        Assert.assertEquals(url, "https://www.saucedemo.com/",
            "Should redirect to login page after logout");

        test.pass("Logout successful — on login page");
    }
}