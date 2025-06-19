package com.practicetestautomation.tests.exceptions;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.Assertion;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;


public class ExceptionsTests {

    WebDriver driver;
    private Logger logger;
    private Logger file_logger;
    private FileHandler fh;

/// BEFORE //////////////////////////////////////////////////////////////////////////////////////////
    @BeforeMethod(alwaysRun = true)
    @Parameters("browser")
    public void setUp(@Optional("chrome") String browser) throws Exception {
        // Console Logger Setup
        logger = Logger.getLogger(ExceptionsTests.class.getName());
        logger.setLevel(Level.INFO);
        // File Logger Setup
        file_logger = Logger.getLogger(ExceptionsTests.class.getName());
        file_logger.setLevel(Level.INFO);

        // Open File Handle - File Logger Setup
        try {
            fh = new FileHandler("automationlogs.txt");
            file_logger.addHandler(fh);
            SimpleFormatter formatter = new SimpleFormatter();
            fh.setFormatter(formatter);
        } catch (SecurityException se) {
            se.printStackTrace();
        } catch (IOException ie) {
            ie.printStackTrace();
        }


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
                //System.out.println("Invalid browser --> " + browser + " using the default browser instead");
                logger.warning("Invalid browser --> " + browser + " using the default browser instead");
                file_logger.warning("Invalid browser --> " + browser + " using the default browser instead");
                driver = new ChromeDriver();
                break;
        }
        // Implicit Wait Time
        // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://practicetestautomation.com/practice-test-exceptions/");
    }

/// AFTER /////////////////////////////////////////////////////////////////////////////////////////
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        logger.info("Browser is closed");
        file_logger.info("Browser is closed");
        //fh.close();
        driver.quit();
    }



////////// TEST ELEMENT EXCEPTIONS ////////////////////////////////////////////////////////////////////
    //@Parameters({"username", "password", "expectedErrorMessage"})
    @Test(groups = {"debug"})
    public void noSuchElementExceptionTest() {
        file_logger.info(" ********** START - noSuchElementExceptionTest **********");
        // EXPLICIT WAIT
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click Add button
        WebElement addButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div/section/section/div/div[1]/div/button[3]")));
        addButton.click();

        // Wait until condition is met or until the above timeout occurs - see below
        // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement rowTwo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div/section/section/div/div[3]/div/input")));
        file_logger.info("Looking for visibility of row 2 element");

        Assert.assertTrue(rowTwo.isDisplayed());
        file_logger.info(" ********** END - noSuchElementExceptionTest **********");
    }


    @Test(groups = {"debug"})
    public void timeoutExceptionTest() {
        file_logger.info(" ********** START - timeoutExceptionTest **********");
        // EXPLICIT WAIT
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));

        // Click Add button
        WebElement addButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div/section/section/div/div[1]/div/button[3]")));
        addButton.click();

        // Wait for 3 seconds for the second input field to be displayed
        // Verify second input field is displayed
        WebElement rowTwo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div/section/section/div/div[3]/div/input")));
        file_logger.info("Looking for visibility of row 2 element");
        file_logger.info(" ********** END - timeoutExceptionTest **********");
    }


    @Test(groups = {"debug"})
    public void elementNotInteractableExceptionTest() {
        file_logger.info(" ********** START - elementNotInteractableExceptionTest **********");
        // EXPLICIT WAIT
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));

        // Click Add button
        WebElement addButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div/section/section/div/div[1]/div/button[3]")));
        addButton.click();

        // Wait for the second row to load
        // Verify second input field is displayed
        WebElement rowTwo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div/section/section/div/div[3]/div/input")));
        file_logger.info("Looking for Save button... there are multiple on this page so a specific xPath needs to be used");
        // @TODO - Update this comment since it was copied from a different test function.
        // @TODO - DONE

        // Type text into the second input field
        rowTwo.sendKeys("Salad");

        // Push Save button using locator By.name(“Save”) for error or by Xpath for Success
        WebElement saveButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div/div/section/section/div/div[3]/div/button[1]")));
        saveButton.click();

        // Verify text saved, WAIT for confirmation Banner
        WebElement savedBanner = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("confirmation")));
        savedBanner.isDisplayed();
        file_logger.info("Saved Banner Is Displayed");

        // Verify the Banner Message for success
        String actualMessage = savedBanner.getText();
        String expectedMessage = "Row 2 was saved";
        Assert.assertEquals(actualMessage, expectedMessage, "Row 2 was not saved");

        file_logger.info(" ********** END - elementNotInteractableExceptionTest **********");
    }


    @Test(groups = {"debug"})
    public void invalidElementStateExceptionTest() {
        file_logger.info(" ********** START - invalidElementStateExceptionTest **********");

        // EXPLICIT WAIT
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));

        // Select the Edit Button to make the text field interactable
        WebElement editButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div/section/section/div/div[1]/div/button[1]")));
        editButton.click();

        // Clear the input field
        WebElement rowOneInputField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div/section/section/div/div[1]/div/input")));
        rowOneInputField.clear();

        // Type text into the input field
        rowOneInputField.sendKeys("type text into input field");

        // Save input by clicking Row 1 "Save" button
        WebElement saveButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div/div/section/section/div/div[1]/div/button[2]")));
        saveButton.click();

        // Get text from input field Row 1 with getAttribute
        String row1Text = driver.findElement(By.xpath("/html/body/div/div/section/section/div/div[1]/div/input")).getAttribute("value");
        System.out.println("Row 1 Text = " + row1Text);
        Assert.assertEquals(row1Text, "type text into input field");


        // getPageSource() to find string
        if (driver.getPageSource().contains("3-second")) {
            System.out.println("foods is present");
        } else {
            System.out.println("foods is not present");
            throw new AssertionError("foods is not present");
        }

        file_logger.info(" ********** END - invalidElementStateExceptionTest **********");
    }


    //@Parameters({"username", "password", "expectedErrorMessage"})
    @Test(groups = {"debug"})
    public void staleElementReferenceExceptionTest() {
        file_logger.info(" ********** START - staleElementReferenceExceptionTest **********");
        // EXPLICIT WAIT
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Find the instructions text element and print it to the log
        WebElement instructionText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div/section/section/p[2]")));
        String instruction_text = instructionText.getText();
        file_logger.info("Instruction Text before hitting the Add button: " + instruction_text);

        // Push the Add button
        WebElement addButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/div/section/section/div/div[1]/div/button[3]")));
        addButton.click();
        file_logger.info("Pushed the Add Button for Row 1 - Add button");

        // Verify instruction text element is no longer displayed
        // instruction_text = instructionText.getText();
        file_logger.info("Instruction Text AFTER hitting the Add button: " + instruction_text);
        ///  THIS SHOULD FAIL - TEXT SHOULD NOW BE STALE ///

        // This will fail anyway because I am referring to instructionText which is stale -
        // so whether T/F does not matter the reference disappeared after the Add Button was clicked.
        // Assert.assertFalse(instructionText.isDisplayed(), "Instructions Text Is Still Displayed");
        Assert.assertTrue(wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("/html/body/div/div/section/section/div/div[1]/div/button[3]"))),"Instructions text is still visible but should not be");
        file_logger.info(" ********** END - staleElementReferenceExceptionTest **********");
    }



// SLEEP METHOD
    public void sleepTime(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
