@Regression
Feature: Submit Product Orders
  I want to order products
  
Background:
   Given Navigate to Application login page

  Scenario Outline: Add product to cart
    Given Logged in with <emailId> and <password>
    When Add <productName> to cart  
    And Checkout <productName> and Submit the order
    Then verify <productName> and <ConfirmationMsg>

    Examples: 
      | emailId                | password   | productName     |  ConfirmationMsg         |
      | shanihaashmi@gmail.com | Ashmi@123  | ZARA COAT 3     |  THANKYOU FOR THE ORDER. |
      | jeevan12@yopmail.com   | Iamstu@#26 | ADIDAS ORIGINAL |  THANKYOU FOR THE ORDER. |
