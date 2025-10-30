Feature: Administrator Module Sanity Checks

  # User story to provide context for the tests.
  As a system administrator
  I want to ensure the  module is accessible and loads basic data
  So that I can quickly verify the system's health and core reporting functions.

#  Background: Navigate to the MDM Page
    Scenario: Verify the complete Administrator module workflow from Menu to Hierarchy Configuration page
    Given I am logged in with valid credentials
    When I click on the mdm link
    Then I should see the mdm page

  Scenario: 35. Sucessfully Navigate to the  Administrator-Menu page
    When I click on the  Administrator tab
    And I click on the  Menus sub tab
    Then I should see the Menu page
#    And I click on the view Button
    Then I should see the Menu page

  Scenario: 36. Sucessfully Navigate to the  Administrator-Employee Management page
    Given I am on the Menu page
     When I click on the  Administrator tab
    And I click on the Employee Management sub tab
    Then I should see the Employee Management page
#    And I click on the view Button
    Then I should see the Employee Management page

  Scenario: 37. Sucessfully Navigate to the  Administrator-Login Creation page
    Given I am on the Employee Management page
    When I click on the  Administrator tab
    And I click on the Login Creation sub tab
    Then I should see the Login Creation page
#    And I click on the view Button
    Then I should see the Login Creation page

  Scenario: 38. Sucessfully Navigate to the  Administrator-Portal Login creation page
    Given I am on the Login Creation page
    When I click on the  Administrator tab
    And I click on the Portal Login creation sub tab
    Then I should see the Portal Login creation page
#    And I click on the view Button
    Then I should see the Portal Login creation page

  Scenario: 39. Sucessfully Navigate to the  Administrator-Customer Control page
    Given I am on the Portal Login creation page
    When I click on the  Administrator tab
    And I click on the Customer Control sub tab
    Then I should see the Customer Control page
#    And I click on the view Button
    Then I should see the Customer Control page

  Scenario: 40. Sucessfully Navigate to the  Administrator-Hierarchy Configuration page
    Given I am on the Customer Control page
    When I click on the  Administrator tab
    And I click on the Hierarchy Configuration sub tab
    Then I should see the Hierarchy Configuration page
#    And I click on the view Button
    Then I should see the Hierarchy Configuration page
