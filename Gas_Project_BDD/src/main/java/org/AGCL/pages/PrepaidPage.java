package org.AGCL.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static Utility.Base.*;

public class PrepaidPage {
    private final By mdmlink = By.xpath("(//h4[@class='pb-2'])[1]");
    private final By optionlink = By.xpath("//a[@id='menu_82']");
    private final By Holidaylink=By.xpath("//a[@data-href='/Holidays/Index']");
    private final By prepaidTab=By.xpath("(//ul[@data-nav-type='accordion']//li)[1]");
    private final By prepaidview=By.xpath("(//li[@class='nav-item nav-item-submenu'])[1]");
    private final By reportsLink = By.xpath("//span[normalize-space(text())='Reports']");
    private final By reportTitle=By.xpath("//h3[normalize-space(text())='Prepaid Reports']");
    private final By viewButton=By.id("viewRecords");
    private final By HolidayviewButton=By.id("viewHolidayRecords");
    private final By search=By.xpath("//button[@type='submit']");
    private final By ReportTypeDrop=By.xpath("span[title='Prepaid Calculated Report']");
    private final By Rechargelink=By.xpath("//span[normalize-space(text())='Recharge']");
    private final By rechargeTitle=By.xpath("//h4[normalize-space(text())='Prepaid Recharge']");
    private final By holidayTitle=By.xpath("//h3[normalize-space(text())='Holidays']");
    private final By Tarifflink=By.xpath("//a[@data-href='/Prepaid/Tariff']//span[1]");
    private final By tariffTitle=By.xpath("//h3[normalize-space(text())='Prepaid Tariff Request']");
    private final By TariffviewButton=By.id("viewRecords");
    private final By selectReportType=By.cssSelector("span[aria-labelledby='select2-reportType-container']");
    private final By Bpfield=By.xpath("(//label[normalize-space(text())='Enter BP Id']/following::input)[1]");

    Actions actions = new Actions(driver);
    private static final Logger logger = LoggerFactory.getLogger(PrepaidPage.class);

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

public void clickPrepaidTab() {
        actions.moveToElement(driver.findElement(prepaidTab)).click().perform();
}
    public boolean checkPrepaidOption() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(prepaidview)).isDisplayed();
}
public void clickReportsLink() {
        wait.until(ExpectedConditions.elementToBeClickable(reportsLink)).click();
}
public void clickOnViewButton() {
        wait.until(ExpectedConditions.elementToBeClickable(viewButton)).click();
}

    public void clickOnHolidayViewButton() {
        wait.until(ExpectedConditions.elementToBeClickable(HolidayviewButton)).click();
    }

    public void isPrepaidReportsDataDisplayed()  {
    Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(reportTitle)).isDisplayed(),"Prepaid Reports data should be displayed.");
    }

    public void clickRechargeLink() {
        wait.until(ExpectedConditions.elementToBeClickable(Rechargelink)).click();
    }

    public void isPrepaidRechargeDataDisplayed() {
        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(rechargeTitle)).isDisplayed(),"Prepaid Rechage data should be displayed.");
    }

    public boolean checkRechagePage() {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(rechargeTitle)).isDisplayed();
    }

    public void clickOnSearchButton() {
        wait.until(ExpectedConditions.elementToBeClickable(search)).click();
    }
    public void clickHolidayLink() {
        wait.until(ExpectedConditions.elementToBeClickable(Holidaylink)).click();
    }

    public void fillBPID(String number) {
        WebElement bpidField = driver.findElement(Bpfield);
        bpidField.clear();
        bpidField.sendKeys(number);
    }

    public boolean checkHolidayPage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(holidayTitle)).isDisplayed();
    }

       public void selectReportType() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(selectReportType)).click();
    }
}