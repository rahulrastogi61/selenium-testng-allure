package com.example.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {
    private final By firstName = By.id("first-name");
    private final By lastName = By.id("last-name");
    private final By postalCode = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By finishButton = By.id("finish");
    private final By error = By.cssSelector("[data-test='error']");
    private final By confirmation = By.cssSelector(".complete-header");

    public CheckoutPage(WebDriver driver) {
        super(driver);
        wait.urlContains("checkout-step-one");
    }

    @Step("Enter customer details: {first} {last}, {zip}")
    public CheckoutPage enterDetails(String first, String last, String zip) {
        type(firstName, first);
        type(lastName, last);
        type(postalCode, zip);
        click(continueButton);
        return this;
    }

    @Step("Finish order")
    public CheckoutPage finish() {
        click(finishButton);
        return this;
    }

    @Step("Read order confirmation")
    public String confirmationMessage() {
        return textOf(confirmation);
    }

    @Step("Read checkout error")
    public String errorMessage() {
        return textOf(error);
    }
}
