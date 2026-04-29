package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.DashboardPage;
import pages.PimPage;

public class PimTest extends BaseTest {

    private static final String VALID_USER = "Admin";
    private static final String VALID_PASS = "admin123";

    @Test(description = "TC018 - Verify adding a new employee in PIM module")
    public void testAddEmployee() {
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        PimPage pimPage = new PimPage(driver);

        // 1. Login
        loginPage.openLoginPage();
        loginPage.login(VALID_USER, VALID_PASS);
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Login failed!");

        // 2. Navigate to PIM
        pimPage.goToPimModule();

        // 3. Add Employee
        pimPage.clickAddEmployee();
        pimPage.enterEmployeeDetails("John", "A.", "Doe");
        pimPage.clickSave();

        // 4. Verify Success
        Assert.assertTrue(pimPage.isPersonalDetailsDisplayed(), "Employee registration failed!");
    }
}
