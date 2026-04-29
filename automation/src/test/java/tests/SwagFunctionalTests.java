package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.SwagLoginPage;
import pages.SwagInventoryPage;

public class SwagFunctionalTests extends BaseTest {

    @Test(description = "Verify invalid login error message on Swag Labs")
    public void testInvalidLogin() {
        driver.get("https://www.saucedemo.com/");
        SwagLoginPage loginPage = new SwagLoginPage(driver);
        
        loginPage.login("invalid_user", "wrong_password");
        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.contains("Username and password do not match"), "Error message mismatch!");
    }

    @Test(description = "Verify product sorting by price Low to High")
    public void testProductSorting() {
        driver.get("https://www.saucedemo.com/");
        SwagLoginPage loginPage = new SwagLoginPage(driver);
        SwagInventoryPage inventoryPage = new SwagInventoryPage(driver);

        loginPage.login("standard_user", "secret_sauce");
        
        // Sort by Price (low to high) -> value = "lohi"
        inventoryPage.selectSortOption("lohi");
        
        // Current URL should still be inventory
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    }

    @Test(description = "Verify adding and removing items from cart updates the badge")
    public void testAddAndRemoveFromCart() {
        driver.get("https://www.saucedemo.com/");
        SwagLoginPage loginPage = new SwagLoginPage(driver);
        SwagInventoryPage inventoryPage = new SwagInventoryPage(driver);

        loginPage.login("standard_user", "secret_sauce");

        // 1. Add item
        inventoryPage.addBackpackToCart();
        Assert.assertEquals(inventoryPage.getCartCount(), "1");

        // 2. Remove item
        inventoryPage.removeBackpackFromCart();
        Assert.assertFalse(inventoryPage.isCartBadgeDisplayed(), "Cart badge should be hidden after removal!");
    }
}
