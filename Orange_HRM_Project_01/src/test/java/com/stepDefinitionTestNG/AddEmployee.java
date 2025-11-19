package com.stepDefinitionTestNG;

import com.pages.AddEmployeePage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class AddEmployee {
    AddEmployeePage addEmployeePage = new AddEmployeePage();

    @Then("user fills all employee fields for ichigo")
    public void user_fills_all_employee_fields_for_ichigo() {
        addEmployeePage.fillAllEmployeeFields(
            "ichigo", // firstName
            "isshin", // middleName
            "kurosaki", // lastName
            "337",     // employeeId
            "shinigami101", // username
            "Kurosaki123",  // password
            "Kurosaki123",  // confirmPassword
            true // enableStatus
        );
    }

    @When("user navigates to PIM page")
    public void user_navigates_to_pim_page() throws InterruptedException {
        addEmployeePage.goToPimPage();
        Thread.sleep(2000); // Wait for navigation
    }

    @When("user navigates to Add Employee page")
    public void user_navigates_to_add_employee_page() throws InterruptedException {
        addEmployeePage.goToAddEmployeePage();
        Thread.sleep(2000); // Wait for navigation
    }

    @Then("user adds employee with first name {string}, middle name {string}, last name {string}, username {string}, password {string}, confirm password {string}, status enabled {string}")
    public void user_adds_employee_with_login_details(String firstName, String middleName, String lastName, String username, String password, String confirmPassword, String enabled) {
        boolean enableStatus = enabled.equalsIgnoreCase("true") || enabled.equalsIgnoreCase("yes");
        addEmployeePage.addEmployeeWithLogin(firstName, middleName, lastName, username, password, confirmPassword, enableStatus);
    }

    @Then("user enters first name {string}")
    public void user_enters_first_name(String firstName) {
        addEmployeePage.typeFirstName(firstName);
    }

    @Then("user enters middle name {string}")
    public void user_enters_middle_name(String middleName) {
        addEmployeePage.typeMiddleName(middleName);
    }

    @Then("user enters last name {string}")
    public void user_enters_last_name(String lastName) {
        addEmployeePage.typeLastName(lastName);
    }

    @Then("user clicks create login details checkbox")
    public void user_clicks_create_login_details_checkbox() {
        addEmployeePage.clickCreateLoginDetailsCheckbox();
    }

    @Then("user enters login username {string}")
    public void user_enters_login_username(String username) {
        addEmployeePage.typeUsername(username);
    }

    @Then("user enters login password {string}")
    public void user_enters_login_password(String password) {
        addEmployeePage.typePassword(password);
    }

    @Then("user enters confirm password {string}")
    public void user_enters_confirm_password(String confirmPassword) {
        addEmployeePage.typeConfirmPassword(confirmPassword);
    }

    @Then("user sets status enabled {string}")
    public void user_sets_status_enabled(String enabled) {
        boolean enableStatus = enabled.equalsIgnoreCase("true") || enabled.equalsIgnoreCase("yes");
        if (enableStatus) {
            addEmployeePage.enableStatus();
        }
    }
}
