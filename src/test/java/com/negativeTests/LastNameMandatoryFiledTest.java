package com.negativeTests;

import com.BasePage.BaseClass;
import com.listeners.MyListener;
import com.orangeHRMPages.CandidatePage;
import com.orangeHRMPages.Login_Page;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


@Listeners(MyListener.class)
public class LastNameMandatoryFiledTest
{

    public BaseClass basePage;
    public Login_Page loginPage;
    public CandidatePage candidatePage;

    @BeforeMethod
    public void setUp()
    {
        basePage=new BaseClass();
        basePage.navigateToApplication();
        loginPage=new Login_Page();
        loginPage.login(basePage.properties.getProperty("userName"), basePage.properties.getProperty("password"));
        Assert.assertEquals(loginPage.actualOutput(),loginPage.expectedOutput(),
                "Couldn't navigate to Dashboard page");

    }

    @Test
    public void verifyFirstNameMandatoryFieldValidation()
    {
        candidatePage=new CandidatePage();
        candidatePage.lastNameMandatory(basePage.properties.getProperty("firstName"),
                basePage.properties.getProperty("emailId"));

        Assert.assertTrue(candidatePage.message2.isDisplayed(),
                "Required validation messages are not displayed");
    }

    @AfterMethod
    public void tearDown()
    {
        basePage.quitApplication();
    }

}
