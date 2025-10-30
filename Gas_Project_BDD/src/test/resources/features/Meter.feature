Feature: Meter Module Sanity Checks

  # User story to provide context for the tests.
  As a system administrator
  I want to ensure the  module is accessible and loads basic data
  So that I can quickly verify the system's health and core reporting functions.

#  Background: Navigate to the MDM Page
  Scenario: Verify the complete Meter module workflow from MDM to Meter Replacement page
    Given I am logged in with valid credentials
    When I click on the mdm link
    Then I should see the mdm page

  Scenario: 26. Sucessfully Navigate to the  Meter-Asset page
    When I click on the Meter tab
    And I click on the Asset sub tab
    Then I should see the Asset page
    When I type MSN in the MSN field
    And I click on the search Button
    Then I should see the Asset page

  Scenario: 27. Sucessfully Navigate to the  Meter-Register page
    When  I click on the Meter tab
    And I click on the Register sub tab
    Then I should see the Register page


  Scenario: 28. Sucessfully Navigate to the  Meter-View Request page
    When I click on the Meter tab
    And I click on the View Request sub tab
    Then I should see the View Request page
    When I type BP id in the BP ID field
    And I click on the search Button
    Then I should see the View Request page

  Scenario: 29. Sucessfully Navigate to the  Meter-Meter Commission page
    When I click on the Meter tab
    And I click on the Meter Commission sub tab
    Then I should see the Meter Commission page
    When I type BP id in the BP id field
    And I click on the Search button
    And I click on OK button of the Alert popup
    Then I should see the Meter Commission page

  Scenario: 30. Sucessfully Navigate to the  Meter-Meter Replacement page
    When I click on the Meter tab
    And I click on the Meter Replacement sub tab
    Then I should see the Meter Replacement page
    When I type BP id in the BP id field
    And I click on the Search button
    Then I should see the Meter Replacement page