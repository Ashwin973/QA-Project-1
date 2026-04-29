package tests;

// ─────────────────────────────────────────────
// LoginTest.java
// Tests all login scenarios:
//   TC001 - Valid login
//   TC002 - Wrong password
//   TC003 - Empty fields
//   TC004 - Logout works
// ─────────────────────────────────────────────

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    // ── Test Data (credentials for OrangeHRM demo) ──
    private static final String VALID_USER = "Admin";
    private static final String VALID_PASS = "admin123";
    private static final String WRONG_PASS = "wrongpass";

    // ────────────────────────────────────────
    // TC001: Valid Login
    // Steps: Open site → enter correct creds → click login
    // Expected: Dashboard page is shown
    // ────────────────────────────────────────
    @Test(description = "TC001 - Verify successful login with valid credentials")
    public void testValidLogin() {
        // ARRANGE: create page objects
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);

        // ACT: perform actions
        loginPage.openLoginPage();
        loginPage.login(VALID_USER, VALID_PASS);

        // ASSERT: verify the result
        // isDashboardDisplayed now waits up to 10 seconds automatically!
        boolean isLoaded = dashboardPage.isDashboardDisplayed();
        
        Assert.assertTrue(
            isLoaded,
            "Dashboard should be visible after valid login"
        );
        
        Assert.assertTrue(
            dashboardPage.getUrl().contains("dashboard"),
            "URL should contain 'dashboard' after login. Actual: " + dashboardPage.getUrl()
        );
    }

    // ────────────────────────────────────────
    // TC002: Invalid Password
    // Steps: Enter correct username, wrong password
    // Expected: Error message appears
    // ────────────────────────────────────────
    @Test(description = "TC002 - Verify error shown for invalid password")
    public void testInvalidPassword() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.openLoginPage();
        loginPage.login(VALID_USER, WRONG_PASS);

        // Get the error message displayed on screen
        String actualError = loginPage.getErrorMessage();

        Assert.assertTrue(
            actualError.contains("Invalid credentials"),
            "Error message should say 'Invalid credentials'. Got: " + actualError
        );
    }

    // ────────────────────────────────────────
    // TC003: Empty Fields
    // Steps: Click login without entering anything
    // Expected: Validation messages appear
    // ────────────────────────────────────────
    @Test(description = "TC003 - Verify error when fields are empty")
    public void testEmptyFieldsLogin() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.openLoginPage();
        loginPage.clickLogin(); // click login with empty fields

        // Get the 'Required' message that appears below the field
        String error = loginPage.getFieldValidationError();
        Assert.assertFalse(
            error.isEmpty(),
            "An error message should appear when fields are empty"
        );
    }

    // ────────────────────────────────────────
    // TC004: Logout Test
    // Steps: Login → go to dashboard → logout
    // Expected: User is redirected to login page
    // ────────────────────────────────────────
    @Test(description = "TC004 - Verify logout redirects to login page")
    public void testLogout() {
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);

        loginPage.openLoginPage();
        loginPage.login(VALID_USER, VALID_PASS);

        // Confirm we're on the dashboard first
        Assert.assertTrue(dashboardPage.isDashboardDisplayed());

        // Now logout
        dashboardPage.logout();

        // After logout, we should be back on login page
        Assert.assertTrue(
            loginPage.isLoginPageDisplayed(),
            "Login page should appear after logout"
        );
    }
}
