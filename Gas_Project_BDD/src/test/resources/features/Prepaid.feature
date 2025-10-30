Feature: Prepaid Module Sanity Checks

  # User story to provide context for the tests.
  As a system administrator
  I want to ensure the  module is accessible and loads basic data
  So that I can quickly verify the system's health and core reporting functions.

#  Background: Navigate to the MDM Page

  Scenario: Verify the complete Prepaid module workflow from reports to Tariff page
    Given I am logged in with valid credentials
    When I click on the mdm link
    Then I should see the mdm page


      Scenario: 03. Sucessfully Navigate to the prepaid reoprts(Prepaid Calculated Report) page
      When I click on the prepaid tab
     Then I should see the prepaid option
     When I click on the prepaid option Reports
     Then I should see the prepaid reports page
      When I click on the view button
      Then I should see the prepaid reports data

      Scenario: 04. Sucessfully Navigate to the prepaid reoprts(Prepaid Daily Consumer) page
      Given I am on the prepaid reports page
      When I select Prepaid Daily Consumption from the report type dropdown
        And Click on the view button
      Then I should see the prepaid daily consumption data

  Scenario: 05. Sucessfully Navigate to the prepaid reoprts(Recharge History) page
    Given I am on the prepaid reports page
    When I select Recharge History from the report type dropdown
    And Click on the view button
    Then I should see the prepaid daily consumption data

  Scenario: 06. Sucessfully Navigate to the prepaid reoprts(Reconnection Report) page
    Given I am on the prepaid reports page
    When I select Reconnection Report from the report type dropdown
    And Click on the view button
    Then I should see the prepaid daily consumption data

  Scenario: 07. Sucessfully Navigate to the prepaid reoprts(Disconnection Report) page
    Given I am on the prepaid reports page
    When I select Disconnection Report from the report type dropdown
    And Click on the view button
    Then I should see the prepaid daily consumption data

  Scenario: 08. Sucessfully Navigate to the prepaid reoprts(Prepaid Monthly Summary) page
    Given I am on the prepaid reports page
    When I select Prepaid Monthly Summary from the report type dropdown
    And Click on the view button
    Then I should see the prepaid daily consumption data

  Scenario: 09. Sucessfully Navigate to the recharge page
        Given I am on the prepaid reports page
        When I click on the prepaid tab
        Then I should see the prepaid option
        When I click on the prepaid option Recharge
        Then I should see the prepaid Recharge page
        When I click on the search button
        Then I should see the prepaid Recharge data

  Scenario: 10. Sucessfully Navigate to the Holiday page
        Given I am on the Recharge page
        When  I click on the prepaid icon
        Then I should see the prepaid option
        When I click on the prepaid option Holiday
        Then I should see the prepaid Holiday page
        When I click on the Holiday view button
        Then I should see the Holiday data

  Scenario: 11. Sucessfully Navigate to the Tariff page
        Given I am on the Holiday page
        When  I click on the prepaid icon
        Then I should see the prepaid option
        When I click on the prepaid option Tariff
        Then I should see the prepaid Tariff page
        When I click on the Tariff view button
        Then I should see the Tariff data
