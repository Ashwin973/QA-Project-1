package pages;

// ─────────────────────────────────────────────
// LoginPage.java
// Represents the Login Page of OrangeHRM.
// Contains all locators and actions for login.
// ─────────────────────────────────────────────

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    // ── Step 1: Define locators (where to find elements on page) ──
    // Right-click element in browser → Inspect → copy selector

    private By usernameField = By.name("username");
    private By passwordField = By.name("password");
    private By loginButton   = By.cssSelector("button[type='submit']");
    private By errorMessage  = By.cssSelector(".oxd-alert-content-text");
    private By fieldValidationError = By.cssSelector(".oxd-input-field-error-message");
    private By pageTitle     = By.cssSelector(".orangehrm-login-title");

    // ── Constructor: pass driver to parent (BasePage) ──
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // ── Step 2: Define actions (what the user does on this page) ──

    // Open the login page
    public void openLoginPage() {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    // Type username
    public void enterUsername(String username) {
        type(usernameField, username);
    }

    // Type password
    public void enterPassword(String password) {
        type(passwordField, password);
    }

    // Click Login button
    public void clickLogin() {
        click(loginButton);
    }

    // Combined method: do full login in one call
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    // Get error message text (for negative test cases)
    public String getErrorMessage() {
        return getText(errorMessage);
    }

    // Get field validation message (e.g., 'Required' text)
    public String getFieldValidationError() {
        return getText(fieldValidationError);
    }

    // Check if login title is visible (page loaded successfully)
    public boolean isLoginPageDisplayed() {
        return isDisplayed(pageTitle);
    }
}
