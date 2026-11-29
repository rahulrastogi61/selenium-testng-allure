package com.example.driver;

import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URI;
import java.util.Map;

/**
 * Factory pattern: knows HOW to build a configured driver for a browser, local or remote (Selenium Grid).
 * Lifecycle (ThreadLocal storage, quit) lives in {@link DriverManager}.
 * Selenium Manager (built into Selenium 4.6+) downloads the matching driver binary automatically.
 */
public final class DriverFactory {
    private DriverFactory() {}

    public static WebDriver create(String browser, boolean headless, String remoteUrl) {
        boolean remote = remoteUrl != null && !remoteUrl.isBlank();
        switch (browser.toLowerCase()) {
            case "firefox": {
                FirefoxOptions o = new FirefoxOptions();
                if (headless) o.addArguments("-headless");
                return remote ? remote(remoteUrl, o) : new FirefoxDriver(o);
            }
            case "edge": {
                EdgeOptions o = new EdgeOptions();
                o.addArguments("--window-size=1920,1080");
                if (headless) o.addArguments("--headless=new");
                return remote ? remote(remoteUrl, o) : new EdgeDriver(o);
            }
            case "chrome": {
                ChromeOptions o = new ChromeOptions();
                o.addArguments("--window-size=1920,1080", "--disable-notifications");
                // Suppress password-manager popups that can interfere with saucedemo
                o.setExperimentalOption("prefs", Map.of(
                        "credentials_enable_service", false,
                        "profile.password_manager_enabled", false,
                        "profile.password_manager_leak_detection", false));
                if (headless) o.addArguments("--headless=new");
                // Needed when Chrome runs as root inside CI containers
                if (System.getenv("CI") != null) o.addArguments("--no-sandbox", "--disable-dev-shm-usage");
                return remote ? remote(remoteUrl, o) : new ChromeDriver(o);
            }
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser + " (use chrome|firefox|edge)");
        }
    }

    private static WebDriver remote(String url, MutableCapabilities options) {
        try {
            return new RemoteWebDriver(URI.create(url).toURL(), options);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Invalid remote.url: " + url, e);
        }
    }
}
