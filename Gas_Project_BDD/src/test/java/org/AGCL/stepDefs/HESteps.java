package org.AGCL.stepDefs;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.AGCL.pages.HESPage;
import org.AGCL.pages.PrepaidPage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import java.util.Set;

import static Utility.Base.driver;
import static Utility.Base.wait;

public class HESteps {
    private final HESPage hesPage;

    public HESteps() {
        hesPage = new HESPage();
    }

    @When("I click on the hes link")
    public void iClickOnTheHesLink() {

        String originalWindow = driver.getWindowHandle();
        Assert.assertEquals(driver.getWindowHandles().size(), 1, "There should be only one tab before clicking");
        hesPage.clickHESlink();
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        Set<String> allWindows = driver.getWindowHandles();
        for (String windowHandle : allWindows) {
            if (!originalWindow.equals(windowHandle)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }}

    @Then("I should see the hes page")
    public void iShouldSeeTheHesPage() {
        hesPage.checkHESPage();
    }

    @When("I click on the HES Meter tab")
    public void iClickOnTheHESMeterTab() {
        hesPage.clickMeterTab();
    }

    @And("I click on the Meter Info subtab")
    public void iClickOnTheMeterInfoSubtab() {
        hesPage.clickInfoSubtab();
    }

    @Then("I should see the Meter Info page")
    public void iShouldSeeTheMeterInfoPage() {
        hesPage.checkInfoPage();
    }

    @Given("I am on the Meter Info page")
    public void iAmOnTheMeterInfoPage() {
        hesPage.checkInfoPage();
    }

    @And("I click on the Schedule Data tab")
    public void iClickOnTheScheduleDataTab() {
        hesPage.clickScheduleDataTab();
    }

    @Then("I should see the Schedule Data page")
    public void iShouldSeeTheScheduleDataPage() {
        hesPage.checkSchedulePage();
    }

    @Given("I am on the Schedule Data page")
    public void iAmOnTheScheduleDataPage() {
        hesPage.checkSchedulePage();
    }

    @And("I click on the On Demand Data tab")
    public void iClickOnTheOnDemandDataTab() {
        hesPage.clickOnDemandTab();
    }

    @Then("I should see the On Demand Data page")
    public void iShouldSeeTheOnDemandDataPage() {
        hesPage.checkOnDemandPage();
    }

    @Given("I am on the On Demand Data page")
    public void iAmOnTheOnDemandDataPage() {
        hesPage.checkOnDemandPage();
    }

    @And("I click on the Command Status tab")
    public void iClickOnTheCommandStatusTab() {
        hesPage.clickCommandStatusTab();
    }

    @Then("I should see the Command Status page")
    public void iShouldSeeTheCommandStatusPage() {
        hesPage.checkCommandStatusPage();
    }
}