package com.testautomation.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class SuccessfulLoginPage extends BasePage {

    // SETUP Needed Locators
    private By logoutButtonLocator =  By.linkText("Log out");

    // Class Constructor
    public SuccessfulLoginPage(WebDriver driver) {
        // Get Driver info from teh Base Page C
        super(driver);
    }

    // Verify the presence of the logout button
    // No assertion is made here, just a check for the element
    // then a Boolean is returned to the caller to represent if button is shown or not
    public boolean isLogoutButtonDisplayed() {
        return isDisplayed(logoutButtonLocator);
    }

    public void load() {
        //driver.findElement(logoutButtonLocator).click();
        waitForElement(logoutButtonLocator);
    }
}









