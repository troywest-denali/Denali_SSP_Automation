package com.practicetestautomation.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


public class SuccessfulLoginPage {
    private WebDriver driver;
    WebDriverWait wait;
    private By logoutButtonLocator =  By.linkText("Log out");

    // Class Constructor
    public SuccessfulLoginPage(WebDriver driver) {
        // Give the class a WebDriver instance via this constructor
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // No assertions are made in these methods
    // These methods merely examine and return the state of hte Page Objects,
    // the Assertions will be made from the calling methods that exercise this class and its methods

    // return the landing page url after a login attempt
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    // This page source nad be used to check for specific text on the page
    public String getPageSource() {
        return driver.getPageSource();
    }

    // Verify the presence of hte logout button
    // No assertion is made here, just a check for the element
    // then a Boolean is returned to the caller to represent if button os shown or not
    public boolean isLogoutButtonDisplayed() {
        // the 'By' Locator is declared above [By.linkText("Log out");]
        return driver.findElement(logoutButtonLocator).isDisplayed();
    }


}









