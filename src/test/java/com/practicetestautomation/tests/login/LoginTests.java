package com.practicetestautomation.tests.login;

import com.practicetestautomation.pageobjects.LoginPage;
import com.practicetestautomation.pageobjects.SuccessfulLoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;


public class LoginTests {

    WebDriver driver;
    private Logger logger;
    private Logger file_logger;
    private FileHandler fh;

    @BeforeMethod(alwaysRun = true)
    @Parameters("browser")
    public void setUp(@Optional("chrome") String browser) throws Exception {
        // Console Logger Setup
        logger = Logger.getLogger(LoginTests.class.getName());
        logger.setLevel(Level.INFO);
        // File Logger Setup
        file_logger = Logger.getLogger(LoginTests.class.getName());
        file_logger.setLevel(Level.INFO);

        // Open File Handle - File Logger Setup
        try {
            fh = new FileHandler("automationlogs.txt");
            file_logger.addHandler(fh);
            SimpleFormatter formatter = new SimpleFormatter();
            fh.setFormatter(formatter);
        } catch (SecurityException se) {
            se.printStackTrace();
        } catch (IOException ie) {
            ie.printStackTrace();
        }

        System.out.println("Running tests with browser: " + browser);
        switch(browser.toLowerCase()){
            case "chrome":
                driver = new ChromeDriver();
                break;
            case "firefox":
                driver = new FirefoxDriver();
                break;
            case "safari":
                driver = new SafariDriver();
                break;
            default:
                //System.out.println("Invalid browser --> " + browser + " using the default browser instead");
                logger.warning("Invalid browser --> " + browser + " using the default browser instead");
                file_logger.warning("Invalid browser --> " + browser + " using the default browser instead");
                driver = new ChromeDriver();
                break;
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        logger.info("Browser is closed");
        file_logger.info("Browser is closed");
        fh.close();
        driver.quit();
    }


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

        logger.info("Negative Login Test Started ");
        // System.out.println("UDEMY ***** Incorrect Login Test Started " + username + " " + password);

        // Type username incorrectUser into Username field
        WebElement userNameField = driver.findElement(By.id("username"));
        //userNameField.sendKeys("student_incorrect_name");
        //False Positive Tests Check
        logger.info("Type username");
        userNameField.sendKeys(username);
        sleepTime(1000);

        // Type password Password123 into Password field
        WebElement passwordField = driver.findElement(By.id("password"));
        logger.info("Type password");
        passwordField.sendKeys(password);
        sleepTime(1000);

        // Push Submit button
        WebElement loginButton = driver.findElement(By.id("submit"));
        logger.info("Click Submit Button");
        loginButton.click();
        sleepTime(1000);

        // Verify error message is displayed
        WebElement errorMessage = driver.findElement(By.id("error"));
        logger.info("Verifying Error Message is displayed");
        System.out.println("The actual error message on the page is: " + errorMessage.getText());
        errorMessage.isDisplayed();
        sleepTime(1000);

        // Verify error message text is Your username is invalid!
        logger.info("Verify expected error message on the page is displayed " + expectedErrorMessage);
        String expectedMessage = "Your username is invalid!";
        String actualMessage = errorMessage.getText();
        Assert.assertEquals(actualMessage, expectedErrorMessage);

        //String pageSource = driver.getPageSource();
        //String actualMessage = driver.findElement(By.id("message")).getText();
        //Assert.assertTrue(pageSource.contains(expectedMessage));

        sleepTime(1000);
    }



    public void sleepTime(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }




    @Parameters({"username", "password", "expectedErrorMessage"})
    @Test(groups = {"negative", "regression"})
    public void BACKUPnegativeLoginTests(String username, String password, String expectedErrorMessage) {

        logger.info("Negative Login Test Started ");
        // System.out.println("UDEMY ***** Incorrect Login Test Started " + username + " " + password);

        // Type username incorrectUser into Username field
        WebElement userNameField = driver.findElement(By.id("username"));
        //userNameField.sendKeys("student_incorrect_name");
        //False Positive Tests Check
        logger.info("Type username");
        userNameField.sendKeys(username);
        sleepTime(1000);

        // Type password Password123 into Password field
        WebElement passwordField = driver.findElement(By.id("password"));
        logger.info("Type password");
        passwordField.sendKeys(password);
        sleepTime(1000);

        // Push Submit button
        WebElement loginButton = driver.findElement(By.id("submit"));
        logger.info("Click Submit Button");
        loginButton.click();
        sleepTime(1000);

        // Verify error message is displayed
        WebElement errorMessage = driver.findElement(By.id("error"));
        logger.info("Verifying Error Message is displayed");
        System.out.println("The actual error message on the page is: " + errorMessage.getText());
        errorMessage.isDisplayed();
        sleepTime(1000);

        // Verify error message text is Your username is invalid!
        logger.info("Verify expected error message on the page is displayed " + expectedErrorMessage);
        String expectedMessage = "Your username is invalid!";
        String actualMessage = errorMessage.getText();
        Assert.assertEquals(actualMessage, expectedErrorMessage);

        sleepTime(1000);
    }
}
