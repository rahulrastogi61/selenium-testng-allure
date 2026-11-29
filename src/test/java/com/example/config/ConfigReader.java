package com.example.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Single entry point for all non-sensitive execution settings.
 *
 * Resolution order (highest priority first):
 *   1. JVM system property        -Dbrowser=firefox
 *   2. OS environment variable    BROWSER=firefox  (dots become underscores, upper-cased: BASE_URL)
 *   3. config/{env}.properties    selected with -Denv=qa|staging (default: qa)
 *   4. config/default.properties  shared defaults
 *
 * Secrets (real passwords, tokens) must never be committed: supply them through
 * environment variables / CI secrets and read them with {@link #get(String)}.
 */
public final class ConfigReader {
    private static final Properties PROPS = new Properties();
    private static final String ENV = System.getProperty("env", System.getenv().getOrDefault("ENV", "qa"));

    static {
        load("config/default.properties", true);
        load("config/" + ENV + ".properties", false);
    }

    private ConfigReader() {}

    private static void load(String path, boolean mandatory) {
        try (InputStream in = Thread.currentThread().getContextClassLoader().getResourceAsStream(path)) {
            if (in == null) {
                if (mandatory) throw new IllegalStateException("Missing config file: " + path);
                return;
            }
            PROPS.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Cannot read " + path, e);
        }
    }

    public static String get(String key) {
        String value = System.getProperty(key);
        if (value == null) value = System.getenv(key.toUpperCase().replace('.', '_'));
        if (value == null) value = PROPS.getProperty(key);
        return value;
    }

    public static String get(String key, String fallback) {
        String v = get(key);
        return v == null || v.isBlank() ? fallback : v;
    }

    public static int getInt(String key, int fallback) {
        String v = get(key);
        return v == null || v.isBlank() ? fallback : Integer.parseInt(v.trim());
    }

    public static boolean getBoolean(String key, boolean fallback) {
        String v = get(key);
        return v == null || v.isBlank() ? fallback : Boolean.parseBoolean(v.trim());
    }

    // ---- typed accessors used across the framework ----
    public static String environment()       { return ENV; }
    public static String baseUrl()           { return get("base.url"); }
    public static String browser()           { return get("browser", "chrome"); }
    public static boolean headless()         { return getBoolean("headless", true); }
    public static String remoteUrl()         { return get("remote.url", ""); }
    public static int explicitWaitSeconds()  { return getInt("wait.explicit.seconds", 10); }
    public static int pageLoadSeconds()      { return getInt("wait.pageload.seconds", 30); }
    public static int retryCount()           { return getInt("retry.count", 1); }
}
