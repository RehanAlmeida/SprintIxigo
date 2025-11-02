package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.util.List;

/**
 * OffersPage - Page Object for Ixigo Offers Page
 * Contains all elements and methods for Offers Page operations
 */
public class OffersPage extends BasePage {
    
    // ==================== PAGE ELEMENTS ====================
    
    // Page Title/Heading
    @FindAll({
        @FindBy(tagName = "h1"),
        @FindBy(css = ".page-title"),
        @FindBy(className = "offers-heading")
    })
    private WebElement pageHeading;
    
    // Offer Categories
    @FindBy(css = ".offer-category")
    private List<WebElement> offerCategories;
    
    @FindBy(partialLinkText = "Flight")
    private WebElement flightOffersLink;
    
    @FindBy(partialLinkText = "Hotel")
    private WebElement hotelOffersLink;
    
    @FindBy(partialLinkText = "Bus")
    private WebElement busOffersLink;
    
    @FindBy(partialLinkText = "Train")
    private WebElement trainOffersLink;
    
    @FindBy(linkText = "All Offers")
    private WebElement allOffersLink;
    
    // Offer Cards
    @FindBy(className = "offer-card")
    private List<WebElement> offerCards;
    
    @FindBys({
        @FindBy(className = "offer-title"),
        @FindBy(tagName = "h3")
    })
    private List<WebElement> offerTitles;
    
    // Filter Elements
    @FindAll({
        @FindBy(id = "filterBtn"),
        @FindBy(className = "filter-button")
    })
    private WebElement filterButton;
    
    @FindBy(name = "journeyType")
    private WebElement journeyTypeFilter;
    
    @FindBy(name = "bankName")
    private WebElement bankNameFilter;
    
    @FindBy(className = "apply-filter-btn")
    private WebElement applyFilterButton;
    
    // Promo Code Elements
    @FindAll({
        @FindBy(name = "applyCode"),
        @FindBy(id = "promoCode"),
        @FindBy(css = ".promo-input")
    })
    private WebElement promoCodeInput;
    
    @FindBys({
        @FindBy(tagName = "button"),
        @FindBy(className = "apply-btn")
    })
    private WebElement applyCodeButton;
    
    // Copy Code Buttons
    @FindBy(css = ".copy-code-btn")
    private List<WebElement> copyCodeButtons;
    
    // Offer Details Section
    @FindBy(xpath = "//div[contains(@class,'offer-details')]")
    private WebElement offerDetailsSection;
    
    @FindBy(className = "offer-terms")
    private WebElement offerTermsLink;
    
    // Search Offers
    @FindAll({
        @FindBy(id = "searchOffers"),
        @FindBy(css = ".search-offers-input")
    })
    private WebElement searchOffersInput;
    
    // Sort Dropdown
    @FindBy(id = "sortBy")
    private WebElement sortByDropdown;
    
    // Banner
    @FindAll({
        @FindBy(css = ".promo-banner"),
        @FindBy(className = "promotional-banner")
    })
    private List<WebElement> promoBanners;
    
    // ==================== CONSTRUCTOR ====================
    
    public OffersPage(WebDriver driver) {
        super(driver);
    }
    
    // ==================== PAGE METHODS ====================
    
    /**
     * TC_Offers_01: Validate Offers page is displayed
     */
    public boolean isOffersPageDisplayed() {
        System.out.println("→ Validating Offers page display");
        boolean isDisplayed = isElementDisplayed(pageHeading);
        String currentUrl = getCurrentUrl();
        boolean urlContainsOffer = currentUrl.contains("offer") || currentUrl.contains("deals");
        
        if (isDisplayed && urlContainsOffer) {
            System.out.println("✓ Offers page displayed successfully");
            return true;
        }
        System.out.println("✗ Offers page not displayed");
        return false;
    }
    
    /**
     * Get page heading text
     */
    public String getPageHeading() {
        return getElementText(pageHeading);
    }
    
    /**
     * TC_Offers_02: Get offer categories count
     */
    public int getOfferCategoriesCount() {
        System.out.println("→ Counting offer categories");
        int count = offerCategories.size();
        System.out.println("✓ Found " + count + " offer categories");
        return count;
    }
    
    /**
     * TC_Offers_02: Check if offer cards are displayed
     */
    public boolean areOfferCardsDisplayed() {
        System.out.println("→ Checking if offer cards are displayed");
        boolean displayed = !offerCards.isEmpty() && isElementDisplayed(offerCards.get(0));
        if (displayed) {
            System.out.println("✓ Offer cards are displayed");
        }
        return displayed;
    }
    
    /**
     * Get offer cards count
     */
    public int getOfferCardsCount() {
        int count = offerCards.size();
        System.out.println("→ Total offers displayed: " + count);
        return count;
    }
    
    /**
     * TC_Offers_02: Click on Flight Offers
     */
    public void clickFlightOffers() {
        System.out.println("→ Clicking on Flight Offers category");
        clickElement(flightOffersLink);
        waitForPageLoad();
        takeScreenshot("OffersPage_FlightCategory");
    }
    
    /**
     * TC_Offers_02: Click on Hotel Offers
     */
    public void clickHotelOffers() {
        System.out.println("→ Clicking on Hotel Offers category");
        clickElement(hotelOffersLink);
        waitForPageLoad();
        takeScreenshot("OffersPage_HotelCategory");
    }
    
    /**
     * Click on Bus Offers
     */
    public void clickBusOffers() {
        System.out.println("→ Clicking on Bus Offers category");
        clickElement(busOffersLink);
        waitForPageLoad();
    }
    
