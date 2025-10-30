package org.AGCL.stepDefs;

import Utility.Base;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.AGCL.pages.PrepaidPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import java.util.Set;

import static Utility.Base.driver;
import static Utility.Base.wait;

public class PrepaidSteps extends Base {
    private final Base base = new Base();
    private final PrepaidPage  mdmPage;

    public PrepaidSteps() {
        mdmPage = new PrepaidPage();
    }

    @When("I click on the prepaid tab")
    public void iClickOnThePrepaidTab() {
        try {
            mdmPage.clickPrepaidTab();
        } catch (Exception e) {
            Assert.fail("Failed to click on prepaid tab: " + e.getMessage());
        }
    }

    @And("Click on the view button")
    public void clickOnTheViewButton() {
        mdmPage.clickOnViewButton();
    }

    @Then("I should see the prepaid daily consumption data")
    public void iShouldSeeThePrepaidDailyConsumptionData() {
        mdmPage.isPrepaidReportsDataDisplayed();
    }

    @When("I click on the mdm link")
    public void iClickOnTheMdmLink() {
         String originalWindow = driver.getWindowHandle();
       Assert.assertEquals(driver.getWindowHandles().size(), 1, "There should be only one tab before clicking");
        mdmPage.clickMDMButton();
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        Set<String> allWindows = driver.getWindowHandles();
        for (String windowHandle : allWindows) {
            if (!originalWindow.equals(windowHandle)) {
                driver.switchTo().window(windowHandle);
                break;
            }
    }}

    @Then("I should see the mdm page")
    public void iShouldSeeTheMdmPage() {

        Assert.assertTrue(mdmPage.checkMDMPage(), "MDM page is not displayed");
    }

    @Then("I should see the prepaid option")
    public void iShouldSeeThePrepaidOption() {
        Assert.assertTrue(mdmPage.checkPrepaidOption(), "Prepaid option is not displayed");
    }

    @When("I click on the prepaid option Recharge")
    public void iClickOnThePrepaidOptionRecharge() {
        mdmPage.clickRechargeLink();
    }

    @When("I click on the prepaid icon")
    public void iClickOnThePrepaidIcon() throws InterruptedException {
        new org.openqa.selenium.interactions.Actions(driver)
                .moveToElement(driver.findElement(By.xpath("(//a[@data-href='#']//i)[1]")))
                .perform();
        Thread.sleep(1000);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//li[@class='nav-item nav-item-submenu'])[1]"))).click();
    }

    @Then("I should see the prepaid Holiday page")
    public void iShouldSeeThePrepaidHolidayPage() {
        mdmPage.checkHolidayPage();
    }

    @When("I click on the Holiday view button")
    public void iClickOnTheHolidayViewButton() {
        mdmPage.clickOnHolidayViewButton();
    }

    @Given("I am on the Holiday page")
    public void iAmOnTheHolidayPage() {
        Assert.assertTrue(mdmPage.checkHolidayPage(), "Holiday data should be displayed.");
    }

