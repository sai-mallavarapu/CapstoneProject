package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    protected static WebDriver driver;
    protected static WebDriverWait wait;
    private static String baseUrl;

    public static void initializeDriver(String url) {
        if (driver == null) {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            baseUrl = url;
        }
    }

    public static WebDriver getDriver() {
        return driver;
    }

    
    public static WebDriverWait getWait() {
        return wait;
    }

    public static String getBaseUrl() {
        return baseUrl;
    }

  
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
            wait = null;
            baseUrl = null;
        }
    }
}