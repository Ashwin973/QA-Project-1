package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SwagCheckoutPage extends BasePage {

    private By checkoutButton = By.id("checkout");
    private By firstNameField = By.id("first-name");
    private By lastNameField = By.id("last-name");
    private By zipCodeField = By.id("postal-code");
    private By continueButton = By.id("continue");
    private By finishButton = By.id("finish");
    private By successMessage = By.className("complete-header");

    public SwagCheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void proceedToCheckout() {
        click(checkoutButton);
    }

    public void enterInfo(String fName, String lName, String zip) {
        type(firstNameField, fName);
        type(lastNameField, lName);
        type(zipCodeField, zip);
        click(continueButton);
    }

    public void finishCheckout() {
        click(finishButton);
    }

    public String getSuccessMessage() {
        return getText(successMessage);
    }
}
