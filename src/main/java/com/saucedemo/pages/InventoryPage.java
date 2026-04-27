package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class InventoryPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // ── Locators — verified against SauceDemo DOM ──
    @FindBy(className = "inventory_item")
    private List<WebElement> allProducts;

    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuButton;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    @FindBy(className = "title")
    private WebElement pageTitle;

    // ── Constructor ──
    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    // ── Actions ──

    /**
     * Adds a product to cart by its exact product-id slug.
     * Example: addProductToCart("sauce-labs-backpack")
     *
     * After clicking Add to Cart, we wait for the button to change
     * to "Remove" — this CONFIRMS the item was actually added
     * before we move to the next step. Without this wait,
     * Selenium moves too fast and cart count can be wrong.
     */
    public void addProductToCart(String productSlug) {
        String addButtonId    = "add-to-cart-" + productSlug;
        String removeButtonId = "remove-" + productSlug;

        // Wait for Add to Cart button and click it
        WebElement addButton = wait.until(
            ExpectedConditions.elementToBeClickable(By.id(addButtonId))
        );
        addButton.click();

        // Wait until button changes to Remove — confirms item was added
        wait.until(
            ExpectedConditions.presenceOfElementLocated(By.id(removeButtonId))
        );
        System.out.println("Successfully added to cart: " + productSlug);
    }

    /**
     * Navigates to cart page by clicking the cart icon.
     * Waits for the URL to contain "cart" before returning
     * so the next page's elements are guaranteed to be available.
     */
    public void goToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon));
        cartIcon.click();
        // Wait for cart page URL before returning
        wait.until(ExpectedConditions.urlContains("cart"));
    }

    // Opens hamburger menu and clicks logout
    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(menuButton));
        menuButton.click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink));
        logoutLink.click();
        // Wait for redirect back to login page
        wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/"));
    }

    // ── Getters — used by test class for assertions ──

    // Returns cart badge count as String e.g. "1", "3"
    // Returns "0" if badge is not visible (cart is empty)
    public String getCartCount() {
        try {
            wait.until(ExpectedConditions.visibilityOf(cartBadge));
            return cartBadge.getText();
        } catch (Exception e) {
            return "0";
        }
    }

    public boolean isCartBadgeDisplayed() {
        try {
            return cartBadge.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getPageTitle() {
        wait.until(ExpectedConditions.visibilityOf(pageTitle));
        return pageTitle.getText();
    }

    public int getTotalProductsCount() {
        wait.until(ExpectedConditions.visibilityOfAllElements(allProducts));
        return allProducts.size();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}