package org.AGCL.stepDefs;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.AGCL.pages.AdministratorPage;
import org.AGCL.pages.MeterPage;

public class AdministratorSteps {
    private final AdministratorPage AdministratorPage;
    public AdministratorSteps() {
        AdministratorPage = new AdministratorPage();
    }
    @When("I click on the  Administrator tab")
    public void iClickOnTheAdministratorTab() {
        AdministratorPage.clickAdministratorTab();

    }

    @And("I click on the  Menus sub tab")
    public void iClickOnTheMenusSubTab() {
        AdministratorPage.clickMenusTab();
    }

    @Then("I should see the Menu page")
    public void iShouldSeeTheMenuPage() {
        AdministratorPage.checkMenusTitle();
    }

    @Given("I am on the Menu page")
    public void iAmOnTheMenuPage() {
        AdministratorPage.checkMenusTitle();
    }

    @And("I click on the Employee Management sub tab")
    public void iClickOnTheEmployeeManagementSubTab() {
        AdministratorPage.clickEmployeeManagementTab();
    }

    @Then("I should see the Employee Management page")
    public void iShouldSeeTheEmployeeManagementPage() {
        AdministratorPage.checkEmployeeManagementTitle();
    }

    @Given("I am on the Employee Management page")
    public void iAmOnTheEmployeeManagementPage() {
        AdministratorPage.checkEmployeeManagementTitle();
    }

    @And("I click on the Login Creation sub tab")
    public void iClickOnTheLoginCreationSubTab() {
        AdministratorPage.clickLoginCreationTab();
    }

    @Then("I should see the Login Creation page")
    public void iShouldSeeTheLoginCreationPage() {
        AdministratorPage.checkloginCreationTitle();
    }

    @Given("I am on the Login Creation page")
    public void iAmOnTheLoginCreationPage() {
        AdministratorPage.checkloginCreationTitle();
    }

    @And("I click on the Portal Login creation sub tab")
    public void iClickOnThePortalLoginCreationSubTab() {
        AdministratorPage.clickportalLoginCreationTab();
    }

    @Then("I should see the Portal Login creation page")
    public void iShouldSeeThePortalLoginCreationPage() {
        AdministratorPage.checkportalloginCreationTitle();
    }

    @Given("I am on the Portal Login creation page")
    public void iAmOnThePortalLoginCreationPage() {
        AdministratorPage.checkportalloginCreationTitle();
    }

    @And("I click on the Customer Control sub tab")
    public void iClickOnTheCustomerControlSubTab() {
        AdministratorPage.clickCustomerControlTab();
    }

    @Then("I should see the Customer Control page")
    public void iShouldSeeTheCustomerControlPage() {
        AdministratorPage.checkCustomerControlTitle();
    }

    @Given("I am on the Customer Control page")
    public void iAmOnTheCustomerControlPage() {
        AdministratorPage.checkCustomerControlTitle();
    }

    @And("I click on the Hierarchy Configuration sub tab")
    public void iClickOnTheHierarchyConfigurationSubTab() {
        AdministratorPage.clickHierarchyConfigurationTab();
    }

    @Then("I should see the Hierarchy Configuration page")
    public void iShouldSeeTheHierarchyConfigurationPage() {
        AdministratorPage.checkHierarchyConfigurationTitle();
    }
}
