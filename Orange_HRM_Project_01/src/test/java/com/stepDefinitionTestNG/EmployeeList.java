package com.stepDefinitionTestNG;

import com.pages.EmployeeListPage;
import io.cucumber.java.en.Then;

public class EmployeeList {
    EmployeeListPage employeeListPage = new EmployeeListPage();

    @Then("user navigates to employee list page")
    public void user_navigates_to_employee_list_page() throws InterruptedException {
        employeeListPage.goToEmployeeListPage();
        Thread.sleep(2000); // Wait for navigation
    }

    @Then("user searches for employee with name {string} and id {string}")
    public void user_searches_for_employee_with_name_and_id(String empName, String empId) {
        employeeListPage.searchEmployee(empName, empId);
    }
}
