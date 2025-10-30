package org.AGCL.stepDefs;

import Utility.Base;
import Utility.ExtentManager;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import io.cucumber.java.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.IOException;

import static Utility.Base.captureScreenshot;
import static Utility.Base.driver;

public class Hooks {

    private static ExtentReports extent = ExtentManager.getInstance();
    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    @BeforeAll
    public static void beforeAll() {
        System.out.println("--- Starting Test Suite: Initializing Browser ---");
        Base.initializeBrowser("chrome");
    }
    @Before
    public void setup(Scenario scenario) {

        ExtentTest test = extent.createTest("Scenario: " + scenario.getName());
        extentTest.set(test);
        if (Base.driver != null) {
            Base.driver.manage().deleteAllCookies();
        }

    }

    @AfterStep
    public void addScreenshot(Scenario scenario) {

         try {
             String screenshotPath = captureScreenshot(driver, "step");
             extentTest.get().log(Status.INFO, "Screenshot", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
         } catch (IOException e) {
             e.printStackTrace();
         }
    }

    @After
    public void cleanup(Scenario scenario) {
        if (scenario.isFailed()) {

            try {
                String screenshotPath = captureScreenshot(driver, scenario.getName());
                extentTest.get().fail("Scenario Failed", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());

                final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "FailedStepScreenshot");

            } catch (IOException e) {
                e.printStackTrace();
            }
            extentTest.get().log(Status.FAIL, "Test Scenario Failed: " + scenario.getName());
        } else {
            extentTest.get().log(Status.PASS, "Test Scenario Passed: " + scenario.getName());
        }

    }
    @AfterAll
    public static void afterAll() {
        System.out.println("--- Test Suite Finished: Flushing Report and Closing Browser ---");
           if (extent != null) {
            extent.flush();
        }
          Base.tearDown();
    }
}