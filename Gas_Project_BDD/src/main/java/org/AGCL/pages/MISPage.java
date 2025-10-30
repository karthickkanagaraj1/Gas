package org.AGCL.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static Utility.Base.driver;
import static Utility.Base.wait;

public class MISPage {
    private final By MisTab = By.xpath("//span[normalize-space(text())='MIS']");
    private final By ExceptionButton = By.xpath("//span[normalize-space()='Exception Dashboard']");
    private final By ExceptionDashboardTitle = By.xpath("//h3[normalize-space(text())='Exception Dashboard']");
    private final By MasterTab = By.xpath("//span[normalize-space(text())='Master']");
    private final By ConsumerLink = By.xpath("//a[@id='menu_40']//span[contains(text(),'Consumer')]");
    private final By ValidationLink = By.xpath("//a[@id='menu_41']//span[contains(text(),'Validation')]");
    private final By ConsumerTitle = By.xpath("//h3[normalize-space(text())='Consumers Detail']");
    private final By ValidationTitle = By.xpath("//h3[normalize-space(text())='Validation Master Details']");
    private final By TariffLink = By.xpath("//a[@id='menu_28']//span[contains(text(),'Tariff')]");
    private final By TariffTitle = By.xpath("//h3[normalize-space(text())='Tariff Master Details']");
    private final By TDPDLink = By.xpath("//a[@id='menu_25']//span[contains(text(),'TDPD')]");
    private final By TDPDTitle = By.xpath("//h3[normalize-space(text())='TDPD Master Details']");
//    private final By UnmappedLink = By.xpath("//a[@id='menu_43']//span[contains(text(),'UnMappedMeter')]");
    private final By UnmappedLink = By.xpath("//span[normalize-space(text())='UnMapped Meter']");
    private final By UnmappedTitle = By.xpath("//h3[normalize-space(text())='UnMapped Meter Details']");
    private final By EventLink = By.xpath("//a[@id='menu_42']//span[contains(text(),'Event')]");
    private final By EventTitle = By.xpath("//h3[normalize-space(text())='Event Master Details']");
    private final By AnalysisLink = By.xpath("//span[normalize-space(text())='Analysis Reports']");
    private final By AnalysisTitle = By.xpath("//h3[normalize-space(text())='Analysis Report']");
    private final By viewButton=By.id("btnSearchCE");
    private final By ValidationLink2 = By.xpath("//a[@id='menu_73']//span[contains(text(),'Validation')]");
    private final By ValidationTitle2 = By.xpath("//h3[normalize-space(text())='Validation Report']");
    Actions actions = new Actions(driver);

    public void clickMISTab() throws InterruptedException {
//             actions.moveToElement(driver.findElement(MisTab)).click().perform();
              new org.openqa.selenium.interactions.Actions(driver)
                    .moveToElement(driver.findElement(By.xpath("(//a[@data-href='#']//i)[1]")))
                    .perform();
            Thread.sleep(1000);
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@id='menu_44']"))).click();
    }

    public void clickExceptionDashboardLink() {
        wait.until(ExpectedConditions.elementToBeClickable(ExceptionButton)).click();
    }
    public void checkExceptionDashboardPage()
    {
        wait.until(ExpectedConditions.elementToBeClickable(ExceptionDashboardTitle)).click();
    }
    public void clickMasterTab()
    {
        wait.until(ExpectedConditions.elementToBeClickable(MasterTab)).click();
    }
    public void clickConsumerlink()
    {
        wait.until(ExpectedConditions.elementToBeClickable(ConsumerLink)).click();
    }
    public void clickValidationlink()
    {
        wait.until(ExpectedConditions.elementToBeClickable(ValidationLink)).click();
    }
    public void clickOnViewButton() {
        wait.until(ExpectedConditions.elementToBeClickable(viewButton)).click();
    }
    public void checkConsumerPage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ConsumerTitle)).isDisplayed();
    }
    public void checkValidationPage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ValidationTitle)).isDisplayed();
    }
    public void fillBPID(String number) {
        WebElement bpidField = driver.findElement(By.xpath("(//label[normalize-space(text())='BP ID']/following::input)[1]"));
        bpidField.clear();
        bpidField.sendKeys(number);
    }
    public void clickOnSearchButton() {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']"))).click();
    }
    public void clickonSearchButton() {
        wait.until(ExpectedConditions.elementToBeClickable(By.id("searchButton"))).click();
    }
    public void clickonSearchButton1() {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space(text())='Search']"))).click();
    }
    public void clickTariffLink() {
        wait.until(ExpectedConditions.elementToBeClickable(TariffLink)).click();
    }
    public void checkTariffPage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(TariffTitle)).isDisplayed();
    }
    public void clickTDPDLink() {
        wait.until(ExpectedConditions.elementToBeClickable(TDPDLink)).click();
    }
    public void checkTDPDPage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(TDPDTitle)).isDisplayed();
    }
    public void clickUnmappedLink() {
        wait.until(ExpectedConditions.elementToBeClickable(UnmappedLink)).click();
    }
    public void checkUnmappedPage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(UnmappedTitle)).isDisplayed();
}
public void clickEventLink() {
        wait.until(ExpectedConditions.elementToBeClickable(EventLink)).click();
    }
    public void checkEventPage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(EventTitle)).isDisplayed();
    }
public void clickAnalysisLink() {
        wait.until(ExpectedConditions.elementToBeClickable(AnalysisLink)).click();
    }
    public void checkAnalysisPage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(AnalysisTitle)).isDisplayed();
    }
public void clickOnnewViewButton() {
        wait.until(ExpectedConditions.elementToBeClickable(By.id("viewValidationRecords"))).click();
    }

public void clickValidationlink2() {
        wait.until(ExpectedConditions.elementToBeClickable(ValidationLink2)).click();
    }
    public void checkValidationPage2() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ValidationTitle2)).isDisplayed();
    }
    public void fillUnmappedMeter(String number) {
        WebElement misidField = driver.findElement(By.id("searchmsn"));
        misidField.clear();
        misidField.sendKeys(number);

    }
}