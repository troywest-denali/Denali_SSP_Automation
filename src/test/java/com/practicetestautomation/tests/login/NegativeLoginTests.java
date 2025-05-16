package com.practicetestautomation.tests.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;



public class NegativeLoginTests {

    @Test
    public void incorrectUsernameTest() {
        System.out.println("Incorrect User Name Test Started");
        // Open page
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");

        // Type username incorrectUser into Username field
        WebElement userNameField = driver.findElement(By.id("username"));
        //userNameField.sendKeys("student_incorrect_name");
        //False Positive Tests Check
        userNameField.sendKeys("student FAIL");
        sleepTime(1000);

        // Type password Password123 into Password field
        WebElement passwordField = driver.findElement(By.id("password"));
        passwordField.sendKeys("Password123");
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
        Assert.assertEquals(actualMessage, expectedMessage);

        //String pageSource = driver.getPageSource();
        //String actualMessage = driver.findElement(By.id("message")).getText();
        //Assert.assertTrue(pageSource.contains(expectedMessage));

        sleepTime(1000);

        driver.quit();
    }

    @Test
    public void incorrectPasswordTest() {
        System.out.println("Incorrect Password Test Started");
        // Open page
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");

        // Type username incorrectUser into Username field
        WebElement userNameField = driver.findElement(By.id("username"));
        userNameField.sendKeys("student");
        sleepTime(1000);

        // Type password Password123 into Password field
        WebElement passwordField = driver.findElement(By.id("password"));
        passwordField.sendKeys("PasswordIncorrect");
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
        // Cause Negative Tests to fail - preventing false positives
        String expectedMessage = "Your password is invalid!";
        String actualMessage = errorMessage.getText();
        Assert.assertEquals(actualMessage, expectedMessage);

        System.out.println("Actual Message: " + actualMessage);
        System.out.println("Expected Message: " + expectedMessage);

        driver.quit();

    }


    public void sleepTime(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

/*
REQUIREMENTS
Open page
Type username incorrectUser into Username field
Type password Password123 into Password field
Push Submit button
Verify error message is displayed
Verify error message text is Your username is invalid!

 */




}
