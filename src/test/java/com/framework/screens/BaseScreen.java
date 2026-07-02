package com.framework.screens;

import com.framework.config.ConfigLoader;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Base for all screens. Initialises cross-platform @AndroidFindBy / @iOSXCUITFindBy
 * elements and centralises explicit waits — screens never sleep or poll ad hoc.
 */
public abstract class BaseScreen {

    protected final AppiumDriver driver;
    protected final WebDriverWait wait;

    protected BaseScreen(AppiumDriver driver) {
        this.driver = driver;
        Duration timeout = Duration.ofSeconds(Long.parseLong(ConfigLoader.get("explicit.wait.seconds", "15")));
        this.wait = new WebDriverWait(driver, timeout);
        PageFactory.initElements(new AppiumFieldDecorator(driver, timeout), this);
    }

    protected WebElement visible(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    protected void tap(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    protected void type(WebElement element, String text) {
        WebElement el = visible(element);
        el.clear();
        el.sendKeys(text);
    }

    protected boolean isDisplayed(WebElement element) {
        try {
            return visible(element).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
