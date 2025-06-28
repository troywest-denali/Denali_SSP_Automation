package com.practicetestautomation.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ExceptionsPage extends BasePage {

    // SETUP Needed Locators
    private By addButtonLocator = By.xpath("/html/body/div/div/section/section/div/div[1]/div/button[3]");
    private By editButtonLocator = By.id("edit_btn");
    private By row1InputField = By.xpath("/html/body/div/div/section/section/div/div[1]/div/input");
    private By row2InputField = By.xpath("/html/body/div/div/section/section/div/div[3]/div/input");
    private By row1SaveButton = By.xpath("/html/body/div/div/section/section/div/div[1]/div/button[2]");
    private By row2SaveButton = By.xpath("/html/body/div/div/section/section/div/div[3]/div/button[1]");
    private By successMessage = By.id("confirmation");
    private By instructionsLocator = By.id("instructions");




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

    public void pushEditButton() {
        driver.findElement(editButtonLocator).click();
    }

    public boolean isRow2DisplayedAfterWait() {
        return waitForIsDisplayed(row2InputField);
    }

    public void enterFoodInRow1(String name) {
        WebElement row1Input = driver.findElement(row1InputField);
        row1Input.clear();
        row1Input.sendKeys(name);
    }

    public void enterFoodInRow2(String name) {
        driver.findElement(row2InputField).sendKeys(name);
    }

    public void saveRow1() {
        driver.findElement(row1SaveButton).click();
    }

    public void saveRow2() {
        driver.findElement(row2SaveButton).click();
    }

    public String getSuccessMessage() {
        return waitForElement(successMessage).getText();
    }

    public boolean isInstructionsElementHiddenAfterWait() {
        return waitForIsHidden(instructionsLocator);
    }
}

