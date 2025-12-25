# AgriChain SDET Assignment

This project contains solutions for two problems:
1. **Problem 1**: Algorithm to find the longest substring without repeating characters
2. **Problem 2**: Web automation framework for testing the AgriChain website

---

## Project Structure

```
AgriChain- SDET Assignment/
│
├── pom.xml                                    # Maven configuration file
├── testng.xml                                 # TestNG test suite configuration
├── .gitignore                                 # Git ignore file
├── README.md                                  # This file
├── TEST_CASES.md                              # Test cases documentation
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── agrichain/
│   │   │           │
│   │   │           ├── problem1/              # Problem 1: Algorithm Solution
│   │   │           │   └── LongestSubstring.java
│   │   │           │
│   │   │           └── problem2/              # Problem 2: Web Automation Framework
│   │   │               │
│   │   │               ├── pages/             # Page Object Model Classes
│   │   │               │   ├── InputPage.java
│   │   │               │   └── ResultPage.java
│   │   │               │
│   │   │               └── utils/             # Utility Classes
│   │   │                   ├── BrowserManager.java
│   │   │                   └── ConfigReader.java
│   │   │
│   │   └── resources/
│   │       └── config.properties             # Configuration file
│   │
│   └── test/
│       └── java/
│           └── com/
│               └── agrichain/
│                   │
│                   ├── problem1/              # Problem 1 Tests
│                   │   └── LongestSubstringTest.java
│                   │
│                   └── problem2/              # Problem 2 Tests
│                       │
│                       ├── base/              # Base Test Classes
│                       │   └── BaseTest.java
│                       │
│                       └── tests/             # Test Scenarios
│                           ├── InputPageTest.java
│                           ├── ResultPageTest.java
│                           ├── UserJourneyTest.java
│                           └── AlgorithmVerificationTest.java
```

---

## Framework Structure Explanation

### 1. **Browser Initialization** (`utils/BrowserManager.java`)
- **Purpose**: Manages WebDriver lifecycle and browser configuration
- **Responsibilities**:
  - Initialize WebDriver instances (Chrome, Firefox, Edge)
  - Configure browser options (maximize window, disable notifications)
  - Set timeouts (implicit wait, page load timeout)
  - Provide driver cleanup methods (quit, close)
- **Usage**: Called in `BaseTest` setup/teardown methods

### 2. **Web Elements** (`pages/`)
- **Purpose**: Page Object Model (POM) pattern implementation
- **Structure**:
  - **InputPage.java**: Represents the input page (`/qa/input`)
    - Locators for all UI elements (logo, links, input field, buttons)
    - Methods for interactions (enter input, click submit)
    - Methods for verifications (element presence, values)
  - **ResultPage.java**: Represents the result page (`/qa/result`)
    - Locators for output display elements
    - Methods to retrieve output values
    - Navigation methods (back to home)
- **Benefits**: 
  - Separation of concerns
  - Reusability
  - Maintainability (single point of change for locators)

### 3. **Test Scenarios** (`tests/`)
- **Purpose**: Actual test implementations
- **Test Classes**:
  - **InputPageTest.java**: Tests for input page elements and functionality
  - **ResultPageTest.java**: Tests for result page elements
  - **UserJourneyTest.java**: End-to-end user flow testing
  - **AlgorithmVerificationTest.java**: Validates algorithm correctness with multiple test cases
- **Base Class**: All tests extend `BaseTest` for common setup/teardown

### 4. **Configuration** (`utils/ConfigReader.java` & `config.properties`)
- **Purpose**: Centralized configuration management
- **Features**:
  - Browser selection
  - URL configuration
  - Timeout settings
  - Environment-specific settings
- **Benefits**: Easy to modify without code changes

### 5. **Base Test Class** (`base/BaseTest.java`)
- **Purpose**: Common test setup and teardown
- **Responsibilities**:
  - Initialize browser before each test
  - Clean up browser after each test
  - Provides common test infrastructure

---

## Problem 1: Longest Substring Algorithm

