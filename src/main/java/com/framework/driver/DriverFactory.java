package com.framework.driver;

import com.framework.config.ConfigLoader;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

/**
 * Builds platform-specific drivers from configuration.
 * All capabilities come from properties files / -D overrides — nothing hardcoded.
 */
public final class DriverFactory {

    private DriverFactory() {
    }

    public static AppiumDriver create() {
        String platform = ConfigLoader.platform();
        return switch (platform) {
            case "android" -> createAndroid();
            case "ios" -> createIos();
            default -> throw new IllegalArgumentException(
                "Unsupported platform '" + platform + "'. Use -Dplatform=android|ios");
        };
    }

    private static AndroidDriver createAndroid() {
        UiAutomator2Options options = new UiAutomator2Options()
            .setDeviceName(ConfigLoader.getRequired("device.name"))
            .setApp(appPath())
            .setAppWaitActivity(ConfigLoader.get("app.wait.activity", "*"))
            .setAutoGrantPermissions(true)
            .setNewCommandTimeout(Duration.ofSeconds(120));

        String platformVersion = ConfigLoader.get("platform.version");
        if (platformVersion != null) {
            options.setPlatformVersion(platformVersion);
        }
        return new AndroidDriver(serverUrl(), options);
    }

    private static IOSDriver createIos() {
        XCUITestOptions options = new XCUITestOptions()
            .setDeviceName(ConfigLoader.getRequired("device.name"))
            .setApp(appPath())
            .setAutoAcceptAlerts(true)
            .setNewCommandTimeout(Duration.ofSeconds(120));

        String platformVersion = ConfigLoader.get("platform.version");
        if (platformVersion != null) {
            options.setPlatformVersion(platformVersion);
        }
        return new IOSDriver(serverUrl(), options);
    }

    private static String appPath() {
        Path path = Paths.get(ConfigLoader.getRequired("app.path")).toAbsolutePath();
        if (!path.toFile().exists()) {
            throw new IllegalStateException(
                "App binary not found: " + path + " — see apps/README.md for download instructions.");
        }
        return path.toString();
    }

    private static URL serverUrl() {
        String url = ConfigLoader.get("appium.server.url", "http://127.0.0.1:4723");
        try {
            return new URL(url);
        } catch (MalformedURLException e) {
            throw new IllegalStateException("Invalid appium.server.url: " + url, e);
        }
    }
}
