package com.agrichain.problem2.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Model for Result Page
 * URL: https://agrichain.com/qa/result
 */
public class ResultPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Page Elements - Based on mockup design
    @FindBy(xpath = "//img[contains(@alt,'logo') or contains(@class,'logo')]")
    private WebElement logo;

    @FindBy(xpath = "//*[contains(text(),'Agrichain')]")
    private WebElement agrichainText;

    @FindBy(linkText = "Login")
    private WebElement loginLink;

    @FindBy(linkText = "Register")
    private WebElement registerLink;

    @FindBy(xpath = "//*[contains(text(),'Output is:')]")
    private WebElement outputLabel;

    @FindBy(xpath = "//*[contains(@class,'output') or contains(@id,'output')]//*[contains(@class,'value') or contains(@id,'value')] | //*[contains(text(),'Output is:')]/following-sibling::* | //*[contains(text(),'Output is:')]/parent::*//*[not(contains(text(),'Output is:'))]")
    private WebElement outputValue;

    @FindBy(xpath = "//button[contains(text(),'Back to Home')]")
    private WebElement backToHomeButton;

    public ResultPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // Navigation methods
    public void navigateToResultPage() {
        driver.get("https://agrichain.com/qa/result");
    }

    public InputPage clickBackToHome() {
        backToHomeButton.click();
        return new InputPage(driver);
    }

    // Verification methods
    public boolean isLogoDisplayed() {
        return logo.isDisplayed();
    }

    public boolean isAgrichainTextDisplayed() {
        return agrichainText.isDisplayed();
    }

    public boolean isLoginLinkDisplayed() {
        return loginLink.isDisplayed();
    }

    public boolean isRegisterLinkDisplayed() {
        return registerLink.isDisplayed();
    }

    public boolean isOutputLabelDisplayed() {
        return outputLabel.isDisplayed();
    }

    public boolean isOutputValueDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(outputValue));
            return outputValue.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isBackToHomeButtonDisplayed() {
        return backToHomeButton.isDisplayed();
    }

    public String getOutputValue() {
        try {
            wait.until(ExpectedConditions.visibilityOf(outputValue));
            return outputValue.getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    public int getOutputValueAsInt() {
        try {
            String outputText = getOutputValue();
            // Extract numeric value from text
            String numericValue = outputText.replaceAll("[^0-9]", "");
            return Integer.parseInt(numericValue);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public void waitForPageLoad() {
        wait.until(ExpectedConditions.visibilityOf(outputLabel));
    }
}

