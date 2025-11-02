package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.util.List;

/**
 * HomePage - Page Object for Ixigo Home Page
 * Contains all elements and methods for Home Page operations
 */
public class HomePage extends BasePage {
    
    // ==================== PAGE ELEMENTS ====================
    
    // Logo
    @FindAll({
        @FindBy(id = "logo"),
        @FindBy(className = "logo"),
        @FindBy(css = ".header-logo")
    })
    private WebElement logo;
    
    // Login/Profile Button
    @FindAll({
        @FindBy(css = ".user-login"),
        @FindBy(xpath = "//button[contains(text(),'Login')]"),
        @FindBy(className = "login-btn")
    })
    private WebElement loginButton;
    
    // Navigation Tabs
    @FindBy(linkText = "Flights")
    private WebElement flightsTab;
    
    @FindBy(linkText = "Hotels")
    private WebElement hotelsTab;
    
    @FindBy(linkText = "Trains")
    private WebElement trainsTab;
    
    @FindBy(linkText = "Bus")
    private WebElement busTab;
    
    @FindBy(partialLinkText = "Offer")
    private WebElement offersTab;
    
    @FindBy(partialLinkText = "Customer")
    private WebElement customerServiceTab;
    
    // Search Elements
    @FindAll({
        @FindBy(id = "departFrom"),
        @FindBy(name = "from"),
        @FindBy(css = ".from-input")
    })
    private WebElement fromCityInput;
    
    @FindAll({
        @FindBy(id = "goingTo"),
        @FindBy(name = "to"),
        @FindBy(css = ".to-input")
    })
    private WebElement toCityInput;
    
    @FindBy(className = "date-picker")
    private WebElement datePicker;
    
    @FindBys({
        @FindBy(tagName = "button"),
        @FindBy(className = "search-btn")
    })
    private WebElement searchButton;
    
    // Banner and Quick Links
    @FindBy(css = ".banner-image")
    private List<WebElement> bannerImages;
    
    @FindAll({
        @FindBy(className = "quick-link"),
        @FindBy(css = ".footer-links a")
    })
    private List<WebElement> quickLinks;
    
    // ==================== CONSTRUCTOR ====================
    
    public HomePage(WebDriver driver) {
        super(driver);
    }
    
    // ==================== PAGE METHODS ====================
    
    /**
     * Verify home page is loaded
     */
    public boolean isHomePageLoaded() {
        return isElementDisplayed(logo) && isElementDisplayed(loginButton);
    }
    
    /**
     * Get page title
     */
    public String getHomePageTitle() {
        return getPageTitle();
    }
    
    /**
     * Get current URL
     */
    public String getHomePageUrl() {
        return getCurrentUrl();
    }
    
    /**
     * Click on Login button
     */
    public void clickLoginButton() {
        System.out.println("→ Clicking Login button");
        clickElement(loginButton);
        waitForPageLoad();
        takeScreenshot("HomePage_LoginClick");
    }
    
    /**
     * Click on Offers tab
     */
    public void clickOffersTab() {
        System.out.println("→ Navigating to Offers page");
        clickElement(offersTab);
        waitForPageLoad();
        takeScreenshot("HomePage_OffersClick");
    }
    
    /**
     * Click on Customer Service tab
     */
    public void clickCustomerServiceTab() {
        System.out.println("→ Navigating to Customer Service page");
        clickElement(customerServiceTab);
        waitForPageLoad();
        takeScreenshot("HomePage_CustomerServiceClick");
    }
    
    /**
     * Click on Flights tab
     */
    public void clickFlightsTab() {
        System.out.println("→ Clicking Flights tab");
        clickElement(flightsTab);
        waitForPageLoad();
    }
    
    /**
     * Click on Hotels tab
     */
    public void clickHotelsTab() {
        System.out.println("→ Clicking Hotels tab");
        clickElement(hotelsTab);
        waitForPageLoad();
    }
    
    /**
     * Click on Trains tab
     */
    public void clickTrainsTab() {
        System.out.println("→ Clicking Trains tab");
        clickElement(trainsTab);
        waitForPageLoad();
    }
    
    /**
     * Click on Bus tab
     */
    public void clickBusTab() {
        System.out.println("→ Clicking Bus tab");
        clickElement(busTab);
        waitForPageLoad();
    }
    
    /**
     * Search for flights
     */
    public void searchFlights(String from, String to) {
        System.out.println("→ Searching flights from " + from + " to " + to);
        enterText(fromCityInput, from);
        enterText(toCityInput, to);
        clickElement(datePicker);
        // Additional date selection logic can be added here
        clickElement(searchButton);
        waitForPageLoad();
        takeScreenshot("HomePage_FlightSearch");
    }
    
    /**
     * Get banner images count
     */
    public int getBannerImagesCount() {
        return bannerImages.size();
    }
    
    /**
     * Check if banners are displayed
     */
    public boolean areBannersDisplayed() {
        return !bannerImages.isEmpty() && isElementDisplayed(bannerImages.get(0));
    }
    
    /**
     * Get quick links count
     */
    public int getQuickLinksCount() {
        return quickLinks.size();
    }
    
    /**
     * Check if quick links are displayed
     */
    public boolean areQuickLinksDisplayed() {
        return !quickLinks.isEmpty() && 
               quickLinks.stream().allMatch(this::isElementDisplayed);
    }
    
    /**
     * Verify logo is displayed
     */
    public boolean isLogoDisplayed() {
        return isElementDisplayed(logo);
    }
    
    /**
     * Verify all navigation elements are present
     */
    public boolean validateNavigationElements() {
        return isElementDisplayed(flightsTab) &&
               isElementDisplayed(hotelsTab) &&
               isElementDisplayed(trainsTab) &&
               isElementDisplayed(busTab) &&
               isElementDisplayed(offersTab);
    }
    
    /**
     * Complete validation of home page
     */
    public boolean validateHomePage() {
        System.out.println("→ Validating Home Page elements");
        boolean isValid = isLogoDisplayed() && 
                         validateNavigationElements() &&
                         isElementDisplayed(loginButton);
        
        if (isValid) {
            System.out.println("✓ Home Page validation successful");
        } else {
            System.out.println("✗ Home Page validation failed");
        }
        return isValid;
    }
}