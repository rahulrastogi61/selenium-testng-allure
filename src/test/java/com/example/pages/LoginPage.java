package com.example.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By error = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open login page {url}")
    public LoginPage open(String url) {
        driver.get(url);
        wait.visible(loginButton);
        return this;
    }

    /** Fills the form and submits; returns this because the outcome (page or error) depends on the data. */
    @Step("Log in as {user}")
    public LoginPage loginAs(String user, String pass) {
        type(username, user);
        type(password, pass);
        click(loginButton);
        return this;
    }

    /** Happy-path variant: returns the next page object so tests read as a fluent flow. */
    @Step("Log in successfully as {user}")
    public InventoryPage loginSuccessfully(String user, String pass) {
        loginAs(user, pass);
        return new InventoryPage(driver);
    }

    @Step("Read error message")
    public String errorMessage() {
        return textOf(error);
    }
}
