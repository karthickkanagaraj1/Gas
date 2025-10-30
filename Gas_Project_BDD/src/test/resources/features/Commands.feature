Feature: Commands Module Sanity Checks

  # User story to provide context for the tests.
  As a system administrator
  I want to ensure the  module is accessible and loads basic data
  So that I can quickly verify the system's health and core reporting functions.

#  Background: Navigate to the MDM Page
    Scenario: Verify the complete Commands module workflow from Meter-Create to Meter-On Demand page
    Given I am logged in with valid credentials
    When I click on the mdm link
    Then I should see the mdm page

  Scenario: 31. Sucessfully Navigate to the  Meter-Create page
    When I click on the Command tab
    And I click on the Create sub tab
    Then I should see the Create page
    And I click on the view  Button
    Then I should see the Create page

  Scenario: 32. Sucessfully Navigate to the  Meter-Approve page
    Given I am on the Create page
    When I click on the Command tab
    And I click on the Approve sub tab
    Then I should see the Approve page
#    When I click on the view Button
    Then I should see the Approve page

  Scenario: 33. Sucessfully Navigate to the  Meter-Status page
    Given I am on the Approve page
    When  I click on the Command tab
    And I click on the Status sub tab
    Then I should see the Status page
#    When I click on the view Button
    Then I should see the Status page

  Scenario: 34. Sucessfully Navigate to the  Meter-On Demand page
    Given I am on the Status page
    When  I click on the Command tab
    And I click on the On Demand sub tab
    Then I should see the On Demand page
#    When I click on the view Button
    Then I should see the On Demand page