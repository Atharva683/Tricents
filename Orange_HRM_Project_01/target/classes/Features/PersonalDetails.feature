@PersonalDetails
Feature: Validate Personal Details

Scenario Outline: Validate Personal Details after login
  When User navigates to the website
  And enters <orangeUsername> and <orangePassword>
  Then user is successfully logged in
  When user clicks on MyInfo button
  And user updates personal details from sheet <sheetName> and row <rowNumber>
  Then personal details should be saved successfully

Examples:
  | orangeUsername   | orangePassword   |sheetName        |rowNumber|
  | "Admin"          | "admin123"       |"PersonalDetails"|"1"      |     