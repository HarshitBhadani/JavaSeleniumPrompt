package com.hrm.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//input[@name='username']")
    private WebElement usernameInput;

    @FindBy(xpath = "//input[@name='password']")
    private WebElement passwordInput;

    @FindBy(xpath = "//button[contains(@class, 'orangehrm-login-button')]")
    private WebElement loginButton;

    @FindBy(xpath = "//p[contains(@class, 'oxd-alert-content-text')]")
    private WebElement errorMessage;

    @FindBy(xpath = "//p[contains(@class, 'orangehrm-login-forgot-header')]")
    private WebElement forgotPasswordLink;

    @FindBy(xpath = "//span[contains(@class, 'oxd-input-field-error-message')]")
    private WebElement requiredErrorMessage;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void login(String user, String pass) {
        try {
            wait.until(ExpectedConditions.visibilityOf(usernameInput)).sendKeys(user);
            passwordInput.sendKeys(pass);
            loginButton.click();
        } catch (Exception e) {
            throw new RuntimeException("Failed to perform login: " + e.getMessage());
        }
    }

    public String getErrorMessage() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(errorMessage)).getText();
        } catch (Exception e) {
            return "Error message not displayed";
        }
    }

    public String getRequiredErrorMessage() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(requiredErrorMessage)).getText();
        } catch (Exception e) {
            return "Required message not displayed";
        }
    }

    public void clickForgotPassword() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(forgotPasswordLink)).click();
        } catch (Exception e) {
            throw new RuntimeException("Failed to click Forgot Password: " + e.getMessage());
        }
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}
