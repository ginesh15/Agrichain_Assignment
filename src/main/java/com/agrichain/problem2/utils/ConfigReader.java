package com.agrichain.problem2.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Configuration Reader - Reads configuration from properties file
 * This class handles reading test configuration and environment settings
 */
public class ConfigReader {

    private static Properties properties;
    private static final String CONFIG_FILE_PATH = "src/main/resources/config.properties";

    static {
        loadProperties();
    }

    /**
     * Load properties from config file
     */
    private static void loadProperties() {
        properties = new Properties();
        try {
            FileInputStream fileInputStream = new FileInputStream(CONFIG_FILE_PATH);
            properties.load(fileInputStream);
            fileInputStream.close();
        } catch (IOException e) {
            // If config file doesn't exist, use default values
            System.out.println("Config file not found, using default values");
            properties = new Properties();
            setDefaultProperties();
        }
    }

    /**
     * Set default properties if config file is not found
     */
    private static void setDefaultProperties() {
        properties.setProperty("browser", "chrome");
        properties.setProperty("base.url", "https://agrichain.com");
        properties.setProperty("input.page.url", "https://agrichain.com/qa/input");
        properties.setProperty("result.page.url", "https://agrichain.com/qa/result");
        properties.setProperty("implicit.wait", "10");
        properties.setProperty("page.load.timeout", "30");
    }

    /**
     * Get property value by key
     * 
     * @param key Property key
     * @return Property value
     */
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    /**
     * Get property value with default
     * 
     * @param key Property key
     * @param defaultValue Default value if key not found
     * @return Property value or default
     */
    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    /**
     * Get browser type from config
     * 
     * @return Browser type
     */
    public static String getBrowser() {
        return getProperty("browser", "chrome");
    }

    /**
     * Get base URL from config
     * 
     * @return Base URL
     */
    public static String getBaseUrl() {
        return getProperty("base.url", "https://agrichain.com");
    }

    /**
     * Get input page URL from config
     * 
     * @return Input page URL
     */
    public static String getInputPageUrl() {
        return getProperty("input.page.url", "https://agrichain.com/qa/input");
    }

    /**
     * Get result page URL from config
     * 
     * @return Result page URL
     */
    public static String getResultPageUrl() {
        return getProperty("result.page.url", "https://agrichain.com/qa/result");
    }
}

