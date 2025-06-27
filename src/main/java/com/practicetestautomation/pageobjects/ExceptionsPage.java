package com.practicetestautomation.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ExceptionsPage extends BasePage {

    // SETUP Needed Locators
    private By addButtonLocator = By.xpath("/html/body/div/div/section/section/div/div[1]/div/button[3]");
    private By row2InputField = By.xpath("/html/body/div/div/section/section/div/div[3]/div/input");



    // Class Constructor
    public ExceptionsPage(WebDriver driver) {
        // Use the WebDriver from the super / base class by calling BasePage constructor
        super(driver);
    }

    // Calls Base Class visit method and passes the URL
    public void visit() {
        super.visit("https://practicetestautomation.com/practice-test-exceptions/");
    }

    public void pushAddButton() {
        driver.findElement(addButtonLocator).click();
    }

    public boolean isRow2Displayed() {
        return waitForIsDisplayed(row2InputField);
    }
}
