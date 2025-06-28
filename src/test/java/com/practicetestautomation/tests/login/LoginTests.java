package com.practicetestautomation.tests.login;

import com.practicetestautomation.pageobjects.LoginPage;
import com.practicetestautomation.pageobjects.SuccessfulLoginPage;
import com.practicetestautomation.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.*;



public class LoginTests extends BaseTest {


    @Parameters({"username", "password", "expectedErrorMessage"})
    @Test(groups = {"positive", "regression"})
    // test method goes here
    public void positiveLoginTests() {

        logger.info("Positive Login Test Started ");
        file_logger.info("Positive Login Test Started ");
        // LoginPage Class Instantiate an Instance of...
        LoginPage loginPage = new LoginPage(driver);
        loginPage.visit(); // Calls base page
        SuccessfulLoginPage successfulLoginPage = loginPage.executeLogin("student", "Password123");
        successfulLoginPage.load();

        sleepTime(1000);

        // Verify new page URL contains practicetestautomation.com/logged-in-successfully/
        file_logger.info("Verify landing page URL");
        Assert.assertEquals(successfulLoginPage.getCurrentUrl(), "https://practicetestautomation.com/logged-in-successfully/");
        // Verify new page contains expected text ('Congratulations' or 'successfully logged in')
        file_logger.info("Verify presence of successful login message");
        Assert.assertTrue(successfulLoginPage.getPageSource().contains("Congratulations student. You successfully logged in!" ));
        // Verify button Log out is displayed on the new page
        file_logger.info("Verify presence of Logout Button");
        Assert.assertTrue(successfulLoginPage.isLogoutButtonDisplayed());
    }


    @Parameters({"username", "password", "expectedErrorMessage"})
    @Test(groups = {"negative", "regression"})
    public void negativeLoginTests(String username, String password, String expectedErrorMessage) {

        logger.info("Positive Login Test Started ");
        file_logger.info("Positive Login Test Started ");
        // LoginPage Class Instantiate an Instance of...
        LoginPage loginPage = new LoginPage(driver);
        loginPage.visit(); // Calls base page
        loginPage.executeLogin(username, password);

        sleepTime(1000);
        //String em = loginPage.getErrorMessage();
        Assert.assertEquals(loginPage.getErrorMessage(), expectedErrorMessage);
    }


    public void sleepTime(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
