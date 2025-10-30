package org.AGCL.stepDefs;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.AGCL.pages.ConsumerPage;
import org.openqa.selenium.By;
import org.testng.Assert;

import static Utility.Base.driver;

public class ConsumerSteps {
    private final ConsumerPage consumerPage;
    public ConsumerSteps() {
        consumerPage = new ConsumerPage();
    }
    @When("I click on the  Consumer tab")
    public void iClickOnTheConsumerTab() {
            consumerPage.clickConsumerTab();
    }

    @And("I click on the Consumer Information tab")
    public void iClickOnTheConsumerInformationTab() {
    consumerPage.clickConsumerInfoTab();
    }

    @Then("I should see the Consumer Information page")
    public void iShouldSeeTheConsumerInformationPage() {
        consumerPage.checkConsumerInfoTitle();
    }

    @When("I type BP id in the BP id field")
    public void iTypeBPIdInTheBPIdField() {
        consumerPage.fillBPID("4990112");
        driver.findElement(By.xpath("//h4[normalize-space(text())='Consumer Info'] | //h3[normalize-space(text())='Meter Commission'] | //h3[normalize-space()='Replacement Approval']")).click();
    }

    @And("I click on the Search button")
    public void iClickOnTheSearchButton() {
        consumerPage.clickOnSearchButton();
    }

    @Given("I am on the Consumer Information page")
    public void iAmOnTheConsumerInformationPage() {
        consumerPage.checkConsumerInfoTitle();
    }

    @And("I click on the  Consumer onboard tab")
    public void iClickOnTheConsumerOnboardTab() {
    consumerPage.clickOnboardTab();
    }

    @Then("I should see the Consumer onboard page")
    public void iShouldSeeTheConsumerOnboardPage() {
        consumerPage.checkConsumerOnboardTitle();
    }

    @When("I type consumer BP id in the BP id field")
    public void iTypeConsumerBPIdInTheBPIdField() {
        consumerPage.fillBPIDcons("4990112");
        By headerLocator = By.xpath("//h3[normalize-space(text())='Consumer Onboard' or normalize-space(text())='Permanent Disconnection Approval']");
        driver.findElement(headerLocator).click();
    }

    @And("I click on the consumer view button")
    public void iClickOnTheConsumerViewButton() {
        driver.findElement(By.xpath("//button[normalize-space(text())='View']")).click();
    }

    @Given("I am on the Consumer onboard page")
    public void iAmOnTheConsumerOnboardPage() {
        consumerPage.checkConsumerOnboardTitle();
    }
    @And("I click on the  Disconnection tab")
    public void iClickOnTheDisconnectionTab() {
        consumerPage.clickDisconnectTab();
    }
    @And("I click on the  Disconnection sub tab Request")
    public void iClickOnTheDisconnectionSubTabRequest() {
        consumerPage.clickRequestTab();
    }

    @Then("I should see the Disconnection-Request page")
    public void iShouldSeeTheDisconnectionRequestPage() {
        consumerPage.checkRequestTitle();
    }


    @Given("I am on the Disconnection-Request page")
    public void iAmOnTheDisconnectionRequestPage() {
        consumerPage.checkRequestTitle();
    }

    @And("I click on the  Disconnection sub tab TD Approval")
    public void iClickOnTheDisconnectionSubTabTDApproval() {

        consumerPage.clickTDApprovalTab();
    }

    @Then("I should see the Disconnection-TD Approval page")
    public void iShouldSeeTheDisconnectionTDApprovalPage() {
        consumerPage.checkTDApprovalTitle();
    }

    @Given("I am on the Disconnection-TD Approval page")
    public void iAmOnTheDisconnectionTDApprovalPage() {
        consumerPage.checkTDApprovalTitle();
    }

    @And("I click on the  Disconnection sub tab PD Approval")
    public void iClickOnTheDisconnectionSubTabPDApproval() {
        consumerPage.clickPDApprovalTab();
    }

    @Then("I should see the Disconnection-PD Approval page")
    public void iShouldSeeTheDisconnectionPDApprovalPage() {
        consumerPage.checkPDApprovalTitle();
    }

    @When("I click on the Search button Special")
    public void iClickOnTheSearchButtonSpecial() {
        consumerPage.clickOnSearchButtonspecial();
    }

    @When("I type consumer TD BP id in the BP id field")
    public void iTypeConsumerTDBPIdInTheBPIdField() {
        consumerPage.fillBPIDcons("4990112");
        driver.findElement(By.xpath("//h3[normalize-space(text())='Temporary Disconnection Approval']")).click();

    }
}
