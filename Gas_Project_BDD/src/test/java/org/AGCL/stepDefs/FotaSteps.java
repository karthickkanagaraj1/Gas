package org.AGCL.stepDefs;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.AGCL.pages.FotaPage;

public class FotaSteps {
    private final org.AGCL.pages.FotaPage FotaPage;
    public FotaSteps() {
        FotaPage = new FotaPage();
    }
    @When("I click on the  Fota tab")
    public void iClickOnTheFotaTab() {
        FotaPage.clickFotaTab();
    }

    @And("I click on the Fota Create sub tab")
    public void iClickOnTheFotaCreateSubTab() {
        FotaPage.clickFotaCreateSubTab();
    }

    @Then("I should see the Fota Create page")
    public void iShouldSeeTheFotaCreatePage() {
        FotaPage.checkFotaCreatePage();
    }

    @Given("I am on the Fota Create page")
    public void iAmOnTheFotaCreatePage() {
        FotaPage.checkFotaCreatePage();
    }

    @And("I click on the Fota Approve sub tab")
    public void iClickOnTheFotaApproveSubTab() {
        FotaPage.clickFotaApproveSubTab();
    }

    @Then("I should see the Fota Approve page")
    public void iShouldSeeTheFotaApprovePage() {
        FotaPage.checkFotaApprovePage();
    }

    @Given("I am on the Fota Approve page")
    public void iAmOnTheFotaApprovePage() {
        FotaPage.checkFotaApprovePage();
    }

    @And("I click on the File Upload sub tab")
    public void iClickOnTheFileUploadSubTab() {
        FotaPage.clickFotaFileuploadSubTab();
    }

    @Then("I should see the File Upload page")
    public void iShouldSeeTheFileUploadPage() {
        FotaPage.checkFotaFileuploadPage();
    }
}
