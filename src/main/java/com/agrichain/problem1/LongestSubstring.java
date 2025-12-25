package com.agrichain.problem1;

/**
 * Problem 1: Find the length of the longest substring without repeating characters
 * 
 * Given a string, find the length of the longest substring without repeating characters.
 * For example:
 * - "abcabcbb" -> "abc", length is 3
 * - "bbbbb" -> "b", length is 1
 */
public class LongestSubstring {

    /**
     * Finds the length of the longest substring without repeating characters
     * 
     * @param input The input string
     * @return The length of the longest substring without repeating characters
     */
    public int findLongestSubstringLength(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        int maxLength = 0;
        int start = 0;
        // Using array to track character positions (assuming ASCII characters)
        int[] charIndex = new int[128]; // Extended ASCII
        
        // Initialize all positions to -1
        for (int i = 0; i < charIndex.length; i++) {
            charIndex[i] = -1;
        }

        for (int end = 0; end < input.length(); end++) {
            char currentChar = input.charAt(end);
            
            // If character was seen before and is within current window, move start
            if (charIndex[currentChar] >= start) {
                start = charIndex[currentChar] + 1;
            }
            
            // Update character's last seen position
            charIndex[currentChar] = end;
            
            // Calculate current window length and update max
            int currentLength = end - start + 1;
            maxLength = Math.max(maxLength, currentLength);
        }

        return maxLength;
    }

    /**
     * Finds the longest substring without repeating characters
     * 
     * @param input The input string
     * @return The longest substring without repeating characters
     */
    public String findLongestSubstring(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }

        int maxLength = 0;
        int start = 0;
        int bestStart = 0;
        int[] charIndex = new int[128];
        
        for (int i = 0; i < charIndex.length; i++) {
            charIndex[i] = -1;
        }

        for (int end = 0; end < input.length(); end++) {
            char currentChar = input.charAt(end);
            
            if (charIndex[currentChar] >= start) {
                start = charIndex[currentChar] + 1;
            }
            
            charIndex[currentChar] = end;
            
            int currentLength = end - start + 1;
            if (currentLength > maxLength) {
                maxLength = currentLength;
                bestStart = start;
            }
        }

        return input.substring(bestStart, bestStart + maxLength);
    }

    /**
     * Main method for testing
     */
    public static void main(String[] args) {
        LongestSubstring solution = new LongestSubstring();
        
        // Test cases
        String[] testCases = {
            "abcabcbb",
            "bbbbb",
            "pwwkew",
            "",
            "abcdef",
            "aab",
            "dvdf"
        };
        
        System.out.println("Problem 1: Longest Substring Without Repeating Characters");
        System.out.println("=========================================================");
        
        for (String testCase : testCases) {
            int length = solution.findLongestSubstringLength(testCase);
            String substring = solution.findLongestSubstring(testCase);
            System.out.println("Input: \"" + testCase + "\"");
            System.out.println("Longest Substring: \"" + substring + "\"");
            System.out.println("Length: " + length);
            System.out.println("---");
        }
    }
}

