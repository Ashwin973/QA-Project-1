package pages;

// ─────────────────────────────────────────────
// DashboardPage.java
// Represents the Dashboard after login.
// We check this page to confirm login worked.
// ─────────────────────────────────────────────

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {

    // Locator for the Dashboard heading
    private By dashboardHeader = By.cssSelector(".oxd-topbar-header-breadcrumb h6");

    // Locator for the user profile menu (top right)
    private By userDropdown = By.className("oxd-userdropdown-tab");

    // Locator for Logout option (using more flexible text match)
    private By logoutOption = By.xpath("//a[contains(@href, 'logout')]");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    // Confirm the dashboard loaded correctly
    public boolean isDashboardDisplayed() {
        return isDisplayed(dashboardHeader);
    }

    // Get the header text ("Dashboard")
    public String getDashboardTitle() {
        return getText(dashboardHeader);
    }

    // Get current URL to verify redirect happened
    public String getUrl() {
        return getCurrentUrl();
    }

    // Logout action
    public void logout() {
        click(userDropdown);
        click(logoutOption);
    }
}
