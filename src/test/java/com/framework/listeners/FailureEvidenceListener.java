package com.framework.listeners;

import com.framework.driver.DriverManager;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Captures a screenshot and the page source whenever a test fails —
 * the two artefacts you need to debug a mobile failure without re-running it.
 */
public class FailureEvidenceListener implements ITestListener {

    private static final DateTimeFormatter STAMP = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

    @Override
    public void onTestFailure(ITestResult result) {
        AppiumDriver driver;
        try {
            driver = DriverManager.driver();
        } catch (IllegalStateException e) {
            return; // driver never started — nothing to capture
        }

        String name = result.getMethod().getMethodName() + "-" + LocalDateTime.now().format(STAMP);
        try {
            Path dir = Paths.get("screenshots");
            Files.createDirectories(dir);
            byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Files.write(dir.resolve(name + ".png"), png);
            Files.write(dir.resolve(name + "-source.xml"),
                driver.getPageSource().getBytes(StandardCharsets.UTF_8));
            System.err.println("[FailureEvidence] saved screenshots/" + name + ".png and page source");
        } catch (IOException e) {
            System.err.println("[FailureEvidence] failed to save evidence: " + e.getMessage());
        }
    }
}
