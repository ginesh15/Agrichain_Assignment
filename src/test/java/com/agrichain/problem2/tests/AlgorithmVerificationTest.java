package com.agrichain.problem2.tests;

import com.agrichain.problem2.base.BaseTest;
import com.agrichain.problem2.pages.InputPage;
import com.agrichain.problem2.pages.ResultPage;
import com.agrichain.problem1.LongestSubstring;
import com.agrichain.problem2.utils.BrowserManager;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * Test Class: TC-AUTO-004 - Verify Algorithm with Multiple Test Cases
 * This test automates algorithm verification with various inputs
 * 
 * Note: This test uses the Problem 1 solution to verify the website output
 */
public class AlgorithmVerificationTest extends BaseTest {

    private LongestSubstring longestSubstring = new LongestSubstring();

    @DataProvider(name = "testData")
    public Object[][] getTestData() {
        return new Object[][] {
            {"abcabcbb", 3},
            {"bbbbb", 1},
            {"pwwkew", 3},
            {"abcdef", 6},
            {"aab", 2},
            {"dvdf", 3}
        };
    }

    @Test(priority = 1, dataProvider = "testData", 
          description = "Verify Algorithm Output for Various Inputs")
    public void testAlgorithmVerification(String input, int expectedOutput) {
        InputPage inputPage = new InputPage(BrowserManager.getDriver());
        inputPage.navigateToInputPage();
        
        // Enter input and submit
        inputPage.enterInput(input);
        inputPage.clickSubmit();
        
        // Get result from website
        ResultPage resultPage = new ResultPage(BrowserManager.getDriver());
        resultPage.waitForPageLoad();
        
        int actualOutput = resultPage.getOutputValueAsInt();
        
        // Verify output matches expected
        Assert.assertEquals(actualOutput, expectedOutput, 
            String.format("Output for input '%s' should be %d, but got %d", 
                input, expectedOutput, actualOutput));
        
        // Cross-verify with Problem 1 solution
        int calculatedOutput = longestSubstring.findLongestSubstringLength(input);
        Assert.assertEquals(actualOutput, calculatedOutput, 
            String.format("Website output should match calculated output for input '%s'", input));
    }

    @Test(priority = 2, description = "Verify Algorithm with Empty String")
    public void testAlgorithmWithEmptyString() {
        InputPage inputPage = new InputPage(BrowserManager.getDriver());
        inputPage.navigateToInputPage();
        
        // Enter empty string and submit
        inputPage.enterInput("");
        inputPage.clickSubmit();
        
        // Get result from website
        ResultPage resultPage = new ResultPage(BrowserManager.getDriver());
        resultPage.waitForPageLoad();
        
        int actualOutput = resultPage.getOutputValueAsInt();
        
        // Verify output is 0 for empty string
        Assert.assertEquals(actualOutput, 0, 
            "Output for empty string should be 0");
    }

    @Test(priority = 3, description = "Verify Algorithm with Single Character")
    public void testAlgorithmWithSingleCharacter() {
        InputPage inputPage = new InputPage(BrowserManager.getDriver());
        inputPage.navigateToInputPage();
        
        // Enter single character and submit
        inputPage.enterInput("a");
        inputPage.clickSubmit();
        
        // Get result from website
        ResultPage resultPage = new ResultPage(BrowserManager.getDriver());
        resultPage.waitForPageLoad();
        
        int actualOutput = resultPage.getOutputValueAsInt();
        
        // Verify output is 1 for single character
        Assert.assertEquals(actualOutput, 1, 
            "Output for single character should be 1");
    }
}

