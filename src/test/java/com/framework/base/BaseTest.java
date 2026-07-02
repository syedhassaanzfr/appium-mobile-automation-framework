package com.framework.base;

import com.framework.driver.DriverManager;
import io.appium.java_client.AppiumDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

/**
 * Owns the driver lifecycle: fresh session per test method for full isolation.
 * The target platform comes from the suite XML <parameter name="platform">,
 * unless already forced with -Dplatform on the command line.
 */
public abstract class BaseTest {

    @Parameters("platform")
    @BeforeMethod(alwaysRun = true)
    public void startDriver(@Optional String platform) {
        if (platform != null && System.getProperty("platform") == null) {
            System.setProperty("platform", platform);
        }
        DriverManager.start();
    }

    @AfterMethod(alwaysRun = true)
    public void stopDriver() {
        DriverManager.quit();
    }

    protected AppiumDriver driver() {
        return DriverManager.driver();
    }
}
