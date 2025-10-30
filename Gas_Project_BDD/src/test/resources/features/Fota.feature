Feature: FOTA Module Sanity Checks

  # User story to provide context for the tests.
  As a system administrator
  I want to ensure the  module is accessible and loads basic data
  So that I can quickly verify the system's health and core reporting functions.

#  Background: Navigate to the MDM Page
  Scenario: Verify the complete FOTA module workflow from MDM to FOTA File Upload page
    Given I am logged in with valid credentials
    When I click on the mdm link
    Then I should see the mdm page

  Scenario: 41. Sucessfully Navigate to the  FOTA-Create page
    When I click on the  Fota tab
    And I click on the Fota Create sub tab
    Then I should see the Fota Create page
#    And I click on the view Button
    Then I should see the Fota Create page

  Scenario: 42. Sucessfully Navigate to the  FOTA-Approve page
    Given I am on the Fota Create page
    When I click on the  Fota tab
    And I click on the Fota Approve sub tab
    Then I should see the Fota Approve page
#    And I click on the view Button
    Then I should see the Fota Approve page

  Scenario: 43. Sucessfully Navigate to the  FOTA-File Upload page
    Given I am on the Fota Approve page
    When I click on the  Fota tab
    And I click on the File Upload sub tab
    Then I should see the File Upload page
#    And I click on the view Button
    Then I should see the File Upload page
