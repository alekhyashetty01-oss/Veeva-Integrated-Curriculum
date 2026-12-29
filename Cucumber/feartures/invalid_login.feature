Feature: Invalid User Login

  Scenario: Login fails with wrong username
    Given user opens the login screen
    When user types wrong username "incorrectUser" and password "Password123"
    Then user should see error message "Your username is invalid!"