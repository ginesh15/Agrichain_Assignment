package com.agrichain.problem1;

import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test cases for Problem 1: Longest Substring Without Repeating Characters
 */
public class LongestSubstringTest {

    private LongestSubstring solution = new LongestSubstring();

    @Test
    public void testExample1() {
        String input = "abcabcbb";
        int expectedLength = 3;
        String expectedSubstring = "abc";
        
        Assert.assertEquals(solution.findLongestSubstringLength(input), expectedLength);
        Assert.assertEquals(solution.findLongestSubstring(input), expectedSubstring);
    }

    @Test
    public void testExample2() {
        String input = "bbbbb";
        int expectedLength = 1;
        String expectedSubstring = "b";
        
        Assert.assertEquals(solution.findLongestSubstringLength(input), expectedLength);
        Assert.assertEquals(solution.findLongestSubstring(input), expectedSubstring);
    }

    @Test
    public void testEmptyString() {
        String input = "";
        int expectedLength = 0;
        String expectedSubstring = "";
        
        Assert.assertEquals(solution.findLongestSubstringLength(input), expectedLength);
        Assert.assertEquals(solution.findLongestSubstring(input), expectedSubstring);
    }

    @Test
    public void testNullString() {
        int expectedLength = 0;
        String expectedSubstring = "";
        
        Assert.assertEquals(solution.findLongestSubstringLength(null), expectedLength);
        Assert.assertEquals(solution.findLongestSubstring(null), expectedSubstring);
    }

    @Test
    public void testAllUniqueCharacters() {
        String input = "abcdef";
        int expectedLength = 6;
        String expectedSubstring = "abcdef";
        
        Assert.assertEquals(solution.findLongestSubstringLength(input), expectedLength);
        Assert.assertEquals(solution.findLongestSubstring(input), expectedSubstring);
    }

    @Test
    public void testSingleCharacter() {
        String input = "a";
        int expectedLength = 1;
        String expectedSubstring = "a";
        
        Assert.assertEquals(solution.findLongestSubstringLength(input), expectedLength);
        Assert.assertEquals(solution.findLongestSubstring(input), expectedSubstring);
    }

    @Test
    public void testComplexCase() {
        String input = "pwwkew";
        int expectedLength = 3;
        
        Assert.assertEquals(solution.findLongestSubstringLength(input), expectedLength);
        // Could be "wke" or "kew"
        String result = solution.findLongestSubstring(input);
        Assert.assertTrue(result.length() == 3);
    }
}

