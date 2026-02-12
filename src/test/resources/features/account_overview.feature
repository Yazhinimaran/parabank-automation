Feature: Account Overview functionality

  Scenario: Verify account overview page after login
    Given user is logged into ParaBank
    When user navigates to account overview page
    Then account overview page should be displayed

  Scenario: Verify account details and balances are displayed
    Given user is on account overview page
    Then account details and balances should be visible
