package com.practicetestautomation.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OutlookLoginPage extends BasePage{

    // SETUP Needed Locators
    private By signInLocator = By.id("c-shellmenu_custom_outline_signin_bhvr100_right");
    private By usernameInputLocator = By.id("i0116");
    private By passwordInputLocator = By.id("passwordEntry");
    private By nextButtonLocator = By.id("idSIButton9");
    private By loginButtonLocator = By.xpath("    /html/body/div[1]/div/div/div/div/div[1]/div/div/div/div/form/div[2]/div/div[5]/button\n");
    private By stayLoggedInButtonLocator = By.xpath("/html/body/div/div/div/div/div/div[1]/div/div/div/div/form/div[2]/div/div[5]/button[2]");

    // Class Constructor
    public OutlookLoginPage(WebDriver driver) {
        // Use the WebDriver from the super / base class by calling BasePage constructor
        super(driver);
    }

    // Navigate to Outlook Website from a Logged-out non-saved user (Password may be saved)
    public void visit() {
        super.visit("https://www.microsoft.com/en-us/microsoft-365/outlook/email-and-calendar-software-microsoft-outlook?deeplink=%2fmail%2f0%2f%3fnlp%3d0&sdf=0");
    }

    // Click the Sign-in Link on the Main Page to Log in
    // after verifying element for login is visible
    public void clickSignIn() {
        super.waitForIsDisplayed(signInLocator);
        driver.findElement(signInLocator).click();
    }

    public void typeUsername(String username) {
        super.waitForIsDisplayed(usernameInputLocator);
        driver.findElement(usernameInputLocator).sendKeys(username);
    }

    public void clickNextAfterUsername() {
        super.waitForIsDisplayed(nextButtonLocator);
        driver.findElement(nextButtonLocator).click();
    }

    public void typePassword(String username) {
        super.waitForIsDisplayed(passwordInputLocator);
        driver.findElement(passwordInputLocator).sendKeys(username);
    }

    public void clickLoginButton() {
        super.waitForIsDisplayed(loginButtonLocator);
        driver.findElement(loginButtonLocator).click();
    }

    public void clickStayLoggedInButton() {
        super.waitForIsDisplayed(stayLoggedInButtonLocator);
        driver.findElement(stayLoggedInButtonLocator).click();
    }

    public void verifyLandingPAgeOnLogin() {

    }
}
