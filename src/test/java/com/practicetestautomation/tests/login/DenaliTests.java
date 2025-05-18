package com.practicetestautomation.tests.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class DenaliTests {

    @Test(groups = {"positive", "regression", "smoke"})
    // test method goes here
    public void testDenaliFeatures() {
        // *** REQUIREMENTS ***
        // Open page
        System.out.println("*** Test denali features started ***");

        ChromeDriver driver = new ChromeDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");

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

        driver.quit();

    }

    public void sleepTime(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }



}
