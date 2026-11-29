package com.example.reporting;

import com.example.config.ConfigReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ISuite;
import org.testng.ISuiteListener;

import java.io.IOException;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

/** Writes environment.properties into allure-results so the report's "Environment" widget shows run context. */
public class EnvironmentWriter implements ISuiteListener {
    private static final Logger LOG = LoggerFactory.getLogger(EnvironmentWriter.class);

    @Override
    public void onStart(ISuite suite) {
        Properties p = new Properties();
        p.setProperty("Environment", ConfigReader.environment());
        p.setProperty("Base.URL", String.valueOf(ConfigReader.baseUrl()));
        p.setProperty("Browser", ConfigReader.browser());
        p.setProperty("Headless", String.valueOf(ConfigReader.headless()));
        p.setProperty("Grid", ConfigReader.remoteUrl().isBlank() ? "local" : ConfigReader.remoteUrl());
        p.setProperty("Retry.Count", String.valueOf(ConfigReader.retryCount()));
        p.setProperty("Java", System.getProperty("java.version"));
        p.setProperty("OS", System.getProperty("os.name"));

        Path dir = Paths.get(System.getProperty("allure.results.directory", "target/allure-results"));
        try {
            Files.createDirectories(dir);
            try (Writer w = Files.newBufferedWriter(dir.resolve("environment.properties"))) {
                p.store(w, null);
            }
        } catch (IOException e) {
            LOG.warn("Could not write Allure environment file: {}", e.getMessage());
        }
    }
}
