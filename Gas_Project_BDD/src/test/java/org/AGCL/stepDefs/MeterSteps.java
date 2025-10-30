package org.AGCL.stepDefs;

import Utility.Base;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.AGCL.pages.MeterPage;
import org.openqa.selenium.By;

import static Utility.Base.driver;

public class MeterSteps extends Base {
    private final Base base = new Base();
    private final MeterPage MeterPage;
    public MeterSteps() {
        MeterPage = new MeterPage();
    }

    @When("I click on the Meter tab")
    public void iClickOnTheMeterTab() {
        MeterPage.clickMeterTab();
    }

    @And("I click on the Asset sub tab")
    public void iClickOnTheAssetSubTab() {
        MeterPage.clickAssetTab();
    }

    @Then("I should see the Asset page")
    public void iShouldSeeTheAssetPage() {
        MeterPage.checkAssetTitle();
    }

    @When("I type MSN in the MSN field")
    public void iTypeMSNInTheMSNField() {
        MeterPage.fillBPID(base.getPropertyValue("bpid"));
        MeterPage.fillmsnID("FIOI031128445467");
//        driver.findElement(By.xpath("//h5[normalize-space(text())='Asset Data']")).click();
    }

//    @And("I click on the Search  button")
//    public void iClickOnTheSearchButton() {
//        MeterPage.clickOnSearchButton();
//    }

    @And("I click on the Register sub tab")
    public void iClickOnTheRegisterSubTab() {
        MeterPage.clickRegisterTab();
    }

    @Then("I should see the Register page")
    public void iShouldSeeTheRegisterPage() {
        MeterPage.checkRegisterTitle();
    }

    @And("I click on the View Request sub tab")
    public void iClickOnTheViewRequestSubTab() {
        MeterPage.clickViewRequestTab();
    }

    @Then("I should see the View Request page")
    public void iShouldSeeTheViewRequestPage() {
        MeterPage.checkViewRequestTitle();
    }

    @And("I click on the Meter Commission sub tab")
    public void iClickOnTheMeterCommissionSubTab() {
        MeterPage.clickMeterCommissionTab();
    }

    @Then("I should see the Meter Commission page")
    public void iShouldSeeTheMeterCommissionPage() {
        MeterPage.checkMeterCommissionTitle();
    }

    @And("I click on the Meter Replacement sub tab")
    public void iClickOnTheMeterReplacementSubTab() {
        MeterPage.clickMeterReplacementTab();
    }

    @Then("I should see the Meter Replacement page")
    public void iShouldSeeTheMeterReplacementPage() {
        MeterPage.checkMeterReplacementTitle();
    }

    @When("I type BP ID in the BP ID field")
    public void iTypeBPIDInTheBPIDField() {
        MeterPage.fillBPID("4990112");
        driver.findElement(By.xpath("//h3[normalize-space(text())='Meter Commission' or normalize-space(text())='Replacement Approval']")).click();
    }

       @And("I click on the search Button")
    public void iClickOnTheSearchButton() {
        MeterPage.clickOnSearchButton();
    }

    @When("I type BP id in the BP ID field")
    public void iTypeBPIdInTheBPIDField() {
        MeterPage.fillBPID("4990112");
        driver.findElement(By.xpath("//h3[normalize-space(text())='Connection Details']")).click();
    }

    @And("I click on OK button of the Alert popup")
    public void iClickOnOKButtonOfTheAlertPopup() {
        MeterPage.clickonOKbuttonofAlertPopup();
    }
}
