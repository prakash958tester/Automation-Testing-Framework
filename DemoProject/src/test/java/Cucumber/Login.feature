Feature: Test Login Features

@Regression
Scenario: Login with Valid Credentials
Given User tries to lauch the browser
When  User tries to open the URL
Then  User tries to Maximize the browser
And User clicks the login button
Then User enter the username
And User enter the password
Then User user clicks the login
And verify user entered into the homepage
Then Take the screenshot
Then Close the browser

@Sanity
Scenario: Login with InValid Credentials
Given User tries to lauch the browser
When  User tries to open the URL
Then  User tries to Maximize the browser
And User clicks the login button
Then User enter the invalidusername
And User enter the invalidpassword
Then User user clicks the login
And verify user should not entered into the homepage
Then Take the screenshot1
Then Close the browser