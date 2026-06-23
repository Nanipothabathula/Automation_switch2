Feature: Login Functionality
Scenario: Check user open the link and landed on New User Signup page
Given Navigate to Automationexercise page
When Click on SignUp/Login button
Then New User Signup section should be displayed 
When Enter Username and Password
And Click on Signup button
Then Verify that ENTER ACCOUNT INFORMATION is visible or not 
And Fill the Title, Name, Email, Password, Date of birth Details
And select the checkBox Sign up for our newsletter!
And select the check Box Receive special offers from our partners!
And Fill the Detals  First name, Last name, Company, Address, Address2, Country, State, City, Zipcode, Mobile Number
When  Click Create Account button
Then  Verify that ACCOUNT CREATED! is visible
When  Click Continue button
Then Verify that Logged in as username is visible
When Click Delete Account button
And Verify that ACCOUNT DELETED! is visible and click Continue button

