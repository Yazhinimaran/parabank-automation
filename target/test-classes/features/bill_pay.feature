Feature: Bill Pay functionality

  Scenario: Navigate to bill pay page
    Given user is logged into ParaBank
    When user clicks on bill pay option
    Then bill pay page should be displayed

  Scenario: Pay bill using valid details
    Given user is on bill pay page
    When user enters valid bill payment details
    Then bill payment should be successful

  Scenario: Pay bill using invalid details
    Given user is on bill pay page
    When user enters invalid bill payment details
    Then error message should be displayed

  Scenario: Verify bill payment confirmation message
    Given user has paid the bill
    Then bill payment confirmation message should be shown
