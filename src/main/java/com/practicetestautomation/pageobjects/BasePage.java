package com.practicetestautomation.pageobjects;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    // Class Constructor
    public BasePage(WebDriver driver) {
        // Give the class a WebDriver instance via this constructor
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /// /////////////////////////////////////////////////////////////////////////////////////////////////
    /// No assertions are made in these methods
    /// These methods merely examine and return the state of hte Page Objects,
    /// the Assertions will be made from the calling methods that exercise this class and its methods
    /// /////////////////////////////////////////////////////////////////////////////////////////////////

    // Navigate to the URL passed in to this method
    protected void visit(String url) {
        driver.get(url);
        // Maximize window so that all element can be interacted with
        driver.manage().window().maximize();
    }

    // return the landing page url after a login attempt
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    // This page source nad be used to check for specific text on the page
    public String getPageSource() {
        return driver.getPageSource();
    }

    protected WebElement waitForElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Verify the presence of the Element in question
    // No assertion is made here, just a check for the element
    // then a Boolean is returned to the caller to represent if Element is shown or not
    protected boolean isDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed(); // returns TRUE
        } catch (NoSuchElementException e) {
            return false; // prevents exception from being thrown and program halting, returns FALSE instead
        }
    }

    protected boolean waitForIsDisplayed(By locator) {
        try {
            waitForElement(locator);
            return true;
        }
        catch (TimeoutException e) {
            return false;
        }
    }

    protected boolean waitForIsHidden(By locator) {
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
            return true;
        }
        catch (TimeoutException e) {
            return false;
        }
    }
}
