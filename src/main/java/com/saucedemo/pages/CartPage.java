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

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // ── Locators — verified against SauceDemo DOM ──
    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingButton;

    // FIXED: correct class for product name inside cart is "inventory_item_name"
    // NOT "cart_item_label" which is a container, not the name element
    @FindBy(className = "inventory_item_name")
    private List<WebElement> itemNames;

    // ── Constructor ──
    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    // ── Actions ──

    /**
     * Clicks checkout button and waits for checkout-step-one URL.
     * Without the URL wait, the next page's elements are accessed
     * before the page finishes loading — causing NoSuchElementException.
     */
    public void clickCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton));
        checkoutButton.click();
        // Wait for checkout step one page to fully load
        wait.until(ExpectedConditions.urlContains("checkout-step-one"));
    }

    /**
     * Clicks Continue Shopping and waits for inventory page URL.
     */
    public void clickContinueShopping() {
        wait.until(ExpectedConditions.elementToBeClickable(continueShoppingButton));
        continueShoppingButton.click();
        wait.until(ExpectedConditions.urlContains("inventory"));
    }

    /**
     * Removes all items from cart one by one.
     * Uses while loop + re-fetch each iteration to avoid
     * StaleElementReferenceException after each removal.
     */
    public void removeAllItems() {
        while (true) {
            List<WebElement> removeButtons = driver.findElements(
                By.xpath("//button[text()='Remove']")
            );
            if (removeButtons.isEmpty()) {
                break;
            }
            removeButtons.get(0).click();
        }
        System.out.println("All items removed from cart.");
    }

    // Remove one specific item by its product slug
    public void removeItemByName(String productSlug) {
        String removeButtonId = "remove-" + productSlug;
        WebElement removeButton = wait.until(
            ExpectedConditions.elementToBeClickable(By.id(removeButtonId))
        );
        removeButton.click();
    }

    // ── Getters — used by test class for assertions ──

    public int getCartItemCount() {
        return cartItems.size();
    }

    public boolean isCartEmpty() {
        return cartItems.isEmpty();
    }

    // Checks if a specific product name text exists in the cart
    public boolean isProductInCart(String productName) {
        wait.until(ExpectedConditions.visibilityOfAllElements(itemNames));
        for (WebElement item : itemNames) {
            if (item.getText().equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}