### Implementation
- **Class**: `com.agrichain.problem1.LongestSubstring`
- **Algorithm**: Sliding window technique with character position tracking
- **Time Complexity**: O(n) where n is the length of the string
- **Space Complexity**: O(1) - fixed size array for character tracking

### Methods
1. `findLongestSubstringLength(String input)`: Returns the length of longest substring
2. `findLongestSubstring(String input)`: Returns the actual longest substring

### Test Cases
- Basic cases: "abcabcbb", "bbbbb", "pwwkew"
- Edge cases: empty string, single character, all unique characters
- Complex cases: "dvdf", "aab"

---

## Problem 2: Web Automation Framework

### Test Cases Documentation
See `TEST_CASES.md` for complete list of:
- **10 Manual Test Cases**: For exploratory testing and UI/UX verification
- **10 Automation Test Cases**: For regression testing and repetitive validations

### Automation Framework Features

#### 1. **Page Object Model (POM)**
- Separates page elements and actions from test logic
- Easy to maintain and update locators
- Promotes code reusability

#### 2. **Browser Management**
- Automatic WebDriver setup using WebDriverManager
- Support for multiple browsers (Chrome, Firefox, Edge)
- Configurable browser options

#### 3. **Configuration Management**
- Externalized configuration in properties file
- Easy environment switching
- Centralized URL and timeout management

#### 4. **Test Organization**
- Logical grouping of tests by functionality
- Base test class for common setup
- TestNG for test execution and reporting

---

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- Internet connection (for downloading dependencies and WebDriver binaries)

---

## Setup Instructions

1. **Clone the repository** (or extract the project)

2. **Navigate to project directory**:
   ```bash
   cd "AgriChain- SDET Assignment"
   ```

3. **Build the project**:
   ```bash
   mvn clean install
   ```

4. **Run Problem 1**:
   ```bash
   # Run algorithm directly
   mvn exec:java -Dexec.mainClass="com.agrichain.problem1.LongestSubstring"
   
   # Or run tests
   mvn test -Dtest=LongestSubstringTest
   ```

5. **Run Problem 2 Tests**:
   ```bash
   # Run all tests
   mvn test
   
   # Run specific test class
   mvn test -Dtest=InputPageTest
   mvn test -Dtest=UserJourneyTest
   mvn test -Dtest=AlgorithmVerificationTest
   ```

6. **Run using TestNG**:
   ```bash
   mvn test -DsuiteXmlFile=testng.xml
   ```

---

## Configuration

Edit `src/main/resources/config.properties` to modify:
- Browser type (chrome, firefox, edge)
- Application URLs
- Timeout values

---

## Test Execution

### Running Individual Test Classes
```bash
# Problem 1 Tests
mvn test -Dtest=LongestSubstringTest

# Problem 2 Tests
mvn test -Dtest=InputPageTest
mvn test -Dtest=ResultPageTest
mvn test -Dtest=UserJourneyTest
mvn test -Dtest=AlgorithmVerificationTest
```

### Running All Tests
```bash
mvn test
```

### Running with TestNG Suite
```bash
mvn test -DsuiteXmlFile=testng.xml
```

---

## Framework Design Principles

1. **Separation of Concerns**: 
   - Page objects separate UI from test logic
   - Utilities separate configuration from implementation

2. **Reusability**: 
   - Common methods in base classes
   - Page objects can be reused across multiple tests

3. **Maintainability**: 
   - Single point of change for locators
   - Centralized configuration
   - Clear folder structure

4. **Scalability**: 
   - Easy to add new pages
   - Easy to add new test cases
   - Support for multiple browsers

5. **Best Practices**:
   - Page Object Model pattern
   - Explicit waits for dynamic elements
   - Data-driven testing with TestNG DataProvider
   - Proper exception handling

---

## Notes

- **Locators**: Since there's no actual website, locators are assumed based on the mockup design. In a real scenario, these would be identified using browser developer tools.
- **WebDriver Management**: WebDriverManager automatically downloads and manages browser drivers.
- **Test Data**: Test cases use the algorithm from Problem 1 to verify website output correctness.

---

## Author

Created as part of SDET Assignment

---

## License

This project is created for assignment purposes.

