package com.agrichain.problem2.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page Object Model for Input Page
 * URL: https://agrichain.com/qa/input
 */
public class InputPage {

    private WebDriver driver;

    // Page Elements - Based on mockup design
    @FindBy(xpath = "//img[contains(@alt,'logo') or contains(@class,'logo')]")
    private WebElement logo;

    @FindBy(xpath = "//*[contains(text(),'Agrichain')]")
    private WebElement agrichainText;

    @FindBy(linkText = "Login")
    private WebElement loginLink;

    @FindBy(linkText = "Register")
    private WebElement registerLink;

    @FindBy(xpath = "//input[@placeholder='Enter String Input...']")
    private WebElement inputField;

    @FindBy(xpath = "//button[contains(text(),'Submit')]")
    private WebElement submitButton;

    @FindBy(xpath = "//button[contains(@aria-label,'download') or contains(@title,'download')]")
    private WebElement downloadButton;

    @FindBy(xpath = "//button[contains(@aria-label,'upload') or contains(@title,'upload')]")
    private WebElement uploadButton;

    @FindBy(xpath = "//button[contains(@aria-label,'add') or contains(@title,'add')]")
    private WebElement addButton;

    public InputPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Navigation methods
    public void navigateToInputPage() {
        driver.get("https://agrichain.com/qa/input");
    }

    // Interaction methods
    public void enterInput(String input) {
        inputField.clear();
        inputField.sendKeys(input);
    }

    public void clickSubmit() {
        submitButton.click();
    }

    public void clickLoginLink() {
        loginLink.click();
    }

    public void clickRegisterLink() {
        registerLink.click();
    }

    public void clickDownloadButton() {
        downloadButton.click();
    }

    public void clickUploadButton() {
        uploadButton.click();
    }

    public void clickAddButton() {
        addButton.click();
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

    public boolean isInputFieldDisplayed() {
        return inputField.isDisplayed();
    }

    public boolean isSubmitButtonDisplayed() {
        return submitButton.isDisplayed();
    }

    public String getInputFieldPlaceholder() {
        return inputField.getAttribute("placeholder");
    }

    public String getInputFieldValue() {
        return inputField.getAttribute("value");
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}