    /**
     * Click on Train Offers
     */
    public void clickTrainOffers() {
        System.out.println("→ Clicking on Train Offers category");
        clickElement(trainOffersLink);
        waitForPageLoad();
    }
    
    /**
     * Click on All Offers
     */
    public void clickAllOffers() {
        System.out.println("→ Clicking on All Offers");
        clickElement(allOffersLink);
        waitForPageLoad();
    }
    
    /**
     * TC_Offers_02: Select offer category by name
     */
    public void selectOfferCategory(String category) {
        System.out.println("→ Selecting offer category: " + category);
        for (WebElement cat : offerCategories) {
            if (getElementText(cat).equalsIgnoreCase(category)) {
                clickElement(cat);
                waitForPageLoad();
                takeScreenshot("OffersPage_Category_" + category);
                break;
            }
        }
    }
    
    /**
     * TC_Offers_03: Click filter button
     */
    public void clickFilterButton() {
        System.out.println("→ Clicking filter button");
        clickElement(filterButton);
        waitForPageLoad();
    }
    
    /**
     * TC_Offers_03: Apply journey type filter
     */
    public void selectJourneyTypeFilter(String journeyType) {
        System.out.println("→ Selecting journey type: " + journeyType);
        clickElement(journeyTypeFilter);
        WebElement option = driver.findElement(By.xpath("//option[text()='" + journeyType + "']"));
        clickElement(option);
    }
    
    /**
     * TC_Offers_03: Apply bank filter
     */
    public void selectBankFilter(String bankName) {
        System.out.println("→ Selecting bank: " + bankName);
        clickElement(bankNameFilter);
        WebElement option = driver.findElement(By.xpath("//option[text()='" + bankName + "']"));
        clickElement(option);
    }
    
    /**
     * TC_Offers_03: Apply filters
     */
    public void applyFilters(String journeyType, String bankName) {
        System.out.println("→ Applying filters - Journey: " + journeyType + ", Bank: " + bankName);
        selectJourneyTypeFilter(journeyType);
        selectBankFilter(bankName);
        clickElement(applyFilterButton);
        waitForPageLoad();
        takeScreenshot("OffersPage_FiltersApplied");
    }
    
    /**
     * TC_Offers_04: Click on offer card
     */
    public void clickOfferCard(int index) {
        System.out.println("→ Clicking on offer card at index: " + index);
        if (index < offerCards.size()) {
            clickElement(offerCards.get(index));
            waitForPageLoad();
            takeScreenshot("OffersPage_OfferCardClick");
        }
    }
    
    /**
     * TC_Offers_04: Copy offer code
     */
    public void copyOfferCode(int index) {
        System.out.println("→ Copying offer code at index: " + index);
        if (index < copyCodeButtons.size()) {
            clickElement(copyCodeButtons.get(index));
            waitForPageLoad();
            System.out.println("✓ Offer code copied successfully");
            takeScreenshot("OffersPage_CodeCopied");
        }
    }
    
    /**
     * TC_Offers_04: Get offer details
     */
    public String getOfferDetails() {
        System.out.println("→ Retrieving offer details");
        String details = getElementText(offerDetailsSection);
        System.out.println("✓ Offer details retrieved");
        return details;
    }
    
    /**
     * Check if offer details are visible
     */
    public boolean isOfferDetailsVisible() {
        return isElementDisplayed(offerDetailsSection);
    }
    
    /**
     * Apply promo code
     */
    public void applyPromoCode(String code) {
        System.out.println("→ Applying promo code: " + code);
        enterText(promoCodeInput, code);
        clickElement(applyCodeButton);
        waitForPageLoad();
        takeScreenshot("OffersPage_PromoCodeApplied");
    }
    
    /**
     * Search offers
     */
    public void searchOffers(String searchText) {
        System.out.println("→ Searching offers: " + searchText);
        enterText(searchOffersInput, searchText);
        waitForPageLoad();
        takeScreenshot("OffersPage_Search");
    }
    
    /**
     * View offer terms
     */
    public void viewOfferTerms() {
        System.out.println("→ Viewing offer terms");
        clickElement(offerTermsLink);
        waitForPageLoad();
    }
    
    /**
     * Sort offers
     */
    public void sortOffersBy(String sortOption) {
        System.out.println("→ Sorting offers by: " + sortOption);
        clickElement(sortByDropdown);
        WebElement option = driver.findElement(By.xpath("//option[text()='" + sortOption + "']"));
        clickElement(option);
        waitForPageLoad();
    }
    
    /**
     * Get offer titles list
     */
    public List<String> getOfferTitles() {
        return offerTitles.stream()
            .map(this::getElementText)
            .toList();
    }
    
    /**
     * Check if specific offer is available
     */
    public boolean isOfferAvailable(String offerTitle) {
        return offerTitles.stream()
            .anyMatch(title -> getElementText(title).contains(offerTitle));
    }
    
    /**
     * Get promo banners count
     */
    public int getPromoBannersCount() {
        return promoBanners.size();
    }
    
    /**
     * Check if promo banners are displayed
     */
    public boolean arePromoBannersDisplayed() {
        return !promoBanners.isEmpty() && isElementDisplayed(promoBanners.get(0));
    }
    
    /**
     * Complete validation of offers page
     */
    public boolean validateOffersPage() {
        System.out.println("→ Validating Offers Page");
        boolean isValid = isOffersPageDisplayed() &&
                         areOfferCardsDisplayed() &&
                         getOfferCategoriesCount() > 0;
        
        if (isValid) {
            System.out.println("✓ Offers Page validation successful");
        } else {
            System.out.println("✗ Offers Page validation failed");
        }
        return isValid;
    }
}