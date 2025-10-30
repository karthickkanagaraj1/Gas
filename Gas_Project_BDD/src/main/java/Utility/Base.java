package Utility;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;

public class Base {
    public static WebDriver driver;
    public static WebDriverWait wait;
    public static String downloadFilePath;
    public static String propertiesFilePath;
    protected static JavascriptExecutor js;

    public static void setupPaths() {
        downloadFilePath = System.getProperty("user.dir") + File.separator + "downloads";
        propertiesFilePath = System.getProperty("user.dir") + File.separator + "TestData" + File.separator + "Data.properties";
        createDownloadDirectory();
    }

    public static void createDownloadDirectory() {
        File downloadDir = new File(downloadFilePath);
        if (!downloadDir.exists()) {
            downloadDir.mkdirs();
        }
    }

    public static void initializeBrowser(String browserName) {
        setupPaths();
        try {
            switch (browserName.toLowerCase()) {
                case "chrome":
                    WebDriverManager.chromedriver().setup();
                    ChromeOptions options = new ChromeOptions();
                    options.addArguments("--start-maximized");
                    options.addArguments("--disable-notifications");
                    options.addArguments("--ignore-certificate-errors");

                    Map<String, Object> prefs = new HashMap<>();
                    prefs.put("download.default_directory", downloadFilePath);
                    prefs.put("download.prompt_for_download", false);
                    options.setExperimentalOption("prefs", prefs);

                    driver = new ChromeDriver(options);
                    break;
                case "firefox":
                    WebDriverManager.firefoxdriver().setup();
                    driver = new FirefoxDriver();
                    break;
                case "edge":
                    WebDriverManager.edgedriver().setup();
                    driver = new EdgeDriver();
                    break;
                default:
                    throw new IllegalArgumentException("Browser " + browserName + " is not supported.");
            }
            js = (JavascriptExecutor) driver;
            setupBrowserConfig();
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize browser: " + e.getMessage());
        }
    }

    protected static void setupBrowserConfig() {
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

        public static String captureScreenshot(WebDriver driver, String screenshotName) throws IOException {
        String dateName = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String screenshotDir = System.getProperty("user.dir") + "/test-output/screenshots/";

        File directory = new File(screenshotDir);
        if (!directory.exists()) {
            directory.mkdirs();
        }
        File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String destination = screenshotDir + screenshotName + "_" + dateName + ".png";
        FileUtils.copyFile(scrFile, new File(destination));

        return destination;
    }

    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }


    public String getPropertyValue(String propertyKey) {
        Properties properties = new Properties();
        try (FileInputStream fis = new FileInputStream(propertiesFilePath)) {
            properties.load(fis);
            return properties.getProperty(propertyKey);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}