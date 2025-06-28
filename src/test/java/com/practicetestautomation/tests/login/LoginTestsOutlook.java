package com.practicetestautomation.tests.login;

import com.practicetestautomation.pageobjects.OutlookLoginPage;
import com.practicetestautomation.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class LoginTestsOutlook extends BaseTest {

    @Parameters({"username", "password"})
    @Test(groups = {"positive", "regression"})
    // test method goes here
    public void positiveLoginTestsOutlook(String username, String password) {

        // Log beginning of test
        logger.info("Positive Outlook Login Test Started ");
        file_logger.info("Positive Outlook Login Test Started ");

        // Create instance of Outlook Login Class and get WebDrover
        OutlookLoginPage outlookLoginPage = new OutlookLoginPage(driver);

        // Visit the Login Page as a logged out user
        outlookLoginPage.visit(); // Calls base page
        //sleepTime(2000);

        // Click the sign-in option
        outlookLoginPage.clickSignIn();
        //sleepTime(5000);

        // Wait for the Login element to Appear
        outlookLoginPage.typeUsername(username);
        //sleepTime(2000);

        // Click the Next Button to get the password
        outlookLoginPage.clickNextAfterUsername();
        //sleepTime(1000);

        // Type in yur password
        outlookLoginPage.typePassword(password);
        //sleepTime(1000);

        // Click login after username and password re entered
        outlookLoginPage.clickLoginButton();
        //sleepTime(5000);

        // Decide NOT to stay logged in so test can run without auto-password entry
        outlookLoginPage.clickStayLoggedInButton();
        sleepTime(5000);

        // Verify you are on the logged in landing page for Outlook
        logger.info("Verify landing page URL");
        file_logger.info("Verify landing page URL");
        // VERIFY THE LANDING PAGE for total success of test
        Assert.assertEquals(outlookLoginPage.getCurrentUrl(), "https://outlook.live.com/mail/0/");
        logger.info("Landing Page Expected: " + "https://outlook.live.com/mail/0/");
        logger.info("Landing Page Actual: " + outlookLoginPage.getCurrentUrl());
    }


    public void sleepTime(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
