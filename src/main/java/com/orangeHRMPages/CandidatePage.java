package com.orangeHRMPages;

import com.BasePage.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CandidatePage extends BaseClass
{
    public CandidatePage()
    {
        super();
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath="//span[text()='Recruitment']")
    WebElement recruitment;

    @FindBy(xpath="//button[normalize-space()='Add']")
    WebElement addButton;

    @FindBy(xpath="//input[@name='firstName']")
    WebElement firstName;

    @FindBy(xpath="//input[@name='lastName']")
    WebElement lastName;

    @FindBy(xpath="//input[@placeholder='Type here']")
    WebElement emailId;

    @FindBy(xpath="//button[@type='submit']")
    WebElement saveButton;

    public @FindBy(xpath="//h6[text()='Application Stage']")
    WebElement confirmation;

    public @FindBy(xpath="//span[text()='Required']")
    List<WebElement> requiredMessages;

    public @FindBy(xpath="//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div/div/div[2]/div[1]/span")
    WebElement message1;

    public @FindBy(xpath="//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div/div/div[2]/div[3]/span")
    WebElement message2;

    public @FindBy(xpath="//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[3]/div/div[1]/div/span")
    WebElement message3;


    public void addCandidate(String fName, String lName, String emailID)
    {
        clickButton(recruitment);
        clickButton(addButton);
        writeText(fName,firstName);
        writeText(lName,lastName);
        writeText(emailID,emailId);
        clickButton(saveButton);
    }

    public void mandatoryFieldValidation()
    {
        clickButton(recruitment);
        clickButton(addButton);
        clickButton(saveButton);
    }

    public void firstNameMandatory(String lName, String emailID)
    {
        clickButton(recruitment);
        clickButton(addButton);
        writeText(lName, lastName);
        writeText(emailID, emailId);
        clickButton(saveButton);
    }

    public void lastNameMandatory(String fName, String emailID)
    {
        clickButton(recruitment);
        clickButton(addButton);
        writeText(fName, firstName);
        writeText(emailID, emailId);
        clickButton(saveButton);
    }

    public void emailMandatory(String fName, String lName)
    {
        clickButton(recruitment);
        clickButton(addButton);
        writeText(fName, firstName);
        writeText(lName, lastName);
        clickButton(saveButton);
    }


}
