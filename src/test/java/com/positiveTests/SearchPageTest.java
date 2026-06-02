package com.positiveTests;

import com.BasePage.BaseClass;
import com.listeners.MyListener;
import com.orangeHRMPages.Login_Page;
import com.orangeHRMPages.SearchPage;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(MyListener.class)
public class SearchPageTest
{
    public BaseClass basePage;
    public Login_Page loginPage;
    public SearchPage searchPage;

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
    public void verifyAddCandidate()
    {
        searchPage=new SearchPage();
        searchPage.searchCandidate(basePage.properties.getProperty("searchCandidate"));

        Assert.assertTrue(searchPage.result.isDisplayed(),"No Record Found");
    }

    @AfterMethod
    public void tearDown()
    {
        basePage.quitApplication();
    }
}
