package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SwagLoginPage extends BasePage {

    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");

    public SwagLoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String username, String password) {
        type(usernameField, username);
        type(passwordField, password);
        click(loginButton);
    }

    public String getErrorMessage() {
        return getText(By.cssSelector("h3[data-test='error']"));
    }
}
