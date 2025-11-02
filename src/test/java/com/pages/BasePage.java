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
 * BasePage - Parent class for all Page Objects
 * Contains common methods used across all pages
 */
public class BasePage extends SetupDriver {
    
    protected WebDriver driver;
    protected WebDriverWait wait;
    
    // Constructor
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }
    
    // ==================== COMMON PAGE METHODS ====================
    
    /**
     * Close popup if it appears on page load
     */
    public void closePopupIfPresent() {
        try {
            Thread.sleep(2000);
            // Try multiple strategies to close popup
            try {
                WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector(".modal-close, .close-button, button[aria-label='Close']")));
                closeBtn.click();
                System.out.println("✓ Popup closed using close button");
            } catch (Exception e) {
                // Try clicking on backdrop
                WebElement backdrop = driver.findElement(By.cssSelector(".modal-backdrop, .overlay"));
                backdrop.click();
                System.out.println("✓ Popup closed by clicking backdrop");
            }
            Thread.sleep(1000);
        } catch (Exception e) {
            System.out.println("ℹ No popup found or already closed");
        }
    }
    
    /**
     * Wait for element to be visible
     */
    protected WebElement waitForVisibility(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }
    
    /**
     * Wait for element to be clickable
     */
    protected WebElement waitForClickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }
    
    /**
     * Click element with wait
     */
    protected void clickElement(WebElement element) {
        waitForClickable(element).click();
    }
    
    /**
     * Enter text with wait
     */
    protected void enterText(WebElement element, String text) {
        waitForVisibility(element).clear();
        element.sendKeys(text);
    }
    
    /**
     * Get text from element
     */
    protected String getElementText(WebElement element) {
        return waitForVisibility(element).getText();
    }
    
    /**
     * Check if element is displayed
     */
    protected boolean isElementDisplayed(WebElement element) {
        try {
            return waitForVisibility(element).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Scroll to element
     */
    protected void scrollToElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }
    
    /**
     * Scroll to bottom of page
     */
    protected void scrollToBottom() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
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
    public String getCurrentUrl() {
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
            e.printStackTrace();
        }
    }
    
    /**
     * Refresh page
     */
    protected void refreshPage() {
        driver.navigate().refresh();
    }
    
    /**
     * Navigate back
     */
    protected void navigateBack() {
        driver.navigate().back();
    }
    
    /**
     * Get driver instance
     */
    public WebDriver getDriver() {
        return this.driver;
    }
}