package com.agrichain.problem2.base;

import com.agrichain.problem2.utils.BrowserManager;
import com.agrichain.problem2.utils.ConfigReader;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Base Test Class - Provides setup and teardown for all test classes
 * This class handles browser initialization and cleanup
 */
public class BaseTest {

    @BeforeMethod
    public void setUp() {
        String browser = ConfigReader.getBrowser();
        BrowserManager.initializeDriver(browser);
    }

    @AfterMethod
    public void tearDown() {
        BrowserManager.quitDriver();
    }
}

