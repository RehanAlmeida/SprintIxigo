package com.setup;

import com.utils.ExtentManager;
import com.utils.Screenshots;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

/**
 * Base Setup Driver class for WebDriver initialization and teardown
 * All test classes will extend this class
 */
public class SetupDriver {
    
    protected static WebDriver driver;
    protected static WebDriverWait wait;
    protected static Properties profileData;
    
    @BeforeSuite
    public void beforeSuite() {
        // Initialize ExtentReports
        ExtentManager.getInstance();
        System.out.println("═══════════════════════════════════════════════════");
        System.out.println("    🚀 IXIGO AUTOMATION TEST SUITE STARTED");
        System.out.println("═══════════════════════════════════════════════════");
        
        // Load profile data properties
        loadProfileData();
    }
    
    @BeforeClass
    public void setUp() {
        // Read browser from properties file
        String browser = profileData.getProperty("browser", "chrome");
        String baseUrl = profileData.getProperty("base.url");
        
        // Initialize WebDriver based on browser
        System.out.println("\n→ Initializing " + browser + " browser...");
        initializeDriver(browser);
        
        // Set timeouts
        int implicitWait = Integer.parseInt(profileData.getProperty("implicit.wait", "10"));
        int pageLoadTimeout = Integer.parseInt(profileData.getProperty("page.load.timeout", "30"));
        
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(pageLoadTimeout));
        
        // Initialize WebDriverWait
        int explicitWait = Integer.parseInt(profileData.getProperty("explicit.wait", "15"));
        wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
        
        // Maximize window
        driver.manage().window().maximize();
        
        // Navigate to base URL
        System.out.println("→ Navigating to: " + baseUrl);
        driver.get(baseUrl);
        
        System.out.println("✓ Browser initialized successfully\n");
    }
    
    private void initializeDriver(String browser) {
        ChromeOptions chromeOptions = new ChromeOptions();
        
        switch (browser.toLowerCase()) {
            case "chrome":
                chromeOptions.addArguments("--start-maximized");
                chromeOptions.addArguments("--disable-notifications");
                chromeOptions.addArguments("--disable-popup-blocking");
                if (Boolean.parseBoolean(profileData.getProperty("headless", "false"))) {
                    chromeOptions.addArguments("--headless");
                }
                driver = new ChromeDriver(chromeOptions);
                break;
                
            case "firefox":
                driver = new FirefoxDriver();
                break;
                
            case "edge":
                driver = new EdgeDriver();
                break;
                
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
    }
    
    private void loadProfileData() {
        profileData = new Properties();
        try {
            String propertyFilePath = "src/test/resources/PropertyData/ProfileData.properties";
            FileInputStream fis = new FileInputStream(propertyFilePath);
            profileData.load(fis);
            fis.close();
            System.out.println("✓ Configuration loaded successfully");
        } catch (IOException e) {
            System.err.println("✗ Failed to load configuration file");
            e.printStackTrace();
        }
    }
    
    @AfterMethod
    public void afterMethod(ITestResult result) {
        // Capture screenshot on failure
        if (result.getStatus() == ITestResult.FAILURE) {
            String screenshotPath = Screenshots.captureScreenshot(driver, result.getName());
            System.out.println("📸 Screenshot captured: " + screenshotPath);
        }
    }
    
    @AfterClass
    public void tearDown() {
        if (driver != null) {
            System.out.println("\n→ Closing browser...");
            driver.quit();
            System.out.println("✓ Browser closed successfully");
        }
    }
    
    @AfterSuite
    public void afterSuite() {
        // Flush ExtentReports
        ExtentManager.flush();
        System.out.println("\n═══════════════════════════════════════════════════");
        System.out.println("    ✅ TEST SUITE EXECUTION COMPLETED");
        System.out.println("    📊 Report: Target/ExtentReport/Report.html");
        System.out.println("═══════════════════════════════════════════════════\n");
    }
    
    // Getter methods
    public WebDriver getDriver() {
        return driver;
    }
    
    public static WebDriverWait getWait() {
        return wait;
    }
    
    public static Properties getProfileData() {
        return profileData;
    }
}