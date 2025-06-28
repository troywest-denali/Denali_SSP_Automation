package com.practicetestautomation.tests;

import com.practicetestautomation.tests.exceptions.ExceptionsTests;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;



public class BaseTest {

    protected WebDriver driver;
    protected Logger logger;
    protected Logger file_logger;
    protected FileHandler fh;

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
    }

    /// AFTER /////////////////////////////////////////////////////////////////////////////////////////
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        logger.info("Browser is closed");
        file_logger.info("Browser is closed");
        //fh.close();
        driver.quit();
    }
}
