package pages;

// ─────────────────────────────────────────────
// BasePage.java
// Every page class will EXTEND this class.
// It holds common actions: click, type, wait.
// ─────────────────────────────────────────────

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BasePage {

    // driver = the browser controller
    protected WebDriver driver;

    // wait = smart wait (waits up to 10 sec for element to appear)
    protected WebDriverWait wait;

    // Constructor: called when you create a new page object
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ── Helper: Click a button or link ──
    protected void click(By locator) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
        } catch (Exception e) {
            // Fallback: Click via JavaScript if normal click is blocked (useful for popups/overlays)
            org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(locator));
            js.executeScript("arguments[0].click();", driver.findElement(locator));
        }
    }

    // ── Helper: Type text into a field ──
    protected void type(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        try {
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
            // Retry with JavaScript if normal typing is blocked
            org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
            js.executeScript("arguments[0].value = '';", element);
            element.sendKeys(text);
        }
    }

    // ── Helper: Get text from an element ──
    protected String getText(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }

    // ── Helper: Check if element is visible (with wait) ──
    protected boolean isDisplayed(By locator) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // ── Helper: Get current page URL ──
    protected String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
