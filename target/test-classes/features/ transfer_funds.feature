Feature: Transfer Funds functionality

  Scenario: Navigate to transfer funds page
    Given user is logged into ParaBank
    When user clicks on transfer funds option
    Then transfer funds page should be displayed

  Scenario: Transfer funds between accounts with valid data
    Given user is on transfer funds page
    When user enters valid transfer details
    Then funds should be transferred successfully

  Scenario: Transfer funds with invalid amount
    Given user is on transfer funds page
    When user enters invalid transfer amount
    Then error message should be displayed

  Scenario: Verify success message after fund transfer
    Given user has transferred funds successfully
    Then success confirmation message should be displayed