    @When("I click on the prepaid option Tariff")
    public void iClickOnThePrepaidOptionTariff() throws InterruptedException {
        new org.openqa.selenium.interactions.Actions(driver)
                .moveToElement(driver.findElement(By.xpath("(//a[@data-href='#']//i)[1]")))
                .perform();
        Thread.sleep(2000);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@data-href='/Prepaid/Tariff']//span[1]"))).click();

    }

    @Then("I should see the prepaid Tariff page")
    public void iShouldSeeThePrepaidTariffPage() {
        Assert.assertTrue(driver.findElement(By.xpath("//h3[normalize-space(text())='Prepaid Tariff Request']")).isDisplayed(),
                "Tariff page should be displayed.");
    }

    @When("I click on the Tariff view button")
    public void iClickOnTheTariffViewButton() {
        wait.until(ExpectedConditions.elementToBeClickable(By.id("viewRecords"))).click();
    }

    @Then("I should see the Tariff data")
    public void iShouldSeeTheTariffData() {
        Assert.assertTrue(driver.findElement(By.xpath("//h3[normalize-space(text())='Prepaid Tariff Request']")).isDisplayed(),
                "Tariff data should be displayed.");
    }


    @When("I click on the prepaid option Reports")
    public void iClickOnThePrepaidOptionReports() {
        mdmPage.clickReportsLink();
    }

    @Then("I should see the prepaid reports page")
    public void iShouldSeeThePrepaidReportsPage() {
        Assert.assertTrue(driver.findElement(By.xpath("//h3[normalize-space(text())='Prepaid Reports']")).isDisplayed(),
                "Prepaid Reports page should be displayed.");
    }

    @When("I click on the view button")
    public void iClickOnTheViewButton() {
        mdmPage.clickOnViewButton();
    }

    @Then("I should see the prepaid reports data")
    public void iShouldSeeThePrepaidReportsData() {

        mdmPage.isPrepaidReportsDataDisplayed();
    }

    @Given("I am on the prepaid reports page")
    public void iAmOnThePrepaidReportsPage() {
        mdmPage.isPrepaidReportsDataDisplayed();

    }

    @Then("I should see the prepaid Recharge page")
    public void iShouldSeeThePrepaidRechargePage() {
        Assert.assertTrue(mdmPage.checkRechagePage(), "Prepaid Recharge page should be displayed.");
    }

    @When("I click on the search button")
    public void iClickOnTheSearchButton() {
mdmPage.fillBPID(base.getPropertyValue("msn"));
        driver.findElement(By.xpath("//h4[normalize-space(text())='Prepaid Recharge']")).click();
        mdmPage.clickOnSearchButton();
    }

    @Then("I should see the prepaid Recharge data")
    public void iShouldSeeThePrepaidRechargeData() {
        mdmPage.isPrepaidRechargeDataDisplayed();
    }

    @Given("I am on the Recharge page")
    public void iAmOnTheRechargePage() {
        mdmPage.checkRechagePage();
    }

    @When("I click on the prepaid option Holiday")
    public void iClickOnThePrepaidOptionHoliday() {
        mdmPage.clickHolidayLink();
    }

    @Then("I should see the Holiday data")
    public void iShouldSeeTheHolidayData() {
        Assert.assertTrue(mdmPage.checkHolidayPage(), "Holiday data should be displayed.");
    }


    @When("I select Prepaid Daily Consumption from the report type dropdown")
    public void iSelectPrepaidDailyConsumptionFromTheReportTypeDropdown() throws InterruptedException {
mdmPage.selectReportType();
Thread.sleep(1000);
driver.findElement(By.xpath("//li[normalize-space(text())='Prepaid Daily Consumption']")).click();
    }


    @When("I select Recharge History from the report type dropdown")
    public void iSelectRechargeHistoryFromTheReportTypeDropdown() throws InterruptedException {
        mdmPage.selectReportType();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//li[normalize-space(text())='Recharge History']")).click();
    }

    @When("I select Reconnection Report from the report type dropdown")
    public void iSelectReconnectionReportFromTheReportTypeDropdown() throws InterruptedException {
        mdmPage.selectReportType();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//li[normalize-space(text())='Reconnection Report']")).click();
    }

    @When("I select Disconnection Report from the report type dropdown")
    public void iSelectDisconnectionReportFromTheReportTypeDropdown() throws InterruptedException {
        mdmPage.selectReportType();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//li[normalize-space(text())='Disconnection Report']")).click();
    }

    @When("I select Prepaid Monthly Summary from the report type dropdown")
    public void iSelectPrepaidMonthlySummaryFromTheReportTypeDropdown() throws InterruptedException {
        mdmPage.selectReportType();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//li[normalize-space(text())='Prepaid Monthly Summary']")).click();
    }
}