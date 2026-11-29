package com.example.base;

import com.example.config.ConfigReader;
import com.example.driver.DriverManager;
import com.example.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Common test lifecycle: a fresh browser per test method, opened on the configured base URL, always closed.
 * Failure screenshots are handled by TestListener, keeping this class focused on setup/teardown.
 */
public abstract class BaseTest {

    protected WebDriver driver() {
        return DriverManager.getDriver();
    }



    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverManager.start();
    }

    /** Opens the application's login page; every test in this suite starts there. */
    protected LoginPage openLoginPage() {
        return new LoginPage(driver()).open(ConfigReader.baseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quit();
    }
}
