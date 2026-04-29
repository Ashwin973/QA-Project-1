package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.SwagLoginPage;
import pages.SwagInventoryPage;
import pages.SwagCheckoutPage;

public class SwagCheckoutTest extends BaseTest {

    @Test(description = "Verify end-to-end checkout flow on Swag Labs")
    public void testEndToEndCheckout() {
        driver.get("https://www.saucedemo.com/");

        SwagLoginPage loginPage = new SwagLoginPage(driver);
        SwagInventoryPage inventoryPage = new SwagInventoryPage(driver);
        SwagCheckoutPage checkoutPage = new SwagCheckoutPage(driver);

        // 1. Login
        loginPage.login("standard_user", "secret_sauce");

        // 2. Add product to cart
        inventoryPage.addBackpackToCart();
        Assert.assertEquals(inventoryPage.getCartCount(), "1", "Cart count mismatch!");

        // 3. Go to checkout
        inventoryPage.goToCart();
        checkoutPage.proceedToCheckout();

        // 4. Enter Info and Finish
        checkoutPage.enterInfo("QA", "Tester", "12345");
        checkoutPage.finishCheckout();

        // 5. Verify Success
        String message = checkoutPage.getSuccessMessage();
        Assert.assertEquals(message, "Thank you for your order!", "Checkout failed!");
    }
}
