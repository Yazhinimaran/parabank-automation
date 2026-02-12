Feature: User Registration functionality

  Scenario: Navigate to user registration page
    Given user is on ParaBank login page
    When user clicks on register link
    Then registration page should be displayed

  Scenario: Register new user with valid details
    Given user is on registration page
    When user enters all valid registration details
    Then user should be registered successfully

  Scenario: Register user with missing mandatory fields
    Given user is on registration page
    When user submits registration form with missing fields
    Then error message should be displayed

  Scenario: Verify successful registration message
    Given user has submitted valid registration details
    Then successful registration message should be displayed
