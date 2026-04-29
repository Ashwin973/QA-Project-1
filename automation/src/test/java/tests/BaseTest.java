package tests;

// ─────────────────────────────────────────────
// BaseTest.java
// Sets up and tears down the browser for ALL tests.
// Every test class will EXTEND this.
// ─────────────────────────────────────────────

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    // ThreadLocal driver for thread-safe parallel execution
    private static ThreadLocal<WebDriver> threadDriver = new ThreadLocal<>();
    
    // Protected driver for backward compatibility with child classes
    protected WebDriver driver;

    // Static getter for the driver (used by TestListener for screenshots)
    public static WebDriver getDriver() {
        return threadDriver.get();
    }

    // ── @BeforeMethod: runs BEFORE each test method ──
    @BeforeMethod
    public void setUp() {
        // WebDriverManager automatically downloads the correct ChromeDriver
        WebDriverManager.chromedriver().setup();

        // ChromeOptions: browser settings
        ChromeOptions options = new ChromeOptions();
        // options.addArguments("--headless"); // uncomment to run without opening browser
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--incognito"); // Nuclear fix: Fresh session with no saved passwords
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--disable-autofill-keyboard-accessor-with-animated-suggestion-view");
        options.addArguments("--disable-blink-features=AutomationControlled"); // Hide automation footprint
        
        // Final suppression of all Autofill/Password services
        java.util.Map<String, Object> prefs = new java.util.HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("autofill.profile_enabled", false);
        prefs.put("autofill.credit_card_enabled", false);
        options.setExperimentalOption("prefs", prefs);
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"}); 

        driver = new ChromeDriver(options);
        driver.manage().timeouts()
              .implicitlyWait(java.time.Duration.ofSeconds(5));
        
        threadDriver.set(driver);
    }

    // ── @AfterMethod: runs AFTER each test method ──
    @AfterMethod
    public void tearDown() {
        if (getDriver() != null) {
            getDriver().quit(); // close the browser
            threadDriver.remove(); // clear threadlocal
        }
    }
}
