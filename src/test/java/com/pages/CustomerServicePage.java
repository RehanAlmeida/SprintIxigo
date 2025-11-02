package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.util.List;

/**
 * CustomerServicePage - Page Object for Ixigo Customer Service Page
 * Contains all elements and methods for Customer Service operations
 */
public class CustomerServicePage extends BasePage {
    
    // ==================== PAGE ELEMENTS ====================
    
    // Page Heading
    @FindAll({
        @FindBy(tagName = "h1"),
        @FindBy(css = ".page-heading"),
        @FindBy(className = "cs-heading")
    })
    private WebElement pageHeading;
    
    // Quick Guide Categories
    @FindBy(className = "quick-guide-category")
    private List<WebElement> quickGuideCategories;
    
    @FindBy(xpath = "//p[text()='Account Settings']")
    private WebElement accountCategory;
    
    @FindBy(linkText = "Ixigo Assured")
    private WebElement ixigoAssuredCategory;
    
    @FindBy(linkText = "Train Bookings")
    private WebElement trainBookingsCategory;
    
    @FindBy(linkText = "Flight Bookings")
    private WebElement flightBookingsCategory;
    
    @FindBy(linkText = "Hotel Bookings")
    private WebElement hotelBookingsCategory;
    
    // Support Sidebar
    @FindAll({
        @FindBy(css = ".support-sidebar"),
        @FindBy(className = "help-sidebar"),
        @FindBy(id = "supportSidebar")
    })
    private WebElement supportSidebar;
    
    @FindBy(css = ".close-sidebar")
    private WebElement closeSidebarButton;
    
    // Articles/Questions in Sidebar
    @FindBy(css = ".article-item")
    private List<WebElement> sidebarArticles;
    
    @FindBy(css = ".dropdown-arrow")
    private List<WebElement> dropdownArrows;
    
    // Expanded Article Content
    @FindBy(css = ".article-content")
    private List<WebElement> articleContents;
    
    // Feedback Buttons
    @FindBy(css = ".thumbs-up")
    private List<WebElement> thumbsUpButtons;
    
    @FindBy(css = ".thumbs-down")
    private List<WebElement> thumbsDownButtons;
    
    @FindBys({
        @FindBy(className = "feedback-btn"),
        @FindBy(tagName = "button")
    })
    private List<WebElement> feedbackButtons;
    
    // Feedback Indication
    @FindAll({
        @FindBy(css = ".feedback-success"),
        @FindBy(className = "feedback-message")
    })
    private WebElement feedbackMessage;
    
    // Default FAQs Section
    @FindBy(css = ".default-faqs")
    private WebElement defaultFaqsSection;
    
    @FindBy(css = ".faq-item")
    private List<WebElement> faqItems;
    
    @FindBy(css = ".faq-question")
    private List<WebElement> faqQuestions;
    
    @FindBy(css = ".faq-answer")
    private List<WebElement> faqAnswers;
    
    // Search Box
    @FindAll({
        @FindBy(id = "searchHelp"),
        @FindBy(css = ".search-help-input"),
        @FindBy(name = "helpSearch")
    })
    private WebElement searchHelpInput;
    
    // ==================== CONSTRUCTOR ====================
    
    public CustomerServicePage(WebDriver driver) {
        super(driver);
    }
    
    // ==================== PAGE METHODS ====================
    
    /**
     * Check if Customer Service page is displayed
     */
    public boolean isCustomerServicePageDisplayed() {
        System.out.println("→ Validating Customer Service page display");
        boolean isDisplayed = isElementDisplayed(pageHeading);
        if (isDisplayed) {
            System.out.println("✓ Customer Service page displayed");
        }
        return isDisplayed;
    }
    
    /**
     * Get page heading
     */
    public String getPageHeading() {
        return getElementText(pageHeading);
    }
    
    /**
     * TC_CS_01: Get quick guide categories count
     */
    public int getQuickGuideCategoriesCount() {
        System.out.println("→ Counting Quick Guide categories");
        int count = quickGuideCategories.size();
        System.out.println("✓ Found " + count + " Quick Guide categories");
        return count;
    }
    
    /**
     * TC_CS_01: Click on Account category
     */
    public void clickAccountCategory() {
        System.out.println("→ Clicking on Account category");
        clickElement(accountCategory);
        waitForPageLoad();
        takeScreenshot("CS_AccountCategory");
    }
    
    /**
     * TC_CS_01: Click on Ixigo Assured category
     */
    public void clickIxigoAssuredCategory() {
        System.out.println("→ Clicking on Ixigo Assured category");
        clickElement(ixigoAssuredCategory);
        waitForPageLoad();
        takeScreenshot("CS_IxigoAssuredCategory");
    }
    
    /**
     * TC_CS_01: Click on Train Bookings category
     */
    public void clickTrainBookingsCategory() {
        System.out.println("→ Clicking on Train Bookings category");
        clickElement(trainBookingsCategory);
        waitForPageLoad();
        takeScreenshot("CS_TrainBookingsCategory");
    }
    
    /**
     * TC_CS_01: Click on Flight Bookings category
     */
    public void clickFlightBookingsCategory() {
        System.out.println("→ Clicking on Flight Bookings category");
        clickElement(flightBookingsCategory);
        waitForPageLoad();
        takeScreenshot("CS_FlightBookingsCategory");
    }
    
