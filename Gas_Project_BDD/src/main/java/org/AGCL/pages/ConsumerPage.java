package org.AGCL.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static Utility.Base.driver;
import static Utility.Base.wait;

public class ConsumerPage {

    private final By mdmlink = By.xpath("(//h4[@class='pb-2'])[1]");
    private final By optionlink = By.xpath("//a[@id='menu_82']");
    private final By ConsumerTab = By.xpath("//a[@id='menu_36']");
    private final By consumerInformTab = By.xpath("//span[normalize-space(text())='Consumer Info']");
    private final By ConsumerInfoTitle = By.xpath("//h4[normalize-space(text())='Consumer Info']");
    private final By ConsumerOnboardTitle = By.xpath("//h3[normalize-space(text())='Consumer Onboard']");
    private final By DisconnectionTab = By.xpath("//span[normalize-space(text())='Disconnection']");
    private final By RequestTab = By.xpath("//span[normalize-space(text())='Request']");
    private final By TDApprovalTab = By.xpath("//span[normalize-space(text())='TD Approval']");
    private final By PDApprovalTab = By.xpath("//span[normalize-space(text())='PD Approval']");
    private final By Bpid = By.xpath("(//label[normalize-space(text())='Enter BP Id']/following::input)[1] | //*[@id='txtServiceNo'] | //*[@id='searchByConsumertxtBoxId'] | (//input[@id='DataRequestModel_Consno'])[1]");
    Actions actions = new Actions(driver);

    public void clickMDMButton() {
        wait.until(ExpectedConditions.elementToBeClickable(mdmlink)).click();
    }

    public boolean checkMDMPage() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(optionlink)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void clickConsumerTab() {
        actions.moveToElement(driver.findElement(ConsumerTab)).perform();
        wait.until(ExpectedConditions.elementToBeClickable(ConsumerTab)).click();
    }

    public void clickConsumerInfoTab() {
        wait.until(ExpectedConditions.elementToBeClickable(consumerInformTab)).click();

    }

    public void checkConsumerInfoTitle() {
        {
            wait.until(ExpectedConditions.visibilityOfElementLocated(ConsumerInfoTitle)).isDisplayed();
        }
    }

    public void fillBPID(String number) {
        WebElement bpidField = driver.findElement(Bpid);
        bpidField.clear();
        bpidField.sendKeys(number);
    }

    public void fillBPIDcons(String number) {
        WebElement bpidField = driver.findElement(By.xpath("(//label[normalize-space(text())='BP ID']/following::input)[1]"));
        bpidField.clear();
        bpidField.sendKeys(number);
    }

    public void clickOnSearchButton() {
//        wait.until(ExpectedConditions.elementToBeClickable(By.id("searchButton"))).click();
        By searchButtonLocator = By.xpath("//*[@id='searchButton'] | //button[normalize-space(text())='Search']");
        wait.until(ExpectedConditions.elementToBeClickable(searchButtonLocator)).click();
    }
    public void clickOnSearchButtonspecial() {
        wait.until(ExpectedConditions.elementToBeClickable(By.id("searchBtn"))).click();
    }

    public void clickOnboardTab() {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space(text())='Consumer Onboard']"))).click();
    }

    public void checkConsumerOnboardTitle() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ConsumerOnboardTitle)).isDisplayed();
    }

    public void clickDisconnectTab() {
//        actions.moveToElement(driver.findElement(DisconnectionTab)).perform();
        wait.until(ExpectedConditions.elementToBeClickable(DisconnectionTab)).click();
    }

    public void clickRequestTab() {
        wait.until(ExpectedConditions.elementToBeClickable(RequestTab)).click();
    }

    public void clickTDApprovalTab() {
        wait.until(ExpectedConditions.elementToBeClickable(TDApprovalTab)).click();

    }
    public void clickPDApprovalTab() {
        wait.until(ExpectedConditions.elementToBeClickable(PDApprovalTab)).click();
    }
    public void checkDisconnectionTitle() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h3[normalize-space(text())='Disconnection']"))).isDisplayed();
    }
    public void checkRequestTitle() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h3[normalize-space(text())='Permanent/Temporary Disconnection Page']"))).isDisplayed();
    }
    public void checkTDApprovalTitle() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h3[normalize-space(text())='Temporary Disconnection Approval']"))).isDisplayed();
    }
    public void checkPDApprovalTitle() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h3[normalize-space(text())='Permanent Disconnection Approval']"))).isDisplayed();
    }
}