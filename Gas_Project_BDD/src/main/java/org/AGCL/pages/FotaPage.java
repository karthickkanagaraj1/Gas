package org.AGCL.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static Utility.Base.driver;
import static Utility.Base.wait;

public class FotaPage {
    private final By FotaTab = By.xpath("//a[@id='menu_24']");
private final By FotaCreateSubTab = By.xpath("(//span[normalize-space(text())='Create'])[2]");
private final By CreateTitle = By.xpath("//h3[normalize-space(text())='FOTA Batch Creation']");
private final By FotaApproveSubTab = By.xpath("(//span[normalize-space(text())='Approve'])[2]");
private final By ApproveTitle = By.xpath("//h3[normalize-space(text())='FOTA Batch Approve']");
private final By FotaFileuploadSubTab = By.xpath("//span[normalize-space(text())='File Upload']");
private final By FotaFileuploadTitle = By.xpath("//h3[normalize-space(text())='FOTA File Upload']");


    Actions actions = new Actions(driver);

    public void clickFotaTab() {
        actions.moveToElement(driver.findElement(FotaTab)).perform();
        wait.until(ExpectedConditions.elementToBeClickable(FotaTab)).click();
    }

    public void clickFotaCreateSubTab() {

        wait.until(ExpectedConditions.elementToBeClickable(FotaCreateSubTab)).click();
    }

    public void checkFotaCreatePage() {
        {

            wait.until(ExpectedConditions.visibilityOfElementLocated(CreateTitle)).isDisplayed();
        }
    }

    public void clickFotaApproveSubTab() {
             wait.until(ExpectedConditions.elementToBeClickable(FotaApproveSubTab)).click();
    }

    public void checkFotaApprovePage() {
            wait.until(ExpectedConditions.visibilityOfElementLocated(ApproveTitle)).isDisplayed();

    }

    public void clickFotaFileuploadSubTab() {
              wait.until(ExpectedConditions.elementToBeClickable(FotaFileuploadSubTab)).click();
    }

    public void checkFotaFileuploadPage() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(FotaFileuploadTitle)).isDisplayed();
    }
}
