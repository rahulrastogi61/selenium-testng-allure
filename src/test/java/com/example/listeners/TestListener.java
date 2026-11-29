package com.example.listeners;

import com.example.driver.DriverManager;
import com.example.utils.ScreenshotUtils;
import io.qameta.allure.Allure;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;

/**
 * Captures test status in the log and failure evidence (screenshot, page URL, stack trace) in Allure.
 * Runs while the browser is still open because DriverManager.quit() happens later, in @AfterMethod.
 */
public class TestListener implements ITestListener {
    private static final Logger LOG = LoggerFactory.getLogger(TestListener.class);

    @Override public void onTestStart(ITestResult r)   { LOG.info("START   {}", name(r)); }
    @Override public void onTestSuccess(ITestResult r) { LOG.info("PASS    {}", name(r)); }
    @Override public void onTestSkipped(ITestResult r) { LOG.warn("SKIP/RETRY {}", name(r)); }

    @Override
    public void onTestFailure(ITestResult r) {
        LOG.error("FAIL    {} -> {}", name(r), r.getThrowable() == null ? "" : r.getThrowable().getMessage());
        WebDriver driver = DriverManager.getDriver();
        if (driver == null) return;
        try {
            byte[] png = ScreenshotUtils.asBytes(driver);
            Allure.addAttachment("Screenshot on failure", "image/png", new ByteArrayInputStream(png), "png");
            ScreenshotUtils.saveToDisk(png, name(r));
            Allure.addAttachment("Page URL at failure", "text/plain", driver.getCurrentUrl());
        } catch (Exception e) {
            LOG.warn("Could not capture failure evidence: {}", e.getMessage());
        }
    }

    private static String name(ITestResult r) {
        Object[] p = r.getParameters();
        return r.getMethod().getMethodName() + (p.length == 0 ? "" : java.util.Arrays.toString(p));
    }
}