    /**
     * TC_CS_01: Click on Hotel Bookings category
     */
    public void clickHotelBookingsCategory() {
        System.out.println("→ Clicking on Hotel Bookings category");
        clickElement(hotelBookingsCategory);
        waitForPageLoad();
        takeScreenshot("CS_HotelBookingsCategory");
    }
    
    /**
     * TC_CS_01: Click on Quick Guide category by name
     */
    public void clickQuickGuideCategory(String categoryName) {
        System.out.println("→ Clicking on Quick Guide category: " + categoryName);
        for (WebElement category : quickGuideCategories) {
            if (getElementText(category).equalsIgnoreCase(categoryName)) {
                clickElement(category);
                waitForPageLoad();
                break;
            }
        }
    }
    
    /**
     * TC_CS_01: Check if support sidebar is displayed
     */
    public boolean isSupportSidebarDisplayed() {
        System.out.println("→ Checking if support sidebar is displayed");
        boolean displayed = isElementDisplayed(supportSidebar);
        if (displayed) {
            System.out.println("✓ Support sidebar displayed");
        }
        return displayed;
    }
    
    /**
     * TC_CS_01: Close support sidebar
     */
    public void closeSupportSidebar() {
        System.out.println("→ Closing support sidebar");
        if (isSupportSidebarDisplayed()) {
            clickElement(closeSidebarButton);
            waitForPageLoad();
            System.out.println("✓ Support sidebar closed");
        }
    }
    
    /**
     * TC_CS_01: Scroll to Default FAQs section
     */
    public void scrollToDefaultFAQs() {
        System.out.println("→ Scrolling to Default FAQs section");
        scrollToElement(defaultFaqsSection);
        takeScreenshot("CS_DefaultFAQs");
    }
    
    /**
     * TC_CS_01: Expand FAQ by index
     */
    public void expandFAQ(int index) {
        System.out.println("→ Expanding FAQ at index: " + index);
        if (index < faqQuestions.size()) {
            clickElement(faqQuestions.get(index));
            waitForPageLoad();
            takeScreenshot("CS_FAQ_Expanded_" + index);
            System.out.println("✓ FAQ expanded successfully");
        }
    }
    
    /**
     * TC_CS_01: Check if FAQ is expanded
     */
    public boolean isFAQExpanded(int index) {
        if (index < faqAnswers.size()) {
            return isElementDisplayed(faqAnswers.get(index));
        }
        return false;
    }
    
    /**
     * TC_CS_02: Expand article in sidebar
     */
    public void expandArticleInSidebar(int index) {
        System.out.println("→ Expanding article at index: " + index);
        if (index < dropdownArrows.size()) {
            clickElement(dropdownArrows.get(index));
            waitForPageLoad();
            takeScreenshot("CS_Article_Expanded_" + index);
            System.out.println("✓ Article expanded");
        }
    }
    
    /**
     * TC_CS_02: Check if article is expanded
     */
    public boolean isArticleExpanded(int index) {
        if (index < articleContents.size()) {
            return isElementDisplayed(articleContents.get(index));
        }
        return false;
    }
    
    /**
     * TC_CS_02: Click thumbs up on article
     */
    public void clickThumbsUp(int index) {
        System.out.println("→ Clicking thumbs up on article: " + index);
        if (index < thumbsUpButtons.size()) {
            clickElement(thumbsUpButtons.get(index));
            waitForPageLoad();
            takeScreenshot("CS_ThumbsUp_" + index);
            System.out.println("✓ Thumbs up clicked");
        }
    }
    
    /**
     * TC_CS_02: Click thumbs down on article
     */
    public void clickThumbsDown(int index) {
        System.out.println("→ Clicking thumbs down on article: " + index);
        if (index < thumbsDownButtons.size()) {
            clickElement(thumbsDownButtons.get(index));
            waitForPageLoad();
            takeScreenshot("CS_ThumbsDown_" + index);
            System.out.println("✓ Thumbs down clicked");
        }
    }
    
    /**
     * TC_CS_02: Check if feedback message is displayed
     */
    public boolean isFeedbackMessageDisplayed() {
        System.out.println("→ Checking feedback message display");
        boolean displayed = isElementDisplayed(feedbackMessage);
        if (displayed) {
            System.out.println("✓ Feedback message displayed");
        }
        return displayed;
    }
    
    /**
     * Get feedback message text
     */
    public String getFeedbackMessage() {
        return getElementText(feedbackMessage);
    }
    
    /**
     * Search in help center
     */
    public void searchHelp(String searchText) {
        System.out.println("→ Searching help: " + searchText);
        enterText(searchHelpInput, searchText);
        waitForPageLoad();
        takeScreenshot("CS_HelpSearch");
    }
    
    /**
     * Get FAQ items count
     */
    public int getFAQItemsCount() {
        return faqItems.size();
    }
    
    /**
     * Get sidebar articles count
     */
    public int getSidebarArticlesCount() {
        return sidebarArticles.size();
    }
    
    /**
     * Validate Customer Service page elements
     */
    public boolean validateCustomerServicePage() {
        System.out.println("→ Validating Customer Service page elements");
        boolean isValid = isCustomerServicePageDisplayed() &&
                         getQuickGuideCategoriesCount() > 0 &&
                         getFAQItemsCount() > 0;
        
        if (isValid) {
            System.out.println("✓ Customer Service page validation successful");
        } else {
            System.out.println("✗ Customer Service page validation failed");
        }
        return isValid;
    }
}