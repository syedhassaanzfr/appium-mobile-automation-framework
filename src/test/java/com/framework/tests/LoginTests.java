package com.framework.tests;

import com.framework.base.BaseTest;
import com.framework.screens.LoginScreen;
import com.framework.screens.ProductsScreen;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    private static final String STANDARD_USER = "standard_user";
    private static final String LOCKED_OUT_USER = "locked_out_user";
    private static final String PASSWORD = "secret_sauce";

    @Test(groups = {"smoke", "login"}, description = "Valid user lands on the products screen")
    public void validLoginShowsProducts() {
        ProductsScreen products = new LoginScreen(driver()).loginAs(STANDARD_USER, PASSWORD);
        Assert.assertTrue(products.isLoaded(), "Products screen should be visible after valid login");
    }

    @Test(groups = {"login"}, description = "Wrong password shows an error and stays on login")
    public void invalidPasswordShowsError() {
        LoginScreen login = new LoginScreen(driver())
            .loginExpectingError(STANDARD_USER, "wrong_password");
        Assert.assertTrue(login.errorText().length() > 0, "An error message should be displayed");
        Assert.assertTrue(login.isLoaded(), "User should remain on the login screen");
    }

    @Test(groups = {"login"}, description = "Locked-out user is rejected with an error")
    public void lockedOutUserIsRejected() {
        LoginScreen login = new LoginScreen(driver())
            .loginExpectingError(LOCKED_OUT_USER, PASSWORD);
        Assert.assertTrue(login.errorText().toLowerCase().contains("locked"),
            "Error should mention the account is locked out");
    }
}
