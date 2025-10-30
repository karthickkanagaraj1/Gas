package org.AGCL.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static Utility.Base.driver;
import static Utility.Base.wait;

public class CommandsPage {
    Actions actions = new Actions(driver);

    private final By createTittle = By.xpath("//h3[normalize-space()='Batch Creation']");
    private final By CreateTab = By.xpath("//a[@id='menu_87']//span[contains(text(),'Create')]");
    private final By viewButton = By.xpath("//button[@id='viewButton']");
    private final By commandTab = By.xpath("//a[@id='menu_86']");
    private final By ApproveTab = By.xpath("//a[@id='menu_88']//span[contains(text(),'Approve')]");
    private final By approveTittle = By.xpath("//h3[normalize-space(text())='Batch Approve']");
    private final By StatusTab = By.xpath("//span[normalize-space()='Status']");
    private final By StatusTitle = By.xpath("//h3[normalize-space()='Command Status']");
    private final By OndemandTab = By.xpath("//span[normalize-space()='On Demand']");
    private final By OndemandTitle = By.xpath("//h3[normalize-space()='OnDemand']");

public void clickCreateCommandTab() {
    wait.until(ExpectedConditions.elementToBeClickable(CreateTab)).click();
}

    public void checkCreateTitle() {
        {
            wait.until(ExpectedConditions.visibilityOfElementLocated(createTittle)).isDisplayed();
        }
    }

    public void clickViewbutton() {
        wait.until(ExpectedConditions.elementToBeClickable(viewButton)).click();
    }

    public void clickCommandTab() {
    wait.until(ExpectedConditions.elementToBeClickable(commandTab)).click();
    }

    public void clickApproveCommandTab() {
                wait.until(ExpectedConditions.elementToBeClickable(ApproveTab)).click();
    }

    public void checkApproveTitle() {
        {
            wait.until(ExpectedConditions.visibilityOfElementLocated(approveTittle)).isDisplayed();
        }
    }

    public void clickStatusCommandTab() {
    wait.until(ExpectedConditions.elementToBeClickable(StatusTab)).click();
    }

    public void checkStatusTitle() {

            wait.until(ExpectedConditions.visibilityOfElementLocated(StatusTitle)).isDisplayed();

    }

    public void clickOndemandTab() {
    wait.until(ExpectedConditions.elementToBeClickable(OndemandTab)).click();
    }

    public void checkOndemandTitle() {
            wait.until(ExpectedConditions.visibilityOfElementLocated(OndemandTitle)).isDisplayed();

    }
}
