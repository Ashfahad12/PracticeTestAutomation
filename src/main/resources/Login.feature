@Smoke @Functional @Regressional
Feature: Login functionality test for Practice Test Automation
Description: Validating login functions with positive and negative scenarios

Background:
Given open the browser
And go to application page

@Positive @PTA-9
Scenario: Login should be successful with valid credentials
When enter valid username
And enter valid password
And click submit button
Then login should pass and logout button should be visible

@Negative @PTA-10
Scenario: Login should be unsuccessful with invalid credentials
When enter invalid username
And enter invalid password
And click submit button
Then login should fail and invalid username or password message should be displayed

@Negative @PTA-11
Scenario: Login should be unsuccessful with invalid username and valid password
When enter invalid username
And enter valid password
And click submit button
Then login should fail and invalid username or password message should be displayed

@Negative @PTA-12
Scenario: Login should be unsuccessful with valid username and invalid password
When enter valid username
And enter invalid password
And click submit button
Then login should fail and invalid username or password message should be displayed

@Negative @PTA-13
Scenario: Login should be unsuccessful with null credentials
When enter null username
And enter null password
And click submit button
Then login should fail and invalid username or password message should be displayed

@Negative @PTA-14
Scenario: Login should be unsuccessful with null username and valid password
When enter null username
And enter valid password
And click submit button
Then login should fail and invalid username or password message should be displayed

@Negative @PTA-15
Scenario: Login should be unsuccessful with valid username and null password
When enter valid username
And enter null password
And click submit button
Then login should fail and invalid username or password message should be displayed
