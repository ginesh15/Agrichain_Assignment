package com.agrichain.problem2.tests;

import com.agrichain.problem2.base.BaseTest;
import com.agrichain.problem2.pages.InputPage;
import com.agrichain.problem2.utils.BrowserManager;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test Class: TC-AUTO-001 - Verify Input Page Elements Presence
 * This test automates verification of all input page elements
 */
public class InputPageTest extends BaseTest {

    @Test(priority = 1, description = "Verify Input Page Elements Presence")
    public void testInputPageElementsPresence() {
        InputPage inputPage = new InputPage(BrowserManager.getDriver());
        
        // Navigate to input page
        inputPage.navigateToInputPage();
        
        // Verify all elements are displayed
        Assert.assertTrue(inputPage.isLogoDisplayed(), "Logo should be displayed");
        Assert.assertTrue(inputPage.isAgrichainTextDisplayed(), "Agrichain text should be displayed");
        Assert.assertTrue(inputPage.isLoginLinkDisplayed(), "Login link should be displayed");
        Assert.assertTrue(inputPage.isRegisterLinkDisplayed(), "Register link should be displayed");
        Assert.assertTrue(inputPage.isInputFieldDisplayed(), "Input field should be displayed");
        Assert.assertTrue(inputPage.isSubmitButtonDisplayed(), "Submit button should be displayed");
        
        // Verify input field placeholder
        String placeholder = inputPage.getInputFieldPlaceholder();
        Assert.assertEquals(placeholder, "Enter String Input...", 
            "Input field placeholder should match expected text");
        
        // Verify URL
        String currentUrl = inputPage.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/qa/input"), 
            "URL should contain /qa/input");
    }

    @Test(priority = 2, description = "Verify Input Field Functionality")
    public void testInputFieldFunctionality() {
        InputPage inputPage = new InputPage(BrowserManager.getDriver());
        inputPage.navigateToInputPage();
        
        // Test input field interaction
        String testInput = "abcabcbb";
        inputPage.enterInput(testInput);
        
        String inputValue = inputPage.getInputFieldValue();
        Assert.assertEquals(inputValue, testInput, 
            "Input field should contain entered value");
        
        // Test clearing input
        inputPage.enterInput("");
        String clearedValue = inputPage.getInputFieldValue();
        Assert.assertTrue(clearedValue.isEmpty() || clearedValue == null, 
            "Input field should be clearable");
    }
}

