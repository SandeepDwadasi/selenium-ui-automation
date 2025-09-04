package com.automation.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Singleton Configuration Manager for handling application properties
 * Thread-safe implementation using double-checked locking pattern
 */
public class ConfigManager {
    private static volatile ConfigManager instance;
    private Properties properties;
    private static final String CONFIG_FILE = "config/application.properties";
    
    private ConfigManager() {
        loadProperties();
    }
    
    /**
     * Get singleton instance of ConfigManager
     * @return ConfigManager instance
     */
    public static ConfigManager getInstance() {
        if (instance == null) {
            synchronized (ConfigManager.class) {
                if (instance == null) {
                    instance = new ConfigManager();
                }
            }
        }
        return instance;
    }
    
    /**
     * Load properties from configuration file
     */
    private void loadProperties() {
        properties = new Properties();
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (inputStream != null) {
                properties.load(inputStream);
            } else {
                throw new RuntimeException("Configuration file not found: " + CONFIG_FILE);
            }
        } catch (IOException e) {
            throw new RuntimeException("Error loading configuration file: " + CONFIG_FILE, e);
        }
    }
    
    /**
     * Get property value with system property override
     * @param key Property key
     * @return Property value
     */
    public String getProperty(String key) {
        return System.getProperty(key, properties.getProperty(key));
    }
    
    /**
     * Get property value with default fallback
     * @param key Property key
     * @param defaultValue Default value if property not found
     * @return Property value or default
     */
    public String getProperty(String key, String defaultValue) {
        return System.getProperty(key, properties.getProperty(key, defaultValue));
    }
    
    /**
     * Get boolean property value
     * @param key Property key
     * @return Boolean value
     */
    public boolean getBooleanProperty(String key) {
        return Boolean.parseBoolean(getProperty(key));
    }
    
    /**
     * Get boolean property value with default
     * @param key Property key
     * @param defaultValue Default boolean value
     * @return Boolean value or default
     */
    public boolean getBooleanProperty(String key, boolean defaultValue) {
        String value = getProperty(key);
        return value != null ? Boolean.parseBoolean(value) : defaultValue;
    }
    
    /**
     * Get integer property value
     * @param key Property key
     * @return Integer value
     */
    public int getIntProperty(String key) {
        return Integer.parseInt(getProperty(key));
    }
    
    /**
     * Get integer property value with default
     * @param key Property key
     * @param defaultValue Default integer value
     * @return Integer value or default
     */
    public int getIntProperty(String key, int defaultValue) {
        String value = getProperty(key);
        return value != null ? Integer.parseInt(value) : defaultValue;
    }
    
    // Common configuration getters
    public String getBrowserName() {
        return getProperty("browser.name", "chrome");
    }
    
    public boolean isHeadless() {
        return getBooleanProperty("browser.headless", false);
    }
    
    public String getBaseUrl() {
        return getProperty("app.base.url", "https://example.com");
    }
    
    public int getImplicitWait() {
        return getIntProperty("wait.implicit", 10);
    }
    
    public int getExplicitWait() {
        return getIntProperty("wait.explicit", 20);
    }
    
    public int getPageLoadTimeout() {
        return getIntProperty("wait.page.load", 30);
    }
    
    public String getEnvironment() {
        return getProperty("test.environment", "dev");
    }
}
