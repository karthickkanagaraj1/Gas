package org.AGCL.stepDefs;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.AGCL.pages.CommandsPage;
import org.AGCL.pages.ConsumerPage;
import org.AGCL.pages.MeterPage;

public class CommandSteps {
  private final CommandsPage commandsPage;
  public CommandSteps() {
      commandsPage = new CommandsPage();
    }
       @And("I click on the Create sub tab")
    public void iClickOnTheCreateSubTab() {
        commandsPage.clickCreateCommandTab();
    }

    @Then("I should see the Create page")
    public void iShouldSeeTheCreatePage() {
        commandsPage.checkCreateTitle();
    }

      @And("I click on the view  Button")
    public void iClickOnTheViewButton() {
        commandsPage.clickViewbutton();
    }

    @When("I click on the Command tab")
    public void iClickOnTheCommandTab() {
        commandsPage.clickCommandTab();
    }

    @Given("I am on the Create page")
    public void iAmOnTheCreatePage() {
      commandsPage.checkCreateTitle();
    }

    @And("I click on the Approve sub tab")
    public void iClickOnTheApproveSubTab() {
      commandsPage.clickApproveCommandTab();
    }

    @Then("I should see the Approve page")
    public void iShouldSeeTheApprovePage() {
        commandsPage.checkApproveTitle();
    }

    @Given("I am on the Approve page")
    public void iAmOnTheApprovePage() {
        commandsPage.checkApproveTitle();
    }

    @And("I click on the Status sub tab")
    public void iClickOnTheStatusSubTab() {
      commandsPage.clickStatusCommandTab();
    }

    @Then("I should see the Status page")
    public void iShouldSeeTheStatusPage() {
      commandsPage.checkStatusTitle();
    }

    @Given("I am on the Status page")
    public void iAmOnTheStatusPage() {
      commandsPage.checkStatusTitle();
    }

    @And("I click on the On Demand sub tab")
    public void iClickOnTheOnDemandSubTab() {
      commandsPage.clickOndemandTab();
    }

    @Then("I should see the On Demand page")
    public void iShouldSeeTheOnDemandPage() {
      commandsPage.checkOndemandTitle();
    }
}
