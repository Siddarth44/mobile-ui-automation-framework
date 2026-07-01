Feature: Logout

  @smoke
  Scenario: Successful Logout

    Given the user is logged into the application
    When the user logs out
    Then the login page should be displayed