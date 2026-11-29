package com.example.pages;

import com.example.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * Parent of every page object. Holds the driver and wraps raw Selenium calls with waits and logging,
 * so concrete pages contain only locators and business-level actions - never assertions.
 */
public abstract class BasePage {
    protected final Logger log = LoggerFactory.getLogger(getClass());
    protected final WebDriver driver;
    protected final WaitUtils wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    protected void click(By locator) {
        log.debug("click {}", locator);
        wait.clickable(locator).click();
    }

    protected void type(By locator, String text) {
        log.debug("type '{}' into {}", text, locator);
        WebElement el = wait.visible(locator);
        el.clear();
        el.sendKeys(text);
    }

    protected String textOf(By locator) {
        return wait.visible(locator).getText();
    }

    protected List<WebElement> all(By locator) {
        return driver.findElements(locator);
    }

    protected boolean isPresent(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    public String currentUrl() {
        return driver.getCurrentUrl();
    }
}
