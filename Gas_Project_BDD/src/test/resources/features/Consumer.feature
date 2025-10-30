Feature: Consumer Module Sanity Checks

  # User story to provide context for the tests.
  As a system administrator
  I want to ensure the  module is accessible and loads basic data
  So that I can quickly verify the system's health and core reporting functions.

#  Background: Navigate to the MDM Page
  Scenario: Verify the complete Consumer module workflow from MDM to Disconnection-PD Approval page
    Given I am logged in with valid credentials
    When I click on the mdm link
    Then I should see the mdm page

  Scenario: 21. Sucessfully Navigate to the  Consumer page
    When I click on the  Consumer tab
    And I click on the Consumer Information tab
    Then I should see the Consumer Information page
    When I type BP id in the BP id field
    And I click on the Search button
    Then I should see the Consumer Information page

  Scenario: 22. Sucessfully Navigate to the  Consumer onboard page
    Given I am on the Consumer Information page
    When I click on the  Consumer tab
    And I click on the  Consumer onboard tab
    Then I should see the Consumer onboard page
    When  I type consumer BP id in the BP id field
    And I click on the consumer view button
    Then I should see the Consumer onboard page

  Scenario: 23. Sucessfully Navigate to the  Disconnection-Request page
    Given I am on the Consumer onboard page
    When I click on the  Consumer tab
    And I click on the  Disconnection tab
    And I click on the  Disconnection sub tab Request
    Then I should see the Disconnection-Request page
    When I click on the Search button Special
    Then I should see the Disconnection-Request page

  Scenario: 24. Sucessfully Navigate to the  Disconnection-TD Approval page
    Given I am on the Disconnection-Request page
    When I click on the  Consumer tab
    And I click on the  Disconnection tab
    And I click on the  Disconnection sub tab TD Approval
    Then I should see the Disconnection-TD Approval page
    When I type consumer TD BP id in the BP id field
     And I click on the Search button
    Then I should see the Disconnection-TD Approval page

  Scenario: 25. Sucessfully Navigate to the  Disconnection-PD Approval page
    Given I am on the Disconnection-TD Approval page
    When I click on the  Consumer tab
    And I click on the  Disconnection tab
    And I click on the  Disconnection sub tab PD Approval
    Then I should see the Disconnection-PD Approval page
    When I type consumer BP id in the BP id field
    And I click on the Search button
    Then I should see the Disconnection-PD Approval page