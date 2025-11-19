package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

//import com.pages.BasePage;
import org.openqa.selenium.support.FindBy;

public class PersonalDetailsPage extends BasePage {
	
	@FindBy(xpath="/html/body/div/div[1]/div[1]/aside/nav/div[2]/ul/li[6]/a/span") private WebElement myInfoButton;
	

	 @FindBy(name = "firstName") private WebElement firstNameField;
	 @FindBy(name = "middleName") private WebElement middleNameField;
	 @FindBy(name = "lastName") private WebElement lastNameField;

	 @FindBy(xpath = "//form/div[2]/div[1]/div[2]/div/div[2]/input") private WebElement otherIDField;
	 @FindBy(xpath = "//form/div[2]/div[1]/div[1]/div/div[2]/input") private WebElement empIDField;
	 

     @FindBy(xpath = "//form/div[2]/div[2]/div[1]/div/div[2]/input")
     private WebElement licenseNumberField;
     
     @FindBy(xpath="//input[@placeholder= 'yyyy-dd-mm']")
     private WebElement licenseExpField;

	
	public void navigateToMyInfo() {
		click(myInfoButton);
	}
	
	public void enter_personal_details(String firstName, String middleName, String lastName, String empID, String otherID, String licenseNumber, String licenseExp) {
		
		type(firstNameField,firstName);
		
	
		type(middleNameField,middleName);
		
		
		type(lastNameField,lastName);
		
		
		type(empIDField,empID);
		
	
		type(otherIDField,otherID);
		
		
		type(licenseNumberField,licenseNumber);
		
		click(licenseExpField);
		type(licenseExpField, licenseExp);
		
		
	}
}
