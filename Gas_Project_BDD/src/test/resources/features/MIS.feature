Feature: MIS Module Sanity Checks

  # User story to provide context for the tests.
  As a system administrator
  I want to ensure the  module is accessible and loads basic data
  So that I can quickly verify the system's health and core reporting functions.

#  Background: Navigate to the MDM Page
  Scenario: Verify the complete MIS module workflow from exception dashboard to Validation page
    Given I am logged in with valid credentials
    When I click on the mdm link
    Then I should see the mdm page

  Scenario: 12. Sucessfully Navigate to the  MIS (Exception dashboard) page
    When I click on the  MIS tab
    And I click on the exception dashboard link
    Then I should see the exception dashboard page
    When I click on the view button
    Then I should see the exception dashboard page

  Scenario:13. Sucessfully Navigate to the  MIS (Master-Consumer) page
    Given I am on the exception dashboard page
    When I click on the  MIS tab
    And I click on the Master tab
    And I click on the Consumer
    Then I should see the Consumer page
    When I click on the new search button
    Then I should see the Consumer page

  Scenario:14. Sucessfully Navigate to the  MIS (Master-Validation) page
    Given I am on the Consumer page
    When I click on the  MIS tab
    And I click on the Master tab
    And I click on the Validation
    Then I should see the Validation page


  Scenario:15. Sucessfully Navigate to the  MIS (Master-Tariff) page
    Given I am on the Validation page
    When I click on the  MIS tab
    And I click on the Master tab
    And I click on the Tariff
    Then I should see the Tariff page
    When I click on the view Button
    Then I should see the Tariff page

  Scenario:16. Sucessfully Navigate to the  MIS (Master-TDPT) page
    Given I am on the Tariff page
    When I click on the  MIS tab
    And I click on the Master tab
    And I click on the TDPD
    Then I should see the TDPD page
    When I click on the Search Button
    Then I should see the TDPD page

  Scenario:17. Sucessfully Navigate to the  MIS (Master-Unmapped Meter) page
    Given I am on the TDPD page
    When I click on the  MIS tab
    And I click on the Master tab
    And I click on the Unmapped Meter
    Then I should see the Unmapped Meter page
    When I click on the Search Button of Unmapped Meter
    Then I should see the Unmapped Meter page

  Scenario:18. Sucessfully Navigate to the  MIS (Master-Event) page
    Given I am on the Unmapped Meter page
    When I click on the  MIS tab
    And I click on the Master tab
    And I click on the Event
    Then I should see the Event page

  Scenario:19. Sucessfully Navigate to the  MIS (Analysis) page
    Given I am on the Event page
    When I click on the  MIS tab
    And I click on the Analysis link
    Then I should see the Analysis page
    When I click on the view button
    Then I should see the Analysis page

  Scenario:20. Sucessfully Navigate to the  MIS (Validation) page
  Given I am on the Analysis page
    When I click on the  MIS tab
    And I click on the Validation Link
    Then I should see the Validation Page
    When I click on the new view button
    Then I should see the Validation Page