# Test Cases for AgriChain Website (Problem 2)

## Overview
This document categorizes all test cases for testing the AgriChain website (`https://agrichain.com`) that takes a string input and displays the longest substring without repeating characters.

---

## Manual Test Cases

### 1. Functional Testing

#### TC-MAN-001: Verify Input Page Loads Correctly
- **Description**: Verify that the input page loads with all UI elements
- **Steps**:
  1. Navigate to `https://agrichain.com/qa/input`
  2. Verify page loads successfully
  3. Verify logo is displayed
  4. Verify "Agrichain" text is visible
  5. Verify "Login" and "Register" links are present
  6. Verify input field is present with placeholder "Enter String Input..."
  7. Verify "Submit" button is present
  8. Verify action buttons (download, upload, add) are visible
- **Expected Result**: All elements are displayed correctly

#### TC-MAN-002: Verify Result Page Loads Correctly
- **Description**: Verify that the result page displays output correctly
- **Steps**:
  1. Navigate to `https://agrichain.com/qa/result`
  2. Verify page loads successfully
  3. Verify logo and "Agrichain" text are displayed
  4. Verify "Login" and "Register" links are present
  5. Verify "Output is:" text is displayed
  6. Verify output value is displayed
  7. Verify "Back to Home" button is present
- **Expected Result**: All elements are displayed correctly

#### TC-MAN-003: Verify Navigation Flow
- **Description**: Verify complete user flow from input to result page
- **Steps**:
  1. Navigate to input page
  2. Enter a valid string (e.g., "abcabcbb")
  3. Click "Submit" button
  4. Verify navigation to result page
  5. Verify output is displayed correctly
  6. Click "Back to Home" button
  7. Verify navigation back to input page
- **Expected Result**: Navigation works correctly in both directions

#### TC-MAN-004: Verify Algorithm Correctness - Basic Cases
- **Description**: Verify the algorithm produces correct output for basic test cases
- **Test Cases**:
  - Input: "abcabcbb" → Expected Output: 3
  - Input: "bbbbb" → Expected Output: 1
  - Input: "pwwkew" → Expected Output: 3
- **Expected Result**: All outputs match expected values

#### TC-MAN-005: Verify Algorithm Correctness - Edge Cases
- **Description**: Verify the algorithm handles edge cases correctly
- **Test Cases**:
  - Input: "" (empty string) → Expected Output: 0
  - Input: "a" (single character) → Expected Output: 1
  - Input: "abcdef" (all unique) → Expected Output: 6
  - Input: "aab" → Expected Output: 2
- **Expected Result**: All edge cases handled correctly

#### TC-MAN-006: Verify Input Field Validation
- **Description**: Verify input field accepts various input types
- **Steps**:
  1. Enter alphanumeric characters
  2. Enter special characters
  3. Enter numbers
  4. Enter very long strings
  5. Enter unicode characters
- **Expected Result**: Input field accepts all valid string inputs

#### TC-MAN-007: Verify UI Responsiveness
- **Description**: Verify UI elements are responsive and clickable
- **Steps**:
  1. Verify all buttons are clickable
  2. Verify input field is focusable and editable
  3. Verify links are clickable
  4. Test on different screen sizes
- **Expected Result**: All interactive elements work correctly

#### TC-MAN-008: Verify Header Navigation Links
- **Description**: Verify Login and Register links functionality
- **Steps**:
  1. Click "Login" link
  2. Verify navigation (if applicable)
  3. Navigate back
  4. Click "Register" link
  5. Verify navigation (if applicable)
- **Expected Result**: Links navigate to appropriate pages

#### TC-MAN-009: Verify Action Buttons Visibility
- **Description**: Verify download, upload, and add buttons are visible
- **Steps**:
  1. Verify download button icon is visible
  2. Verify upload button icon is visible
  3. Verify add button icon is visible
- **Expected Result**: All action buttons are visible (functionality may not be implemented)

#### TC-MAN-010: Verify Output Display Format
- **Description**: Verify output is displayed in correct format
- **Steps**:
  1. Submit various inputs
  2. Verify "Output is:" label is present
  3. Verify output number is displayed clearly
  4. Verify output is numeric
- **Expected Result**: Output format is consistent and clear

---

## Automation Test Cases

### 1. Functional Automation Tests

#### TC-AUTO-001: Verify Input Page Elements Presence
- **Description**: Automate verification of all input page elements
- **Automation Scope**: Verify presence of logo, text, links, input field, buttons
- **Priority**: High

#### TC-AUTO-002: Verify Result Page Elements Presence
- **Description**: Automate verification of all result page elements
- **Automation Scope**: Verify presence of logo, text, links, output display, back button
- **Priority**: High

#### TC-AUTO-003: Verify Complete User Journey
- **Description**: Automate the complete flow from input to result
- **Automation Scope**: 
  - Navigate to input page
  - Enter string input
  - Click submit
  - Verify result page
  - Verify output correctness
  - Navigate back to input page
- **Priority**: High

#### TC-AUTO-004: Verify Algorithm with Multiple Test Cases
- **Description**: Automate algorithm verification with various inputs
- **Automation Scope**: 
  - Test with "abcabcbb" → verify output 3
  - Test with "bbbbb" → verify output 1
  - Test with "pwwkew" → verify output 3
  - Test with empty string → verify output 0
  - Test with "abcdef" → verify output 6
- **Priority**: High

#### TC-AUTO-005: Verify Input Field Functionality
- **Description**: Automate input field interaction tests
- **Automation Scope**: 
  - Verify input field is enabled
  - Verify placeholder text
  - Verify text can be entered
  - Verify text can be cleared
- **Priority**: Medium

#### TC-AUTO-006: Verify Submit Button Functionality
- **Description**: Automate submit button click and navigation
- **Automation Scope**: 
  - Verify button is clickable
  - Verify button triggers navigation
  - Verify navigation happens after click
- **Priority**: High

#### TC-AUTO-007: Verify Back to Home Button
- **Description**: Automate back button functionality
- **Automation Scope**: 
  - Verify button is clickable
  - Verify navigation back to input page
  - Verify URL changes correctly
- **Priority**: High

#### TC-AUTO-008: Verify Page URLs
- **Description**: Automate URL verification
- **Automation Scope**: 
  - Verify input page URL: `https://agrichain.com/qa/input`
  - Verify result page URL: `https://agrichain.com/qa/result`
- **Priority**: Medium

#### TC-AUTO-009: Verify Output Display for Various Inputs
- **Description**: Automate output verification for different input scenarios
- **Automation Scope**: 
  - Test with different string lengths
  - Test with repeating characters
  - Test with unique characters
  - Verify output is always numeric
- **Priority**: High

#### TC-AUTO-010: Verify Page Title and Headers
- **Description**: Automate verification of page metadata
- **Automation Scope**: 
  - Verify page title
  - Verify "Agrichain" header text
  - Verify "Output is:" label text
- **Priority**: Low

---

## Test Case Summary

| Category | Manual | Automation | Total |
|----------|--------|------------|-------|
| Functional | 10 | 10 | 20 |
| **Total** | **10** | **10** | **20** |

---

## Notes
- Manual test cases focus on exploratory testing, UI/UX verification, and complex scenarios
- Automation test cases focus on regression testing, repetitive validations, and core functionality
- All test cases assume locators can be identified from the UI mockups provided

