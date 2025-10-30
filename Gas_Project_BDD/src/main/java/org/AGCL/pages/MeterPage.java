package org.AGCL.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static Utility.Base.driver;
import static Utility.Base.wait;

public class MeterPage {
    private final By MeterTab = By.xpath("//a[@id='menu_96']");
    private final By AssetTab = By.xpath("//span[normalize-space(text())='Asset']");
    private final By AssetTitle = By.xpath("//h5[normalize-space(text())='Asset Data']");
    private final By RegisterTab = By.xpath("//span[normalize-space(text())='Register']");
    private final By RegisterTitle = By.xpath("//h3[normalize-space(text())='Add Consumer']");
    private final By ViewRequestTab = By.xpath("//span[normalize-space(text())='View Request']");
    private final By ViewRequestTitle = By.xpath("//h3[normalize-space(text())='Connection Details']");
    private final By MeterCommissionTab = By.xpath("//span[normalize-space(text())='Meter Commission']");
    private final By MeterCommissionTitle = By.xpath("//h3[normalize-space(text())='Meter Commission']");
    private final By MeterReplacementTab = By.xpath("//span[normalize-space(text())='Meter Replacement']");
    private final By MeterReplacementTitle = By.xpath("//h3[normalize-space(text())='Replacement Approval']");
    private final By Bpid = By.xpath("(//label[normalize-space(text())='Enter BP Id']/following::input)[1] | //*[@id='txtServiceNo']");
    private final By okButtonLocator = By.xpath("//button[normalize-space()='Ok']");

    Actions actions = new Actions(driver);

    public void clickMeterTab() {
        actions.moveToElement(driver.findElement(MeterTab)).perform();
        wait.until(ExpectedConditions.elementToBeClickable(MeterTab)).click();
    }
    public void clickAssetTab() {
        wait.until(ExpectedConditions.elementToBeClickable(AssetTab)).click();
    }
    public void checkAssetTitle() {
        {
            wait.until(ExpectedConditions.visibilityOfElementLocated(AssetTitle)).isDisplayed();
        }
    }

    public void fillmsnID(String number) {
        WebElement msnidField = driver.findElement(By.id("searchByMSNtxtBoxId"));
        msnidField.clear();
        msnidField.sendKeys(number);
    }
    public void clickOnSearchButton() {
        By searchButtonLocator = By.xpath("//button[normalize-space()='Search'] | //*[@id='btnSearchCE']");
        wait.until(ExpectedConditions.elementToBeClickable(searchButtonLocator)).click();
    }

    public void clickRegisterTab() {

        wait.until(ExpectedConditions.elementToBeClickable(RegisterTab)).click();
    }

    public void checkRegisterTitle() {
        {
            wait.until(ExpectedConditions.visibilityOfElementLocated(RegisterTitle)).isDisplayed();
        }
    }

      public void checkViewRequestTitle() {
        {

            wait.until(ExpectedConditions.visibilityOfElementLocated(ViewRequestTitle)).isDisplayed();
        }
    }

    public void clickViewRequestTab() {
        wait.until(ExpectedConditions.elementToBeClickable(ViewRequestTab)).click();
    }

    public void clickMeterCommissionTab() {

        wait.until(ExpectedConditions.elementToBeClickable(MeterCommissionTab)).click();
    }

    public void checkMeterCommissionTitle() {
        {
            wait.until(ExpectedConditions.visibilityOfElementLocated(MeterCommissionTitle)).isDisplayed();
        }
    }

    public void clickMeterReplacementTab() {
        wait.until(ExpectedConditions.elementToBeClickable(MeterReplacementTab)).click();
    }

    public void checkMeterReplacementTitle() {
        {

            wait.until(ExpectedConditions.visibilityOfElementLocated(MeterReplacementTitle)).isDisplayed();
        }
    }

    public void fillBPID(String number) {
        WebElement bpidField = driver.findElement(Bpid);
        bpidField.clear();
        bpidField.sendKeys(number);
//        wait.until(ExpectedConditions.visibilityOfElementLocated(Bpid));
    }

    public void clickonOKbuttonofAlertPopup() {

        wait.until(ExpectedConditions.elementToBeClickable(okButtonLocator)).click();
    }
}
