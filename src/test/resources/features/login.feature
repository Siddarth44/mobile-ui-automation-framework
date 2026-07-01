Feature: Login

  @smoke
  Scenario: Invalid Login

    Given the user launches the application
    When the user logs in with username "invalid_user" and password "invalid_password"
    Then an error message should be displayed

  @smoke
  Scenario: Successful Login

    Given the user launches the application
    When the user logs in with username "standard_user" and password "secret_sauce"
    Then the products page should be displayed


