package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ProductsPage;
import pages.CheckoutPage;
import utils.BaseTest;

public class CheckoutTest extends BaseTest {

    @Test
    public void checkoutTest() {

        LoginPage lp = new LoginPage(driver);
        lp.login("standard_user", "secret_sauce");

        ProductsPage pp = new ProductsPage(driver);
        pp.addProductToCart();

        CheckoutPage cp = new CheckoutPage(driver);
        cp.completeCheckout();

        Assert.assertTrue(driver.getPageSource().contains("Thank you for your order!"));

    }

}