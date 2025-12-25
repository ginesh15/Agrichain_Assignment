package com.agrichain.problem2.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

/**
 * Browser Manager - Handles browser initialization and configuration
 * This class manages WebDriver instances and browser setup
 */
public class BrowserManager {

    private static WebDriver driver;
    private static final String DEFAULT_BROWSER = "chrome";

    /**
     * Initialize WebDriver based on browser type
     * 
     * @param browserType Type of browser (chrome, firefox, edge)
     * @return WebDriver instance
     */
    public static WebDriver initializeDriver(String browserType) {
        if (driver != null) {
            return driver;
        }

        String browser = (browserType != null && !browserType.isEmpty()) ? browserType.toLowerCase() : DEFAULT_BROWSER;

        switch (browser) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--start-maximized");
                chromeOptions.addArguments("--disable-notifications");
                driver = new ChromeDriver(chromeOptions);
                break;

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                firefoxOptions.addArguments("--start-maximized");
                driver = new FirefoxDriver(firefoxOptions);
                break;

            case "edge":
                WebDriverManager.edgedriver().setup();
                EdgeOptions edgeOptions = new EdgeOptions();
                edgeOptions.addArguments("--start-maximized");
                driver = new EdgeDriver(edgeOptions);
                break;

            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions defaultOptions = new ChromeOptions();
                defaultOptions.addArguments("--start-maximized");
                driver = new ChromeDriver(defaultOptions);
        }

        // Set implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        return driver;
    }

    /**
     * Initialize WebDriver with default browser (Chrome)
     * 
     * @return WebDriver instance
     */
    public static WebDriver initializeDriver() {
        return initializeDriver(DEFAULT_BROWSER);
    }

    /**
     * Get current WebDriver instance
     * 
     * @return WebDriver instance
     */
    public static WebDriver getDriver() {
        if (driver == null) {
            return initializeDriver();
        }
        return driver;
    }

    /**
     * Quit and close the browser
     */
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    /**
     * Close current browser window
     */
    public static void closeDriver() {
        if (driver != null) {
            driver.close();
        }
    }
}

