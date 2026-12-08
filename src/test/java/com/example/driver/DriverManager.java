package com.example.driver;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.time.Duration;
import java.util.Properties;

/**
 * Creates and holds the AndroidDriver (the object that controls the phone).
 */
public class DriverManager {

    private static final ThreadLocal<AndroidDriver> DRIVER = new ThreadLocal<>();
    private static final Properties CONFIG = loadConfig();

    public static AndroidDriver getDriver() {
        return DRIVER.get();
    }

    public static void startDriver() {
        // "Capabilities" = settings that tell Appium which device and which app to use
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(get("device.name"))
                .setApp(new File(get("app.path")).getAbsolutePath())
                .setNewCommandTimeout(Duration.ofSeconds(120))
                .setAutoGrantPermissions(true)
                // Slow emulators need more time on the first run
                .setUiautomator2ServerInstallTimeout(Duration.ofSeconds(120))
                .setUiautomator2ServerLaunchTimeout(Duration.ofSeconds(120))
                .setAdbExecTimeout(Duration.ofSeconds(120));

        String udid = get("device.udid");
        if (udid != null && !udid.isBlank()) {
            options.setUdid(udid); // pick a specific device (needed for real phones)
        }

        try {
            AndroidDriver driver = new AndroidDriver(URI.create(get("appium.url")).toURL(), options);
            DRIVER.set(driver);
        } catch (Exception e) {
            throw new RuntimeException("Could not connect to Appium. Is the server running ('appium')? "
                    + "Is the emulator/phone listed in 'adb devices'?", e);
        }
    }

    public static void quitDriver() {
        AndroidDriver driver = DRIVER.get();
        if (driver != null) {
            driver.quit();
            DRIVER.remove();
        }
    }

    /** Command-line value (-Dkey=value) wins over the config file. */
    private static String get(String key) {
        return System.getProperty(key, CONFIG.getProperty(key));
    }

    /**
     * Loads config-<env>.properties from src/test/resources.
     * Choose the environment with -Denv=... (default: emulator).
     */
    private static Properties loadConfig() {
        String env = System.getProperty("env", "emulator");
        String file = "config-" + env + ".properties";
        Properties p = new Properties();
        try (InputStream in = DriverManager.class.getClassLoader().getResourceAsStream(file)) {
            if (in == null) {
                throw new RuntimeException("Config file not found: src/test/resources/" + file);
            }
            p.load(in);
        } catch (IOException e) {
            throw new RuntimeException("Could not read " + file, e);
        }
        System.out.println("Using config: " + file);
        return p;
    }
}
