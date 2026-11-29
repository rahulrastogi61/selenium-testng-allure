package com.example.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage {
    private final By title = By.cssSelector(".title");
    private final By items = By.cssSelector(".inventory_item");
    private final By cartBadge = By.cssSelector(".shopping_cart_badge");
    private final By cartLink = By.cssSelector(".shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    private static String slug(String productName) {
        return productName.toLowerCase().replace(' ', '-');
    }

    @Step("Get page title")
    public String title() {
        return textOf(title);
    }

    @Step("Count products")
    public int productCount() {
        wait.present(items);
        return all(items).size();
    }

    @Step("Add {productName} to cart")
    public InventoryPage addToCart(String productName) {
        click(By.id("add-to-cart-" + slug(productName)));
        return this;
    }

    @Step("Remove {productName} from cart")
    public InventoryPage removeFromCart(String productName) {
        click(By.id("remove-" + slug(productName)));
        return this;
    }

    @Step("Read cart badge count")
    public int cartCount() {
        return Integer.parseInt(textOf(cartBadge));
    }

    /** The badge disappears entirely when the cart is empty. */
    @Step("Check cart is empty")
    public boolean isCartEmpty() {
        return !isPresent(cartBadge);
    }

    @Step("Open cart")
    public CartPage openCart() {
        click(cartLink);
        return new CartPage(driver);
    }
}
