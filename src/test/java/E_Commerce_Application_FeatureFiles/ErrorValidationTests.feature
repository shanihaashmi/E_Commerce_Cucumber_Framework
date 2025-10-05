@ErrorValidation
Feature: Error Validation for Login Functionality
  I want to validate error messages with invalid input for login functionality
  
Background:
   Given Navigate to Application login page

  Scenario Outline: Validate Error Message for Incorrect Password
    Given Logged in with <emailId> and <password>
    Then Verify <ErrorMsg>

    Examples: 
      | emailId                |  password   | ErrorMsg                     |
      | shanihaashmi@gmail.com |  Test@123   | Incorrect email or password. | 
      | tester123@gmail.com    |  Ashmi@123  | Incorrect email or password. |