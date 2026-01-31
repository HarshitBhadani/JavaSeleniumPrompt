package com.hrm.tests;

import com.hrm.pages.LoginPage;
import com.aventstack.extentreports.MediaEntityBuilder;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test(priority = 1)
    public void testValidLogin() {
        test = extent.createTest("Test Valid Login");
        try {
            logger.info("Starting Valid Login Test");
            test.info("Navigating to LoginPage",
                    MediaEntityBuilder.createScreenCaptureFromPath(captureScreenshot("LoginPage")).build());
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login("Admin", "admin123");

            String expectedTitle = "OrangeHRM";
            Assert.assertEquals(driver.getTitle(), expectedTitle, "Login failed or title mismatch");
            logger.info("Valid Login Test Passed");
            test.pass("Successfully logged in and verified title",
                    MediaEntityBuilder.createScreenCaptureFromPath(captureScreenshot("ValidLoginPass")).build());
        } catch (Exception e) {
            logger.error("Valid Login Test Failed: " + e.getMessage());
            test.fail("Test failed: " + e.getMessage(),
                    MediaEntityBuilder.createScreenCaptureFromPath(captureScreenshot("ValidLoginFail")).build());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 2)
    public void testInvalidLogin() {
        test = extent.createTest("Test Invalid Login");
        try {
            logger.info("Starting Invalid Login Test");
            test.info("Attempting login with invalid credentials",
                    MediaEntityBuilder.createScreenCaptureFromPath(captureScreenshot("InvalidLoginInput")).build());
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login("InvalidUser", "InvalidPass");

            String actualError = loginPage.getErrorMessage();
            Assert.assertEquals(actualError, "Invalid credentials", "Error message mismatch");
            logger.info("Invalid Login Test Passed");
            test.pass("Verified error message for invalid login",
                    MediaEntityBuilder.createScreenCaptureFromPath(captureScreenshot("InvalidLoginPass")).build());
        } catch (Exception e) {
            logger.error("Invalid Login Test Failed: " + e.getMessage());
            test.fail("Test failed: " + e.getMessage(),
                    MediaEntityBuilder.createScreenCaptureFromPath(captureScreenshot("InvalidLoginFail")).build());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 3)
    public void testEmptyCredentials() {
        test = extent.createTest("Test Empty Credentials");
        try {
            logger.info("Starting Empty Credentials Test");
            test.info("Attempting login with empty fields",
                    MediaEntityBuilder.createScreenCaptureFromPath(captureScreenshot("EmptyLoginInput")).build());
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login("", "");

            String actualError = loginPage.getRequiredErrorMessage();
            Assert.assertEquals(actualError, "Required", "Error message mismatch for empty credentials");
            logger.info("Empty Credentials Test Passed");
            test.pass("Verified 'Required' error message for empty credentials",
                    MediaEntityBuilder.createScreenCaptureFromPath(captureScreenshot("EmptyLoginPass")).build());
        } catch (Exception e) {
            logger.error("Empty Credentials Test Failed: " + e.getMessage());
            test.fail("Test failed: " + e.getMessage(),
                    MediaEntityBuilder.createScreenCaptureFromPath(captureScreenshot("EmptyLoginFail")).build());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 4)
    public void testForgotPasswordNavigation() {
        test = extent.createTest("Test Forgot Password Navigation");
        try {
            logger.info("Starting Forgot Password Navigation Test");
            test.info("Clicking on Forgot Password link",
                    MediaEntityBuilder.createScreenCaptureFromPath(captureScreenshot("ForgotPasswordClick")).build());
            LoginPage loginPage = new LoginPage(driver);
            loginPage.clickForgotPassword();

            String currentUrl = driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("requestPasswordResetCode"),
                    "Failed to navigate to forgot password page");
            logger.info("Forgot Password Navigation Test Passed");
            test.pass("Successfully navigated to password reset page",
                    MediaEntityBuilder.createScreenCaptureFromPath(captureScreenshot("ForgotPasswordPass")).build());
        } catch (Exception e) {
            logger.error("Forgot Password Navigation Test Failed: " + e.getMessage());
            test.fail("Test failed: " + e.getMessage(),
                    MediaEntityBuilder.createScreenCaptureFromPath(captureScreenshot("ForgotPasswordFail")).build());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 5)
    public void testCaseSensitivity() {
        test = extent.createTest("Test Case Sensitivity");
        try {
            logger.info("Starting Case Sensitivity Test");
            test.info("Attempting login with uppercase credentials",
                    MediaEntityBuilder.createScreenCaptureFromPath(captureScreenshot("CaseSensitiveInput")).build());
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login("ADMIN", "ADMIN123");

            String actualError = loginPage.getErrorMessage();
            Assert.assertEquals(actualError, "Invalid credentials",
                    "Error message mismatch for case sensitive credentials");
            logger.info("Case Sensitivity Test Passed");
            test.pass("Verified that credentials are case sensitive",
                    MediaEntityBuilder.createScreenCaptureFromPath(captureScreenshot("CaseSensitivePass")).build());
        } catch (Exception e) {
            logger.error("Case Sensitivity Test Failed: " + e.getMessage());
            test.fail("Test failed: " + e.getMessage(),
                    MediaEntityBuilder.createScreenCaptureFromPath(captureScreenshot("CaseSensitiveFail")).build());
            Assert.fail(e.getMessage());
        }
    }
}
