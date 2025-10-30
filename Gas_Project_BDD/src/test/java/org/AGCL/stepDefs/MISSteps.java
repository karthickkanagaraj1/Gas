package org.AGCL.stepDefs;

import Utility.Base;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.AGCL.pages.MISPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.AGCL.pages.PrepaidPage;

import static Utility.Base.driver;

public class MISSteps extends Base {
    private final MISPage misPage;
    private final PrepaidPage prepaidPage;
private final Base base=new Base();

    public MISSteps() {
        misPage = new MISPage();
        prepaidPage = new PrepaidPage();
    }

    @And("I click on the exception dashboard link")
    public void iClickOnTheExceptionDashboardLink() throws InterruptedException {
        Thread.sleep(1000);
         misPage.clickExceptionDashboardLink();

    }

    @When("I click on the  MIS tab")
    public void iClickOnTheMISTab() throws InterruptedException {
        misPage.clickMISTab();
    }

    @Then("I should see the exception dashboard page")
    public void iShouldSeeTheExceptionDashboardPage() {
        misPage.checkExceptionDashboardPage();
    }

    @Given("I am on the exception dashboard page")
    public void iAmOnTheExceptionDashboardPage() {
        misPage.checkExceptionDashboardPage();
    }

    @And("I click on the Master tab")
    public void iClickOnTheMasterTab() {
        misPage.clickMasterTab();

    }

    @And("I click on the Consumer")
    public void iClickOnTheConsumer() {
        misPage.clickConsumerlink();
    }

    @Then("I should see the Consumer page")
    public void iShouldSeeTheConsumerPage() {
        misPage.checkConsumerPage();
    }

    @And("I click on the Validation")
    public void iClickOnTheValidation() {
        misPage.clickValidationlink();
    }

    @Then("I should see the Validation page")
    public void iShouldSeeTheValidationPage() {
    misPage.checkValidationPage();
    }

    @When("I click on the new search button")
    public void iClickOnThenewSearchButton() {
        misPage.fillBPID("4990112");

//        misPage.fillBPID(base.getPropertyValue("msn"));
        driver.findElement(By.xpath("//h3[normalize-space(text())='Consumers Detail']")).click();
        misPage.clickOnSearchButton();
    }

    @Given("I am on the Consumer page")
    public void iAmOnTheConsumerPage() {
        misPage.checkConsumerPage();
    }


    @Given("I am on the Validation page")
    public void iAmOnTheValidationPage() {
        misPage.checkValidationPage();
    }

    @And("I click on the Tariff")
    public void iClickOnTheTariff() {
        misPage.clickTariffLink();
    }

    @Then("I should see the Tariff page")
    public void iShouldSeeTheTariffPage() {
        misPage.checkTariffPage();
    }

    @Given("I am on the Tariff page")
    public void iAmOnTheTariffPage() {
        misPage.checkTariffPage();
    }

    @And("I click on the TDPD")
    public void iClickOnTheTDPD() {
        misPage.clickTDPDLink();
    }

    @Then("I should see the TDPD page")
    public void iShouldSeeTheTDPDPage() {
        misPage.checkTDPDPage();
    }

    @Given("I am on the TDPD page")
    public void iAmOnTheTDPDPage() {
        misPage.checkTDPDPage();
    }

    @And("I click on the Unmapped Meter")
    public void iClickOnTheUnmappedMeter() {
        misPage.clickUnmappedLink();
    }


    @Then("I should see the Unmapped Meter page")
    public void iShouldSeeTheUnmappedMeterPage() {
        misPage.checkUnmappedPage();
    }

    @Given("I am on the Unmapped Meter page")
    public void iAmOnTheUnmappedMeterPage() {
        misPage.checkUnmappedPage();
    }

    @And("I click on the Event")
    public void iClickOnTheEvent() {
        misPage.clickEventLink();
    }

    @Then("I should see the Event page")
    public void iShouldSeeTheEventPage() {
        misPage.checkEventPage();
    }

    @Given("I am on the Event page")
    public void iAmOnTheEventPage() {
        misPage.checkEventPage();
    }

    @And("I click on the Analysis link")
    public void iClickOnTheAnalysisLink() {
        misPage.clickAnalysisLink();
    }

    @Then("I should see the Analysis page")
    public void iShouldSeeTheAnalysisPage() {
        misPage.checkAnalysisPage();
    }

    @Given("I am on the Analysis page")
    public void iAmOnTheAnalysisPage() {
        misPage.checkAnalysisPage();
    }

    @And("I click on the Validation link")
    public void iClickOnTheValidationLink() {
        misPage.clickValidationlink();
    }

    @When("I click on the view Button")
    public void iClickOnTheViewButton() {
        misPage.clickOnViewButton();
    }

     @When("I click on the Search Button")
    public void iClickOnTheSearchButton() {
         misPage.fillBPID("4990112");
//         misPage.fillBPID(base.getPropertyValue("msn"));
         driver.findElement(By.id("searchButton")).click();
         misPage.clickonSearchButton();
    }


    @When("I click on the new view button")
    public void iClickOnTheNewViewButton() {
        misPage.clickOnnewViewButton();
    }

    @And("I click on the Validation Link")
    public void iClickOnTheValidationLink2() {
        misPage.clickValidationlink2();
    }

    @Then("I should see the Validation Page")
    public void iShouldSeeTheValidationPage2() {
        misPage.checkValidationPage2();
    }

    @When("I click on the Search Button of Unmapped Meter")
    public void iClickOnTheSearchButtonOfUnmappedMeter() throws InterruptedException {
        misPage.fillUnmappedMeter("4990112");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//h3[normalize-space(text())='UnMapped Meter Details']")).click();
        misPage.clickonSearchButton1();
    }
}
