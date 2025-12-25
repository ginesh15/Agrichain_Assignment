package com.agrichain.problem2.tests;

import com.agrichain.problem2.base.BaseTest;
import com.agrichain.problem2.pages.InputPage;
import com.agrichain.problem2.pages.ResultPage;
import com.agrichain.problem2.utils.BrowserManager;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test Class: TC-AUTO-003 - Verify Complete User Journey
 * This test automates the complete flow from input to result page
 */
public class UserJourneyTest extends BaseTest {

    @Test(priority = 1, description = "Verify Complete User Journey Flow")
    public void testCompleteUserJourney() {
        InputPage inputPage = new InputPage(BrowserManager.getDriver());
        inputPage.navigateToInputPage();
        
        // Verify we're on input page
        String inputUrl = inputPage.getCurrentUrl();
        Assert.assertTrue(inputUrl.contains("/qa/input"), 
            "Should be on input page");
        
        // Enter input and submit
        String testInput = "abcabcbb";
        inputPage.enterInput(testInput);
        inputPage.clickSubmit();
        
        // Verify navigation to result page
        ResultPage resultPage = new ResultPage(BrowserManager.getDriver());
        resultPage.waitForPageLoad();
        
        String resultUrl = resultPage.getCurrentUrl();
        Assert.assertTrue(resultUrl.contains("/qa/result"), 
            "Should be on result page after submit");
        
        // Verify output is displayed
        Assert.assertTrue(resultPage.isOutputValueDisplayed(), 
            "Output value should be displayed");
        
        // Navigate back to input page
        InputPage backToInputPage = resultPage.clickBackToHome();
        
        // Verify we're back on input page
        String backToInputUrl = backToInputPage.getCurrentUrl();
        Assert.assertTrue(backToInputUrl.contains("/qa/input"), 
            "Should be back on input page after clicking Back to Home");
    }
}

