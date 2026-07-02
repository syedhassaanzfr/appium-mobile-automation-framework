package com.framework.screens;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

/**
 * Login screen — same accessibility IDs on both platforms, so each element
 * is declared once. Prefer accessibility IDs over XPath everywhere.
 */
public class LoginScreen extends BaseScreen {

    @AndroidFindBy(accessibility = "test-Username")
    @iOSXCUITFindBy(accessibility = "test-Username")
    private WebElement usernameField;

    @AndroidFindBy(accessibility = "test-Password")
    @iOSXCUITFindBy(accessibility = "test-Password")
    private WebElement passwordField;

    @AndroidFindBy(accessibility = "test-LOGIN")
    @iOSXCUITFindBy(accessibility = "test-LOGIN")
    private WebElement loginButton;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='test-Error message']//android.widget.TextView")
    @iOSXCUITFindBy(iOSNsPredicate = "name == 'test-Error message'")
    private WebElement errorMessage;

    public LoginScreen(AppiumDriver driver) {
        super(driver);
    }

    public ProductsScreen loginAs(String username, String password) {
        type(usernameField, username);
        type(passwordField, password);
        tap(loginButton);
        return new ProductsScreen(driver);
    }

    public LoginScreen loginExpectingError(String username, String password) {
        type(usernameField, username);
        type(passwordField, password);
        tap(loginButton);
        return this;
    }

    public boolean isLoaded() {
        return isDisplayed(loginButton);
    }

    public String errorText() {
        return visible(errorMessage).getText();
    }
}
