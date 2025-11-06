Feature: Login functionality

  Scenario: Successful login with valid credentials
    Given user launches the browser
    When user opens the DemoWebShop website
    And user clicks on the login link
    And user enters "testemail@example.com" and "testpassword"
    And user clicks the login button
    Then user should see the account home page
    

