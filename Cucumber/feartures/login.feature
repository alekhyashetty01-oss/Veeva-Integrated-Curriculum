Feature: User Login

  Scenario: Successful login with valid credentials
    Given the user is on the login page
    When the user enters username "student" and password "Password123"
    And clicks the submit button
    Then the user should see the message "Logged In Successfully"