package com.example.tests;

import com.example.base.BaseTest;
import com.example.data.Models.CheckoutCase;
import com.example.data.Models.User;
import com.example.data.TestDataProvider;
import com.example.pages.CheckoutPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

@Epic("Shopping")
@Feature("Checkout")
public class CheckoutTests extends BaseTest {

    private CheckoutPage startCheckout() {
        User user = TestDataProvider.standardUser();
        return openLoginPage()
                .loginSuccessfully(user.username(), user.password())
                .addToCart("Sauce Labs Backpack")
                .openCart()
                .checkout();
    }

    @Test(description = "User can complete an order end to end", groups = {"smoke", "regression"})
    @Story("Place order")
    @Severity(SeverityLevel.BLOCKER)
    public void completeOrder() {
        CheckoutPage checkout = startCheckout().enterDetails("Jane", "Doe", "12345").finish();
        assertEquals(checkout.confirmationMessage(), "Thank you for your order!");
    }

    @Test(dataProvider = "invalidCheckout", dataProviderClass = TestDataProvider.class,
            description = "Missing customer details block checkout", groups = "regression")
    @Story("Checkout validation")
    @Severity(SeverityLevel.CRITICAL)
    public void checkoutValidation(CheckoutCase data) {
        String msg = startCheckout()
                .enterDetails(data.firstName(), data.lastName(), data.postalCode())
                .errorMessage();
        assertTrue(msg.contains(data.expectedError()), "Unexpected error: " + msg);
    }
}
