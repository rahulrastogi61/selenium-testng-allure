package com.example.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public final class ScreenshotUtils {
    private ScreenshotUtils() {}

    public static byte[] asBytes(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    /** Also keeps a copy on disk (target/screenshots) so CI can upload it as a plain artifact. */
    public static Path saveToDisk(byte[] png, String testName) {
        try {
            Path dir = Paths.get("target", "screenshots");
            Files.createDirectories(dir);
            String safe = testName.replaceAll("[^a-zA-Z0-9._-]", "_");
            return Files.write(dir.resolve(safe + "_" + System.currentTimeMillis() + ".png"), png);
        } catch (IOException e) {
            throw new IllegalStateException("Could not save screenshot", e);
        }
    }
}
