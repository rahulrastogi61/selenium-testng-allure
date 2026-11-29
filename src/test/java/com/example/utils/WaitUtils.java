package com.example.utils;

import com.example.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/** Reusable explicit waits - no Thread.sleep anywhere in the framework. */
public final class WaitUtils {
    private final WebDriverWait wait;

    public WaitUtils(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.explicitWaitSeconds()));
    }

    public WebElement visible(By locator)   { return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)); }
    public WebElement present(By locator)   { return wait.until(ExpectedConditions.presenceOfElementLocated(locator)); }
    public WebElement clickable(By locator) { return wait.until(ExpectedConditions.elementToBeClickable(locator)); }
    public boolean urlContains(String part) { return wait.until(ExpectedConditions.urlContains(part)); }
}
