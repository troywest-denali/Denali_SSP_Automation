package com.practicetestautomation.tests.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.Assert;
import org.testng.annotations.*;


public class LoginTests {

    WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    @Parameters("browser")
    public void setUp(@Optional("chrome") String browser) throws Exception {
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
                System.out.println("Invalid browser --> " + browser + " using the default browser instead");
                driver = new ChromeDriver();
                break;
        }
        driver.get("https://practicetestautomation.com/practice-test-login/");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
    }


    @Parameters({"username", "password", "expectedErrorMessage"})
    @Test(groups = {"positive", "regression"})
    // test method goes here
    public void positiveLoginTests() {

        System.out.println("Positive Login Test Started ");

        // Type username student into Username field
        WebElement usernameInput = driver.findElement(By.id("username"));
        usernameInput.sendKeys("student");
        // FOR ERROR TESTING usernameInput.sendKeys("student12");

        // Type password Password123 into Password field
        WebElement passwordInput = driver.findElement(By.id("password"));
        passwordInput.sendKeys("Password123");

        // Push Submit button
        WebElement submitButton = driver.findElement(By.id("submit"));
        sleepTime(1000);
        submitButton.click();
        sleepTime(1000);

        // Verify new page URL contains practicetestautomation.com/logged-in-successfully/
        // URL: https://practicetestautomation.com/logged-in-successfully/
        String expectedURL = "https://practicetestautomation.com/logged-in-successfully/";
        String actualURL = driver.getCurrentUrl();
        Assert.assertEquals(actualURL, expectedURL);

        // Verify new page contains expected text ('Congratulations' or 'successfully logged in')
        String expectedMessage = "Congratulations student. You successfully logged in!";
        String pageSource = driver.getPageSource();
        Assert.assertTrue(pageSource.contains(expectedMessage));

        // Verify button Log out is displayed on the new page
        WebElement logoutButton = driver.findElement(By.linkText("Log out"));
        // FOR ERROR TESTING WebElement logoutButton = driver.findElement(By.linkText("Log IN"));
        Assert.assertTrue(logoutButton.isDisplayed());
    }


    @Parameters({"username", "password", "expectedErrorMessage"})
    @Test(groups = {"negative", "regression"})
    public void negativeLoginTests(String username, String password, String expectedErrorMessage) {

        System.out.println("UDEMY ***** Incorrect Login Test Started " + username + " " + password);

        // Type username incorrectUser into Username field
        WebElement userNameField = driver.findElement(By.id("username"));
        //userNameField.sendKeys("student_incorrect_name");
        //False Positive Tests Check
        userNameField.sendKeys(username);
        sleepTime(1000);

        // Type password Password123 into Password field
        WebElement passwordField = driver.findElement(By.id("password"));
        passwordField.sendKeys(password);
        sleepTime(1000);

        // Push Submit button
        WebElement loginButton = driver.findElement(By.id("submit"));
        loginButton.click();
        sleepTime(1000);

        // Verify error message is displayed
        WebElement errorMessage = driver.findElement(By.id("error"));
        System.out.println("The actual error message on the page is: " + errorMessage.getText());
        errorMessage.isDisplayed();
        sleepTime(1000);

        // Verify error message text is Your username is invalid!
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
}
