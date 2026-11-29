package com.example.driver;

import com.example.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

/**
 * Owns the WebDriver session lifecycle: create, configure, expose, close.
 * ThreadLocal gives every test thread its own browser, which makes parallel execution safe.
 */
public final class DriverManager {
    private static final Logger LOG = LoggerFactory.getLogger(DriverManager.class);
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {}

    public static void start() {
        WebDriver driver = DriverFactory.create(
                ConfigReader.browser(), ConfigReader.headless(), ConfigReader.remoteUrl());
        // Implicit wait stays 0: mixing implicit and explicit waits causes unpredictable timeouts.
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(ConfigReader.pageLoadSeconds()));
        DRIVER.set(driver);
        LOG.info("Started {} (headless={}, remote={})", ConfigReader.browser(), ConfigReader.headless(),
                ConfigReader.remoteUrl().isBlank() ? "no" : ConfigReader.remoteUrl());
    }

    /** @return the current thread's driver, or null if none is running. */
    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    public static void quit() {
        WebDriver d = DRIVER.get();
        if (d == null) return;
        try {
            d.quit();
        } finally {
            DRIVER.remove();
            LOG.info("Browser closed");
        }
    }
}
