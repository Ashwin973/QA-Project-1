package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PimPage extends BasePage {

    // ── Locators ──
    private By pimMenu        = By.xpath("//span[text()='PIM']");
    private By addButton      = By.xpath("//button[text()=' Add ']");
    private By firstNameField = By.name("firstName");
    private By middleNameField= By.name("middleName");
    private By lastNameField  = By.name("lastName");
    private By saveButton     = By.xpath("//button[@type='submit']");
    private By successToast   = By.id("oxd-toaster_1");
    private By employeeList   = By.xpath("//a[text()='Employee List']");
    private By personalDetailsHeader = By.xpath("//h6[text()='Personal Details']");

    public PimPage(WebDriver driver) {
        super(driver);
    }

    // ── Actions ──

    public void goToPimModule() {
        click(pimMenu);
    }

    public void clickAddEmployee() {
        click(addButton);
    }

    public void enterEmployeeDetails(String first, String middle, String last) {
        type(firstNameField, first);
        type(middleNameField, middle);
        type(lastNameField, last);
    }

    public void clickSave() {
        click(saveButton);
    }

    public boolean isPersonalDetailsDisplayed() {
        return isDisplayed(personalDetailsHeader);
    }
}
