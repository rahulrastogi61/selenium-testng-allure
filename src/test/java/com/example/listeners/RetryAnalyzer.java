package com.example.listeners;

import com.example.config.ConfigReader;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/** Re-runs a failed test up to retry.count times to absorb environment flakiness (network, slow page). */
public class RetryAnalyzer implements IRetryAnalyzer {
    private int attempt = 0;

    @Override
    public boolean retry(ITestResult result) {
        return attempt++ < ConfigReader.retryCount();
    }
}
