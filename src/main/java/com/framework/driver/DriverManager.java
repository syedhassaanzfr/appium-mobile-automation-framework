package com.framework.driver;

import io.appium.java_client.AppiumDriver;

/**
 * Thread-safe driver holder — one driver per test thread,
 * enabling parallel execution (e.g. Android and iOS suites side by side).
 */
public final class DriverManager {

    private static final ThreadLocal<AppiumDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {
    }

    public static void start() {
        if (DRIVER.get() != null) {
            throw new IllegalStateException("Driver already started on this thread — missing quit()?");
        }
        DRIVER.set(DriverFactory.create());
    }

    public static AppiumDriver driver() {
        AppiumDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("Driver not started on this thread — call DriverManager.start() first.");
        }
        return driver;
    }

    public static void quit() {
        AppiumDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                DRIVER.remove();
            }
        }
    }
}
