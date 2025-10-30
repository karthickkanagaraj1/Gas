package org.AGCL.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import static Utility.Base.wait;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;


    private final By usernameInput = By.xpath("//input[@id='Input_Username' or @name='Username']");
    private final By passwordInput = By.id("txtPassword");
    private final By loginButton = By.xpath("//button[@name='Login' or @type='submit']");
    private final By homeLink = By.xpath("//span[normalize-space(text())='Home']");
    private final By errorMessage = By.xpath("//div[normalize-space(text())='Please enter a valid username.']");


    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterUsername(String user) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput)).sendKeys(user);
    }

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput)).sendKeys(password);
    }

    public void waitForCaptchaInput() {
        System.out.println("Please fill in the CAPTCHA manually. Waiting for 12 seconds...");
        try {
            Thread.sleep(12000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void clickLoginButton() {
        waitForCaptchaInput();
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    public boolean checkHomeLink() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(homeLink)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String getErrorMessage() {
        try {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText();
        } catch (TimeoutException e) {
            return "";
        }
    }


    }
