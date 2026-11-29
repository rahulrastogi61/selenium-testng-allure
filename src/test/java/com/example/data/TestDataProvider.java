package com.example.data;

import com.example.data.Models.CheckoutCase;
import com.example.data.Models.LoginCase;
import com.example.data.Models.User;
import com.fasterxml.jackson.core.type.TypeReference;
import org.testng.annotations.DataProvider;

import java.util.List;

/**
 * Central place that supplies test inputs and expected outcomes.
 * Tests reference it with {@code @Test(dataProvider = "...", dataProviderClass = TestDataProvider.class)},
 * so test classes stay free of hard-coded data and the data can be edited without touching code.
 */
public final class TestDataProvider {
    private TestDataProvider() {}

    public static User standardUser() {
        return JsonDataReader.read("users.json", new TypeReference<java.util.Map<String, User>>() {}).get("standard");
    }

    /** parallel = true lets each row run on its own thread when the suite enables data-provider threads. */
    @DataProvider(name = "invalidLogins", parallel = true)
    public static Object[][] invalidLogins() {
        List<LoginCase> cases = JsonDataReader.read("login-invalid.json", new TypeReference<>() {});
        return cases.stream().map(c -> new Object[]{c}).toArray(Object[][]::new);
    }

    @DataProvider(name = "invalidCheckout", parallel = true)
    public static Object[][] invalidCheckout() {
        List<CheckoutCase> cases = JsonDataReader.read("checkout-invalid.json", new TypeReference<>() {});
        return cases.stream().map(c -> new Object[]{c}).toArray(Object[][]::new);
    }
}
