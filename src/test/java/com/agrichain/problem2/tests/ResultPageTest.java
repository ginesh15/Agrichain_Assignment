package com.agrichain.problem2.tests;

import com.agrichain.problem2.base.BaseTest;
import com.agrichain.problem2.pages.ResultPage;
import com.agrichain.problem2.utils.BrowserManager;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test Class: TC-AUTO-002 - Verify Result Page Elements Presence
 * This test automates verification of all result page elements
 */
public class ResultPageTest extends BaseTest {

    @Test(priority = 1, description = "Verify Result Page Elements Presence")
    public void testResultPageElementsPresence() {
        ResultPage resultPage = new ResultPage(BrowserManager.getDriver());
        
        // Navigate to result page
        resultPage.navigateToResultPage();
        resultPage.waitForPageLoad();
        
        // Verify all elements are displayed
        Assert.assertTrue(resultPage.isLogoDisplayed(), "Logo should be displayed");
        Assert.assertTrue(resultPage.isAgrichainTextDisplayed(), "Agrichain text should be displayed");
        Assert.assertTrue(resultPage.isLoginLinkDisplayed(), "Login link should be displayed");
        Assert.assertTrue(resultPage.isRegisterLinkDisplayed(), "Register link should be displayed");
        Assert.assertTrue(resultPage.isOutputLabelDisplayed(), "Output label should be displayed");
        Assert.assertTrue(resultPage.isOutputValueDisplayed(), "Output value should be displayed");
        Assert.assertTrue(resultPage.isBackToHomeButtonDisplayed(), "Back to Home button should be displayed");
        
        // Verify URL
        String currentUrl = resultPage.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/qa/result"), 
            "URL should contain /qa/result");
    }
}

