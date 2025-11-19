package com.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.pages.BasePage;

public class ProfilePage extends BasePage{
 @FindBy(name = "username") private WebElement orangeUsername;
 @FindBy(name = "password") private WebElement orangePassword;
 
 @FindBy(className = "orangehrm-login-button") private WebElement loginButton;
 
 //error case
 @FindBy(className = "oxd-alert-content-text") private WebElement loginError;
 
 public void enterDetails(String orangeUserNamePG, String orangePasswordPG) {
	 click(orangeUsername);
	 type(orangeUsername, orangeUserNamePG );
	 
	 click(orangePassword);
	 type(orangePassword,orangePasswordPG);
	 
	 click(loginButton);
 }
 
 public void getErrorMessage() {
	 System.out.println(loginError.getText());
 }
}
