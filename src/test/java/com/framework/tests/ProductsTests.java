package com.framework.tests;

import com.framework.base.BaseTest;
import com.framework.screens.LoginScreen;
import com.framework.screens.ProductsScreen;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductsTests extends BaseTest {

    @Test(groups = {"smoke", "products"}, description = "Catalogue lists at least one product")
    public void catalogueShowsProducts() {
        ProductsScreen products = new LoginScreen(driver()).loginAs("standard_user", "secret_sauce");
        Assert.assertTrue(products.visibleProductCount() > 0,
            "At least one product should be visible in the catalogue");
    }
}
