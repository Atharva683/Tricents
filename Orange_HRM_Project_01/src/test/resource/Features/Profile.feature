
Scenario: Add a new employee with login details after login
	When User navigates to the website
	And enters "Admin" and "admin123"
	Then user is successfully logged in
	When user navigates to PIM page
	When user navigates to Add Employee page
	Then user adds employee with first name "ichigo", middle name "isshin", last name "kurosaki", username "shinigami101", password "Kurosaki123", confirm password "Kurosaki123", status enabled "true"
@Profile
Feature: OrangeHRM Login Page

Scenario Outline: Valid User Login
When User navigates to the website
And enters <orangeUsername> and <orangePassword>
Then user is successfully logged in

Examples:
|orangeUsername|orangePassword|
|"Admin"|"admin123"|


Scenario Outline: Invalid User Login
When User navigates to the website
And enters <orangeUsername> and <orangePassword>
Then user gets an error message

Examples:
|orangeUsername|orangePassword|
|"Manaswi"|"shamit"|
|"Shamit"|"manaswi"|

