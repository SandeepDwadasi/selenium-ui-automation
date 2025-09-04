package com.automation.tests;

import com.automation.base.DriverManager;
import com.automation.config.ConfigManager;
import com.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Simple Login Test to demonstrate framework functionality
 * This test can be run without Maven to showcase the framework
 */
public class SimpleLoginTest {
    
    private LoginPage loginPage;
    private ConfigManager config;
    
    @BeforeMethod
    public void setUp() {
        System.out.println("=== Setting up test ===");
        
        // Initialize configuration
        config = ConfigManager.getInstance();
        
        // Override configuration for demo
        config.setProperty("app.base.url", "https://the-internet.herokuapp.com");
        config.setProperty("browser.name", "chrome");
        config.setProperty("browser.headless", "false");
        
        // Initialize driver
        DriverManager.initializeDriver();
        
        // Initialize page object
        loginPage = new LoginPage();
        
        System.out.println("Test setup completed successfully");
    }
    
    @Test(priority = 1)
    public void testNavigateToLoginPage() {
        System.out.println("=== Test: Navigate to Login Page ===");
        
        try {
            // Navigate to a demo login page
            loginPage.navigateToUrl("https://the-internet.herokuapp.com/login");
            
            // Verify page title
            String pageTitle = loginPage.getPageTitle();
            System.out.println("Page Title: " + pageTitle);
            
            // Verify URL contains login
            String currentUrl = loginPage.getCurrentUrl();
            System.out.println("Current URL: " + currentUrl);
            
            Assert.assertTrue(currentUrl.contains("login"), "URL should contain 'login'");
            System.out.println("✅ Navigation test passed!");
            
        } catch (Exception e) {
            System.err.println("❌ Navigation test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(priority = 2)
    public void testPageElementsPresent() {
        System.out.println("=== Test: Verify Page Elements ===");
        
        try {
            // Navigate to login page
            loginPage.navigateToUrl("https://the-internet.herokuapp.com/login");
            
            // Check if basic elements are present using generic selectors
            boolean usernameFieldExists = loginPage.isElementPresent(org.openqa.selenium.By.id("username"));
            boolean passwordFieldExists = loginPage.isElementPresent(org.openqa.selenium.By.id("password"));
            boolean loginButtonExists = loginPage.isElementPresent(org.openqa.selenium.By.cssSelector("button[type='submit']"));
            
            System.out.println("Username field present: " + usernameFieldExists);
            System.out.println("Password field present: " + passwordFieldExists);
            System.out.println("Login button present: " + loginButtonExists);
            
            Assert.assertTrue(usernameFieldExists, "Username field should be present");
            Assert.assertTrue(passwordFieldExists, "Password field should be present");
            Assert.assertTrue(loginButtonExists, "Login button should be present");
            
            System.out.println("✅ Page elements verification passed!");
            
        } catch (Exception e) {
            System.err.println("❌ Page elements test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(priority = 3)
    public void testBasicInteractions() {
        System.out.println("=== Test: Basic Element Interactions ===");
        
        try {
            // Navigate to login page
            loginPage.navigateToUrl("https://the-internet.herokuapp.com/login");
            
            // Test typing in username field
            loginPage.typeText(org.openqa.selenium.By.id("username"), "testuser");
            System.out.println("✅ Successfully typed in username field");
            
            // Test typing in password field
            loginPage.typeText(org.openqa.selenium.By.id("password"), "testpass");
            System.out.println("✅ Successfully typed in password field");
            
            // Test getting text from username field
            String usernameValue = loginPage.getElementAttribute(org.openqa.selenium.By.id("username"), "value");
            System.out.println("Username field value: " + usernameValue);
            
            Assert.assertEquals(usernameValue, "testuser", "Username field should contain 'testuser'");
            
            System.out.println("✅ Basic interactions test passed!");
            
        } catch (Exception e) {
            System.err.println("❌ Basic interactions test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(priority = 4)
    public void testConfigurationManager() {
        System.out.println("=== Test: Configuration Manager ===");
        
        try {
            // Test singleton pattern
            ConfigManager config1 = ConfigManager.getInstance();
            ConfigManager config2 = ConfigManager.getInstance();
            
            Assert.assertSame(config1, config2, "ConfigManager should be singleton");
            System.out.println("✅ Singleton pattern verified");
            
            // Test property retrieval
            String browserName = config.getBrowserName();
            String baseUrl = config.getBaseUrl();
            int implicitWait = config.getImplicitWait();
            
            System.out.println("Browser Name: " + browserName);
            System.out.println("Base URL: " + baseUrl);
            System.out.println("Implicit Wait: " + implicitWait);
            
            Assert.assertNotNull(browserName, "Browser name should not be null");
            Assert.assertNotNull(baseUrl, "Base URL should not be null");
            Assert.assertTrue(implicitWait > 0, "Implicit wait should be positive");
            
            System.out.println("✅ Configuration Manager test passed!");
            
        } catch (Exception e) {
            System.err.println("❌ Configuration Manager test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(priority = 5)
    public void testDriverManager() {
        System.out.println("=== Test: Driver Manager ===");
        
        try {
            // Test driver initialization check
            boolean isDriverInitialized = DriverManager.isDriverInitialized();
            Assert.assertTrue(isDriverInitialized, "Driver should be initialized");
            System.out.println("✅ Driver initialization verified");
            
            // Test driver info
            String driverInfo = DriverManager.getDriverInfo();
            System.out.println("Driver Info: " + driverInfo);
            Assert.assertNotNull(driverInfo, "Driver info should not be null");
            
            // Test navigation
            DriverManager.getDriver().get("https://www.google.com");
            String currentUrl = DriverManager.getDriver().getCurrentUrl();
            System.out.println("Navigated to: " + currentUrl);
            Assert.assertTrue(currentUrl.contains("google"), "Should navigate to Google");
            
            System.out.println("✅ Driver Manager test passed!");
            
        } catch (Exception e) {
            System.err.println("❌ Driver Manager test failed: " + e.getMessage());
            throw e;
        }
    }
    
    @AfterMethod
    public void tearDown() {
        System.out.println("=== Cleaning up test ===");
        
        try {
            if (DriverManager.isDriverInitialized()) {
                DriverManager.quitDriver();
                System.out.println("Driver quit successfully");
            }
        } catch (Exception e) {
            System.err.println("Error during cleanup: " + e.getMessage());
        }
        
        System.out.println("Test cleanup completed");
        System.out.println("==========================================");
    }
}
