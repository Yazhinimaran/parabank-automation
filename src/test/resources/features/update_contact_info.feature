Feature: Update Contact Information functionality

  Scenario: Navigate to update contact information page
    Given user is logged into ParaBank
    When user clicks on update contact info option
    Then update contact information page should be displayed

  Scenario: Update contact details with valid data
    Given user is on update contact information page
    When user updates contact details with valid data
    Then contact information should be updated successfully

  Scenario: Update contact details with invalid data
    Given user is on update contact information page
    When user enters invalid contact details
    Then error message should be displayed

  Scenario: Verify updated contact information
    Given user has updated contact details
    Then updated contact information should be visible
