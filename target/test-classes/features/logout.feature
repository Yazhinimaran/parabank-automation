Feature: Logout functionality

  Scenario: Verify logout functionality
    Given user is logged into ParaBank
    When user clicks on logout button
    Then user should be logged out successfully

  Scenario: Verify session termination after logout
    Given user has logged out
    When user tries to access application using back button
    Then user session should be terminated
