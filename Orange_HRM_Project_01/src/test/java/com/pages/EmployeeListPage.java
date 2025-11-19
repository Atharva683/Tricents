package com.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class EmployeeListPage extends BasePage {
    // PIM/Employee List menu item
    @FindBy(xpath = "//a[contains(@href, 'viewEmployeeList')]")
    private WebElement employeeListMenu;

    // Example search fields (update locators as per actual HTML)
    @FindBy(name = "empName") private WebElement empNameInput;
    @FindBy(name = "empId") private WebElement empIdInput;
    @FindBy(xpath = "//button[@type='submit']") private WebElement searchButton;

    public void goToEmployeeListPage() {
        click(employeeListMenu);
    }

    public void searchEmployee(String empName, String empId) {
        type(empNameInput, empName);
        type(empIdInput, empId);
        click(searchButton);
    }
}
