package com.orangeHRMPages;

import com.BasePage.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchPage extends BaseClass
{
    public SearchPage()
    {
        super();
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath="//span[text()='Recruitment']")
    WebElement recruitment;

    @FindBy(xpath="//input[@placeholder='Type for hints...']")
    WebElement candidateName;

    @FindBy(xpath="//button[@type='submit']")
    WebElement searchButton;

    public @FindBy(xpath="//span[text()='(1) Record Found']")
    WebElement result;

    public void searchCandidate(String name)
    {
        clickButton(recruitment);
        writeText(name,candidateName);
        clickButton(searchButton);
    }

}
