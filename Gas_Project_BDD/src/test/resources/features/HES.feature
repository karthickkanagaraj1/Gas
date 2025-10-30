Feature: HES Module Sanity Checks

  # User story to provide context for the tests.
  As a system administrator
  I want to ensure the  module is accessible and loads basic data
  So that I can quickly verify the system's health and core reporting functions.

#  Background: Navigate to the HES Page
    Scenario: Verify the complete HES module workflow from HES to Command Status page
    Given I am logged in with valid credentials
    When I click on the hes link
    Then I should see the hes page


  Scenario: 44. Sucessfully Navigate to the Meter info page
    When I click on the HES Meter tab
    And I click on the Meter Info subtab
    Then I should see the Meter Info page
#    And I click on the view Button
#    Then I should see the Meter Info page

    Scenario: 45. Sucessfully Navigate to the Schedule Data page
    Given I am on the Meter Info page
     When I click on the HES Meter tab
     And I click on the Schedule Data tab
    Then I should see the Schedule Data page
#    And I click on the view Button
#    Then I should see the Schedule Data page

    Scenario: 46. Sucessfully Navigate to the On Demand Data page
    Given I am on the Schedule Data page
    When I click on the HES Meter tab
    And I click on the On Demand Data tab
    Then I should see the On Demand Data page
#    And I click on the view Button
#    Then I should see the On Demand Data page

    Scenario: 47. Sucessfully Navigate to the Command Status page
    Given I am on the On Demand Data page
    When I click on the HES Meter tab
    And I click on the Command Status tab
    Then I should see the Command Status page
#      And I click on the view Button
#    Then I should see the Command Status page