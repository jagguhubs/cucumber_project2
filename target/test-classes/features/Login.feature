@tag
Feature: Verify Login Page UI Elements Presence

@tag1
Scenario: Verify login page is successful with valid credentials
Given enter valid username in field
When enter valid password in field
Then Navigation to the home page

@tag2
Scenario: Verify login fails with invalid username
Given enter invalid username in field
When enter valid password in field
Then Error message should be displayed

@tag3
Scenario: Verify login fails with invalid password
Given enter valid username in field
When enter invalid password in field
Then Error message should be displayed
