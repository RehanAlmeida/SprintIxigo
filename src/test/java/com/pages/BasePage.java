package com.pages;

import com.setup.SetupDriver;
import com.utils.Screenshots;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * BasePage - FIXED VERSION
 * Parent class for all Page Objects with common methods
 * Popup handling removed from constructor
 */
public class BasePage extends SetupDriver {
    
    protected WebDriver driver;
    protected WebDriverWait wait;
    
    // Constructor
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
        // DO NOT close popup here - it's handled in test setup
    }
    
    // ==================== COMMON PAGE METHODS ====================
    
    /**
     * Close popup if present (can be called manually if needed)
     */
    public void closePopupIfPresent() {
        try {
            Thread.sleep(2000);
            
            // Multiple strategies
            try {
                WebElement closeBtn = driver.findElement(
                    By.cssSelector(".c-pointer.flex.absolute.top-4.right-4"));
                closeBtn.click();
                System.out.println("✓ Popup closed");
                Thread.sleep(1000);
            } catch (Exception e) {
                // Popup already closed or not present
                System.out.println("ℹ No popup to close");
            }
        } catch (Exception e) {
            // Ignore
        }
    }
    
    /**
     * Wait for element to be visible
     */
    protected WebElement waitForVisibility(WebElement element) {
        try {
            return wait.until(ExpectedConditions.visibilityOf(element));
        } catch (Exception e) {
            throw e;
        }
    }
    
    /**
     * Wait for element to be clickable
     */
    protected WebElement waitForClickable(WebElement element) {
        try {
            return wait.until(ExpectedConditions.elementToBeClickable(element));
        } catch (Exception e) {
            throw e;
        }
    }
    
    /**
     * Click element with wait
     */
    protected void clickElement(WebElement element) {
        try {
            waitForClickable(element).click();
        } catch (Exception e) {
            // Fallback: JavaScript click
            try {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].click();", element);
            } catch (Exception ex) {
                throw e;
            }
        }
    }
    
    /**
     * Enter text with wait
     */
    protected void enterText(WebElement element, String text) {
        try {
            waitForVisibility(element).clear();
            element.sendKeys(text);
        } catch (Exception e) {
            throw e;
        }
    }
    
    /**
     * Get text from element
     */
    protected String getElementText(WebElement element) {
        try {
            return waitForVisibility(element).getText();
        } catch (Exception e) {
            return "";
        }
    }
    
    /**
     * Check if element is displayed
     */
    protected boolean isElementDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Scroll to element
     */
    protected void scrollToElement(WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", element);
            Thread.sleep(500);
        } catch (Exception e) {
            // Ignore
        }
    }
    
    /**
     * Scroll to bottom of page
     */
    protected void scrollToBottom() {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
            Thread.sleep(1000);
        } catch (Exception e) {
            // Ignore
        }
    }
    
    /**
     * Take screenshot
     */
    protected void takeScreenshot(String screenshotName) {
        Screenshots.captureScreenshot(driver, screenshotName);
    }
    
    /**
     * Get current URL
     */
    protected String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
    
    /**
     * Get page title
     */
    protected String getPageTitle() {
        return driver.getTitle();
    }
    
    /**
     * Wait for page load
     */
    protected void waitForPageLoad() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            // Ignore
        }
    }
    
    /**
     * Refresh page
     */
    protected void refreshPage() {
        driver.navigate().refresh();
        waitForPageLoad();
    }
    
    /**
     * Navigate back
     */
    protected void navigateBack() {
        driver.navigate().back();
        waitForPageLoad();
    }
    
    /**
     * Get driver instance
     */
    public WebDriver getDriver() {
        return this.driver;
    }
}