package com.example.tests;

import com.example.base.BaseTest;
import com.example.data.Models.LoginCase;
import com.example.data.Models.User;
import com.example.data.TestDataProvider;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

@Epic("Authentication")
@Feature("Login")
public class LoginTests extends BaseTest {

    @Test(description = "Standard user can log in", groups = {"smoke", "regression"})
    @Story("Valid login")
    @Severity(SeverityLevel.BLOCKER)
    @Description("A valid user lands on the Products page.")
    public void validLogin() {
        User user = TestDataProvider.standardUser();
        String title = openLoginPage().loginSuccessfully(user.username(), user.password()).title();
        assertEquals(title, "Products");
    }

    @Test(dataProvider = "invalidLogins", dataProviderClass = TestDataProvider.class,
            description = "Invalid logins show an error", groups = "regression")
    @Story("Invalid login")
    @Severity(SeverityLevel.CRITICAL)
    public void invalidLogin(LoginCase data) {
        String msg = openLoginPage().loginAs(data.username(), data.password()).errorMessage();
        assertTrue(msg.contains(data.expectedError()), "Unexpected error: " + msg);
    }
}
