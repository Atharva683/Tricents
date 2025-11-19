// (removed misplaced methods before package declaration)
package com.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddEmployeePage extends BasePage {
    @FindBy(name = "employeeId")
    private WebElement employeeIdInput;

    public void fillAllEmployeeFields(String firstName, String middleName, String lastName, String employeeId, String username, String password, String confirmPassword, boolean enableStatus) {
        type(firstNameInput, firstName);
        type(middleNameInput, middleName);
        type(lastNameInput, lastName);
        if (employeeIdInput != null && employeeId != null) {
            type(employeeIdInput, employeeId);
        }
        click(createLoginDetailsCheckbox);
        type(usernameInput, username);
        type(passwordInput, password);
        type(confirmPasswordInput, confirmPassword);
        if (enableStatus) {
            click(statusEnabledRadio);
        }
        click(saveButton);
    }
    public void goToPimPage() {
        click(pimMenu);
    }
    // PIM menu item
    @FindBy(xpath = "//span[text()='PIM']/parent::a")
    private WebElement pimMenu;

    // Add Employee button
    @FindBy(xpath = "//a[contains(@href, 'pim/addEmployee')]" )
    private WebElement addEmployeeButton;


    // Employee details fields (update locators as per actual HTML)
    @FindBy(name = "firstName") private WebElement firstNameInput;
    @FindBy(name = "middleName") private WebElement middleNameInput;
    @FindBy(name = "lastName") private WebElement lastNameInput;
    @FindBy(xpath = "//button[@type='submit']") private WebElement saveButton;

    // Create Login Details section
    @FindBy(xpath = "//span[text()='Create Login Details']/preceding-sibling::input[@type='checkbox']")
    private WebElement createLoginDetailsCheckbox;

    @FindBy(xpath = "//label[text()='Username']/following::input[1]")
    private WebElement usernameInput;

    @FindBy(xpath = "//label[text()='Password']/following::input[1]")
    private WebElement passwordInput;

    @FindBy(xpath = "//label[text()='Confirm Password']/following::input[1]")
    private WebElement confirmPasswordInput;

    @FindBy(xpath = "//label[text()='Status']/following::span[text()='Enabled']")
    private WebElement statusEnabledRadio;


    public void goToAddEmployeePage() {
        click(addEmployeeButton);
    }

    public void addEmployee(String firstName, String middleName, String lastName) {
        type(firstNameInput, firstName);
        type(middleNameInput, middleName);
        type(lastNameInput, lastName);
        click(saveButton);
    }

    public void addEmployeeWithLogin(String firstName, String middleName, String lastName, String username, String password, String confirmPassword, boolean enableStatus) {
        type(firstNameInput, firstName);
        type(middleNameInput, middleName);
        type(lastNameInput, lastName);
        click(createLoginDetailsCheckbox);
        type(usernameInput, username);
        type(passwordInput, password);
        type(confirmPasswordInput, confirmPassword);
        if (enableStatus) {
            click(statusEnabledRadio);
        }
        click(saveButton);
    }

    public void typeFirstName(String firstName) {
        type(firstNameInput, firstName);
    }

    public void typeMiddleName(String middleName) {
        type(middleNameInput, middleName);
    }

    public void typeLastName(String lastName) {
        type(lastNameInput, lastName);
    }

    public void clickCreateLoginDetailsCheckbox() {
        click(createLoginDetailsCheckbox);
    }

    public void typeUsername(String username) {
        type(usernameInput, username);
    }

    public void typePassword(String password) {
        type(passwordInput, password);
    }

    public void typeConfirmPassword(String confirmPassword) {
        type(confirmPasswordInput, confirmPassword);
    }

    public void enableStatus() {
        click(statusEnabledRadio);
    }
}
