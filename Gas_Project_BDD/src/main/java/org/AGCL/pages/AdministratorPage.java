package org.AGCL.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static Utility.Base.driver;
import static Utility.Base.wait;

public class AdministratorPage {
private final By AdministratorTab = By.xpath("//a[@id='menu_101']");
private final By MenusTab = By.xpath("//span[normalize-space(text())='Menus']");
private final By MenusTitle = By.xpath("//h3[normalize-space(text())='Menu Management']");
private final By EmployeeManagementTab = By.xpath("//span[normalize-space(text())='Employee Management']");
private final By EmploymanagementTitle = By.xpath("//h3[normalize-space(text())='Employees Management']");
private final By LogincreationTab = By.xpath("//span[normalize-space(text())='Login Creation']");
private final By LogincreationTitle = By.xpath("//h3[normalize-space(text())='Login Management']");
private final By PortallogincreationTab = By.xpath("//span[normalize-space(text())='Portal Login Creation']");
private final By PortallogincreationTitle = By.xpath("//h3[normalize-space(text())='Consumer Login creation']");
private final By CustomercontrolTab = By.xpath("//span[normalize-space(text())='Consumer Control']");
private final By CustomercontrolTitle = By.xpath("//h3[normalize-space(text())='Consumer Control']");
private final By HierarchyConfigurationTab = By.xpath("//span[normalize-space(text())='Hierarchy Configuration']");
private final By HierarchyConfigurationTitle = By.xpath("//h3[normalize-space(text())='Organisation Hierarchy Configuration']");

    Actions actions = new Actions(driver);

    public void clickAdministratorTab() {
        actions.moveToElement(driver.findElement(AdministratorTab)).perform();
        wait.until(ExpectedConditions.elementToBeClickable(AdministratorTab)).click();
    }

    public void clickMenusTab() {

        wait.until(ExpectedConditions.elementToBeClickable(MenusTab)).click();
    }

    public void checkMenusTitle() {
        {

            wait.until(ExpectedConditions.visibilityOfElementLocated(MenusTitle)).isDisplayed();
        }
    }
    public void clickEmployeeManagementTab() {

        wait.until(ExpectedConditions.elementToBeClickable(EmployeeManagementTab)).click();
    }

    public void checkEmployeeManagementTitle() {
        {

          wait.until(ExpectedConditions.visibilityOfElementLocated(EmploymanagementTitle)).isDisplayed();
        }
    }

    public void clickLoginCreationTab() {
        wait.until(ExpectedConditions.elementToBeClickable(LogincreationTab)).click();
    }

    public void checkloginCreationTitle() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(LogincreationTitle)).isDisplayed();
    }

    public void clickportalLoginCreationTab() {

        wait.until(ExpectedConditions.elementToBeClickable(PortallogincreationTab)).click();
    }

    public void checkportalloginCreationTitle() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(PortallogincreationTitle)).isDisplayed();
    }

    public void clickCustomerControlTab() {
        wait.until(ExpectedConditions.elementToBeClickable(CustomercontrolTab)).click();
    }

    public void checkCustomerControlTitle() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(CustomercontrolTitle)).isDisplayed();
    }

    public void clickHierarchyConfigurationTab() {

        wait.until(ExpectedConditions.elementToBeClickable(HierarchyConfigurationTab)).click();
    }

    public void checkHierarchyConfigurationTitle() {
          wait.until(ExpectedConditions.visibilityOfElementLocated(HierarchyConfigurationTitle)).isDisplayed();
    }
}
