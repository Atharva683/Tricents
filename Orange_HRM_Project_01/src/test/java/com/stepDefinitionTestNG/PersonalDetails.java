package com.stepDefinitionTestNG;

import java.util.List;
import java.util.Map;

import com.pages.PersonalDetailsPage;
import com.parameters.ExcelReader;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PersonalDetails {
	
	//Page initialization
	PersonalDetailsPage pd = new PersonalDetailsPage();
	ExcelReader xr = new ExcelReader();
	
	//Navigate to myInfo
	@When("user clicks on MyInfo button")
	public void user_clicks_on_my_info_button() {
		pd.navigateToMyInfo();
		System.out.println("I am on My INfo");
	}
    
	//Filling the Excel Sheet
	@When("user updates personal details from sheet {string} and row {string}")
	public void user_updates_pD(String sheetName, String stringRowNumber ) {
		String filePath = "src/test/resource/ExcelData/Data.xlsx";
		int rowNumber1 = Integer.parseInt(stringRowNumber);
		
		Map<String,String> dataMap = xr.getRowData(filePath, sheetName, rowNumber1);
		
		String firstName = dataMap.get("FirstName");
		String lastName = dataMap.get("LastName");
		String middleName = dataMap.get("MiddleName");
		String empID = dataMap.get("EmpID");
		String otherID = dataMap.get("OtherID");
		String licenseNumber = dataMap.get("DLNumber");
		String licenseExp = dataMap.get("LicenseExpDate");
		
	
		pd.enter_personal_details(firstName,middleName,lastName,empID,otherID,licenseNumber,licenseExp);
		
	}
    
	
	@Then("personal details should be saved successfully")
	public void personal_info_saved() {
		System.out.println("Success");
	}
	
}
	
