Feature: Login functionality of ParaBank

  Scenario: Login with valid username and password
    Given user is on ParaBank login page
    When user enters valid username and password
    Then user should be logged in successfully

  Scenario: Login with invalid username
    Given user is on ParaBank login page
    When user enters invalid username and valid password
    Then error message should be displayed

  Scenario: Login with invalid password
    Given user is on ParaBank login page
    When user enters valid username and invalid password
    Then error message should be displayed

  Scenario: Login with blank credentials
    Given user is on ParaBank login page
    When user clicks login without entering credentials
    Then error message should be displayed

  Scenario: Verify all UI elements on login page
    Given user is on ParaBank login page
    Then username field, password field and login button should be visible

  Scenario: Verify error message for invalid login
    Given user is on ParaBank login page
    When user enters invalid login details
    Then correct error message should be shown
