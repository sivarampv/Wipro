Feature: Login using List

Scenario: Login with list data
  Given user is on login page
  When user enters username and password
    | standard_user |
    | secret_sauce  |
  Then user should be logged in successfully