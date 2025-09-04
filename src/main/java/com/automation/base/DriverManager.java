package com.automation.base;

import com.automation.config.ConfigManager;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.safari.SafariDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

/**
 * WebDriver Manager for handling browser instances
 * Uses ThreadLocal for parallel execution support
 */
public class DriverManager {
    private static final Logger logger = LoggerFactory.getLogger(DriverManager.class);
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();
    private static final ConfigManager config = ConfigManager.getInstance();
    
    /**
     * Initialize WebDriver based on configuration
     */
    public static void initializeDriver() {
        initializeDriver(config.getBrowserName());
    }
    
    /**
     * Initialize WebDriver with specific browser
     * @param browserName Browser name (chrome, firefox, edge, safari)
     */
    public static void initializeDriver(String browserName) {
        if (driverThreadLocal.get() != null) {
            logger.warn("Driver already initialized for current thread. Closing existing driver.");
            closeDriver();
        }
        
        WebDriver driver = createDriver(browserName.toLowerCase());
        driverThreadLocal.set(driver);
        
        // Configure timeouts
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(config.getImplicitWait()));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(config.getPageLoadTimeout()));
        
        // Maximize window if not headless
        if (!config.isHeadless()) {
            driver.manage().window().maximize();
        }
        
        logger.info("WebDriver initialized successfully: {}", browserName);
    }
    
    /**
     * Create WebDriver instance based on browser type
     * @param browserName Browser name
     * @return WebDriver instance
     */
    private static WebDriver createDriver(String browserName) {
        WebDriver driver;
        
        switch (browserName) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver(getChromeOptions());
                break;
                
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver(getFirefoxOptions());
                break;
                
            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver(getEdgeOptions());
                break;
                
            case "safari":
                driver = new SafariDriver();
                break;
                
            default:
                logger.error("Unsupported browser: {}. Defaulting to Chrome.", browserName);
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver(getChromeOptions());
        }
        
        return driver;
    }
    
    /**
     * Get Chrome options with common configurations
     * @return ChromeOptions
     */
    private static ChromeOptions getChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        
        if (config.isHeadless()) {
            options.addArguments("--headless");
        }
        
        // Common Chrome arguments for stability
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--start-maximized");
        
        // Performance optimizations
        options.addArguments("--disable-background-timer-throttling");
        options.addArguments("--disable-renderer-backgrounding");
        options.addArguments("--disable-backgrounding-occluded-windows");
        
        return options;
    }
    
    /**
     * Get Firefox options with common configurations
     * @return FirefoxOptions
     */
    private static FirefoxOptions getFirefoxOptions() {
        FirefoxOptions options = new FirefoxOptions();
        
        if (config.isHeadless()) {
            options.addArguments("--headless");
        }
        
        // Common Firefox preferences
        options.addPreference("dom.webnotifications.enabled", false);
        options.addPreference("media.volume_scale", "0.0");
        
        return options;
    }
    
    /**
     * Get Edge options with common configurations
     * @return EdgeOptions
     */
    private static EdgeOptions getEdgeOptions() {
        EdgeOptions options = new EdgeOptions();
        
        if (config.isHeadless()) {
            options.addArguments("--headless");
        }
        
        // Common Edge arguments
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--start-maximized");
        
        return options;
    }
    
    /**
     * Get current WebDriver instance
     * @return WebDriver instance for current thread
     */
    public static WebDriver getDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver == null) {
            throw new IllegalStateException("WebDriver not initialized. Call initializeDriver() first.");
        }
        return driver;
    }
    
    /**
     * Check if driver is initialized
     * @return true if driver is initialized
     */
    public static boolean isDriverInitialized() {
        return driverThreadLocal.get() != null;
    }
    
    /**
     * Close current WebDriver instance
     */
    public static void closeDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver != null) {
            try {
                driver.quit();
                logger.info("WebDriver closed successfully");
            } catch (Exception e) {
                logger.error("Error closing WebDriver: {}", e.getMessage());
            } finally {
                driverThreadLocal.remove();
            }
        }
    }
    
    /**
     * Close all browser windows but keep the driver session
     */
    public static void closeBrowser() {
        WebDriver driver = driverThreadLocal.get();
        if (driver != null) {
            try {
                driver.close();
                logger.info("Browser window closed successfully");
            } catch (Exception e) {
                logger.error("Error closing browser window: {}", e.getMessage());
            }
        }
    }
    
    /**
     * Refresh current page
     */
    public static void refreshPage() {
        getDriver().navigate().refresh();
        logger.info("Page refreshed");
    }
    
    /**
     * Navigate to URL
     * @param url URL to navigate to
     */
    public static void navigateToUrl(String url) {
        getDriver().get(url);
        logger.info("Navigated to URL: {}", url);
    }
    
    /**
     * Get current page title
     * @return Page title
     */
    public static String getPageTitle() {
        return getDriver().getTitle();
    }
    
    /**
     * Get current page URL
     * @return Current URL
     */
    public static String getCurrentUrl() {
        return getDriver().getCurrentUrl();
    }
}
