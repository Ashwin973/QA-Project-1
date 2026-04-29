package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SwagInventoryPage extends BasePage {

    private By backpackAddToCart = By.id("add-to-cart-sauce-labs-backpack");
    private By backpackRemove = By.id("remove-sauce-labs-backpack");
    private By cartIcon = By.className("shopping_cart_link");
    private By cartBadge = By.className("shopping_cart_badge");
    private By sortDropdown = By.className("product_sort_container");

    public SwagInventoryPage(WebDriver driver) {
        super(driver);
    }

    public void addBackpackToCart() {
        click(backpackAddToCart);
    }

    public void removeBackpackFromCart() {
        click(backpackRemove);
    }

    public void goToCart() {
        click(cartIcon);
    }

    public String getCartCount() {
        return getText(cartBadge);
    }

    public boolean isCartBadgeDisplayed() {
        return isDisplayed(cartBadge);
    }

    public void selectSortOption(String sortValue) {
        // Simple click interaction with the dropdown
        click(sortDropdown);
        // Find the specific option by text or value
        By option = By.xpath("//option[@value='" + sortValue + "']");
        click(option);
    }
}
