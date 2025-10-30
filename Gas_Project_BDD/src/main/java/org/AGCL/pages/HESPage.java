package org.AGCL.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static Utility.Base.wait;


public class HESPage {

    private final By heslink = By.xpath("//h4[normalize-space(text())='Head End System']");
private final By HESTitle= By.xpath("//h3[normalize-space()='Head End System']");
private final By MeterTab= By.xpath("//li[contains(@class,'nav-item nav-item-submenu')]");
private final By InfoSubtab= By.xpath("//a[normalize-space(text())='Info']");
private final By InfopageTitle= By.xpath("//h5[normalize-space(text())='Meters Detail']");
private final By ScheduleDataTab= By.xpath("//a[normalize-space(text())='Schedule Data']");
private final By ScheduleTitle= By.xpath("//h5[normalize-space(text())='Schedule Data']");
private final By OnDemandTab= By.xpath("//a[normalize-space(text())='OnDemand Data']");
private final By OnDemandTitle= By.xpath("//h5[normalize-space(text())='OnDemand Data']");
private final By CommandStatusTab= By.xpath("//a[normalize-space(text())='Command Status']");
private final By CommandStatusTitle= By.xpath("//h5[normalize-space(text())='Command Status']");
    public void clickHESlink() {
        wait.until(ExpectedConditions.elementToBeClickable(heslink)).click();
    }

    public boolean checkHESPage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(HESTitle)).isDisplayed();
    }

    public void clickMeterTab() {
        wait.until(ExpectedConditions.elementToBeClickable(MeterTab)).click();
    }

    public void clickInfoSubtab() {
        wait.until(ExpectedConditions.elementToBeClickable(InfoSubtab)).click();
    }

    public void checkInfoPage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(InfopageTitle)).isDisplayed();
    }

    public void clickScheduleDataTab() {

        wait.until(ExpectedConditions.elementToBeClickable(ScheduleDataTab)).click();
    }

    public void checkSchedulePage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ScheduleTitle)).isDisplayed();
    }

    public void clickOnDemandTab() {

        wait.until(ExpectedConditions.elementToBeClickable(OnDemandTab)).click();
    }

    public void checkOnDemandPage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(OnDemandTitle)).isDisplayed();
    }

    public void clickCommandStatusTab() {

        wait.until(ExpectedConditions.elementToBeClickable(CommandStatusTab)).click();
    }

    public void checkCommandStatusPage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(CommandStatusTitle)).isDisplayed();
    }
}
