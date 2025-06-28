package com.practicetestautomation.tests.exceptions;

import com.practicetestautomation.pageobjects.ExceptionsPage;
import com.practicetestautomation.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.*;


public class ExceptionsTests extends BaseTest {

////////// TEST ELEMENT EXCEPTIONS ////////////////////////////////////////////////////////////////////
    //@Parameters({"username", "password", "expectedErrorMessage"})
    @Test(groups = {"debug", "regression"})
    public void noSuchElementExceptionTest() {
        file_logger.info(" ********** START - noSuchElementExceptionTest **********");

        ExceptionsPage exceptionsPage = new ExceptionsPage(driver);
        exceptionsPage.visit();
        exceptionsPage.pushAddButton();
        Assert.assertTrue(exceptionsPage.isRow2DisplayedAfterWait(), "Row 2 input field is not displayed");

        file_logger.info(" ********** END - noSuchElementExceptionTest ********** \n");
    }


    @Test(groups = {"debug", "regression"})
    public void timeoutExceptionTest() {
        file_logger.info(" ********** START - timeoutExceptionTest **********");

        ExceptionsPage exceptionsPage = new ExceptionsPage(driver);
        exceptionsPage.visit();
        exceptionsPage.pushAddButton();
        Assert.assertTrue(exceptionsPage.isRow2DisplayedAfterWait(), "Row 2 input field is not displayed");

        file_logger.info(" ********** END - timeoutExceptionTest ********** \n");
    }


    @Test(groups = {"debug", "regression"})
    public void elementNotInteractableExceptionTest() {
        file_logger.info(" ********** START - elementNotInteractableExceptionTest **********");

        ExceptionsPage exceptionsPage = new ExceptionsPage(driver);
        exceptionsPage.visit();
        exceptionsPage.pushAddButton();
        exceptionsPage.isRow2DisplayedAfterWait();
        exceptionsPage.enterFoodInRow2("Mixed Greens");
        exceptionsPage.saveRow2();
        Assert.assertEquals(exceptionsPage.getSuccessMessage(), "Row 2 was saved", "Message is not present");

        file_logger.info(" ********** END - elementNotInteractableExceptionTest ********** \n");
    }


    @Test(groups = {"debug", "regression"})
    public void invalidElementStateExceptionTest() {
        file_logger.info(" ********** START - invalidElementStateExceptionTest **********");

        ExceptionsPage exceptionsPage = new ExceptionsPage(driver);
        exceptionsPage.visit();
        exceptionsPage.pushEditButton();
        exceptionsPage.enterFoodInRow1("Sushi");
        exceptionsPage.saveRow1();
        Assert.assertEquals(exceptionsPage.getSuccessMessage(), "Row 1 was saved", "Message is not expected");

        file_logger.info(" ********** END - invalidElementStateExceptionTest ********** \n");

    }

    @Test(groups = {"debug", "regression"})
    public void staleElementReferenceExceptionTest() {
        file_logger.info(" ********** START - staleElementReferenceExceptionTest **********");

        ExceptionsPage exceptionsPage = new ExceptionsPage(driver);
        exceptionsPage.visit();
        exceptionsPage.pushAddButton();
        Assert.assertTrue(exceptionsPage.isInstructionsElementHiddenAfterWait(), "Instructions text is still displayed");

        file_logger.info(" ********** END - staleElementReferenceExceptionTest ********** \n");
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
