package com.practicetestautomation.tests.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


@Test
public class NegativeLoginTests {

    @Test
    public void incorrectUsernameTest() {
        System.out.println("Incorrect User Name Test Started");
        // Open page
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");

        // Type username incorrectUser into Username field
        WebElement userNameField = driver.findElement(By.id("username"));
        userNameField.sendKeys("student_incorrect_name"); 

        // Type password Password123 into Password field
        // Push Submit button
        // Verify error message is displayed
        // Verify error message text is Your username is invalid!
    }

    @Test
    public void incorrectPasswordTest() {
        System.out.println("Incorrect Password Test Started");
        // Open page
        // Type username incorrectUser into Username field
        // Type password Password123 into Password field
        // Push Submit button
        // Verify error message is displayed
        // Verify error message text is Your username is invalid!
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
