package com.example.tests;

import com.example.base.BaseTest;
import com.example.data.Models.User;
import com.example.data.TestDataProvider;
import com.example.pages.InventoryPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

@Epic("Shopping")
@Feature("Cart")
public class CartTests extends BaseTest {
    private static final String BACKPACK = "Sauce Labs Backpack";
    private static final String BIKE_LIGHT = "Sauce Labs Bike Light";

    private InventoryPage loginAsStandardUser() {
        User user = TestDataProvider.standardUser();
        return openLoginPage().loginSuccessfully(user.username(), user.password());
    }

    @Test(description = "Inventory lists six products", groups = {"smoke", "regression"})
    @Story("Browse products")
    @Severity(SeverityLevel.NORMAL)
    public void inventoryShowsSixProducts() {
        assertEquals(loginAsStandardUser().productCount(), 6);
    }

    @Test(description = "Adding items updates the cart badge", groups = {"smoke", "regression"})
    @Story("Add to cart")
    @Severity(SeverityLevel.CRITICAL)
    public void addingItemsUpdatesBadge() {
        InventoryPage inventory = loginAsStandardUser();
        inventory.addToCart(BACKPACK).addToCart(BIKE_LIGHT);
        assertEquals(inventory.cartCount(), 2);
    }

    @Test(description = "Removing the only item empties the cart", groups = "regression")
    @Story("Remove from cart")
    @Severity(SeverityLevel.NORMAL)
    public void removingItemEmptiesCart() {
        InventoryPage inventory = loginAsStandardUser();
        inventory.addToCart(BACKPACK).removeFromCart(BACKPACK);
        assertTrue(inventory.isCartEmpty(), "Cart badge should be gone");
    }

    @Test(description = "Cart page lists the added products", groups = "regression")
    @Story("View cart")
    @Severity(SeverityLevel.NORMAL)
    public void cartPageListsAddedItems() {
        InventoryPage inventory = loginAsStandardUser();
        inventory.addToCart(BACKPACK).addToCart(BIKE_LIGHT);
        assertEquals(inventory.openCart().productNames(), List.of(BACKPACK, BIKE_LIGHT));
    }
}
