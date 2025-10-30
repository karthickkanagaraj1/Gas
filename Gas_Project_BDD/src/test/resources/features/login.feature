Feature: Login functionality for AGCL project
  As a user of the AGCL website
  I want to be able to log in with Admin account
  so that I can access AGCL website

#  Background:
  Scenario: Verify that the user is on the AGCL login page and functionalities are working
    Given I am on the AGCL login page

  Scenario: 01. Successful login with valid credentials
    Given I have entered a valid username and password
    When I click on the login button
    Then I should be logged in successfully

  Scenario Outline: 02. Unsuccessful login with invalid or empty credentials
    Given I have entered an invalid username "<username>" and password "<password>"
    When I click on the login button
    Then I should see an error message indicating "<error_message>"

    Examples:
      | username     | password         | error_message                  |
      | invaliduser1 | invalidPassword1 | Please enter a valid username. |
      | invaliduser2 | invalidPassword2 | Please enter a valid username. |