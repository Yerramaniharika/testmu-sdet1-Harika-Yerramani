Feature: Login

  Scenario: Valid login with correct credentials
    Given the user is on the login page
    When the user enters a valid email and password
    And clicks the login button
    Then the user should be redirected to the dashboard

  Scenario: Invalid credentials - wrong password
    Given the user is on the login page
    When the user enters a valid email and an incorrect password
    And clicks the login button
    Then an error banner should display "Invalid credentials"

  Scenario: Forgot password flow
    Given the user is on the login page
    When the user clicks "Forgot Password"
    And enters a registered email
    Then a password reset link should be sent to that email

  Scenario: Session expiry after inactivity
    Given the user is logged in
    When the user is inactive for the configured session timeout period
    Then the user should be logged out and redirected to the login page

  Scenario: Brute-force lockout after 5 failed attempts
    Given the user is on the login page
    When the user enters incorrect credentials 5 times consecutively
    Then the account should be locked
    And an error message should indicate the account is temporarily locked