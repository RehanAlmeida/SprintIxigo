package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.util.List;
import java.util.Scanner;

/**
 * ProfilePage - Page Object for Ixigo Profile/User Page
 * Contains all elements and methods for Profile operations including Login
 */
public class ProfilePage extends BasePage {
    
    // ==================== LOGIN ELEMENTS ====================
    
    // Mobile Number Login
    @FindAll({
        @FindBy(id = "mobileNumber"),
        @FindBy(name = "mobile"),
        @FindBy(css = "input[type='tel']"),
        @FindBy(xpath = "//input[@placeholder='Mobile Number']")
    })
    private WebElement mobileNumberInput;
    
    @FindAll({
        @FindBy(id = "getOtp"),
        @FindBy(css = "button[type='submit']"),
        @FindBy(xpath = "//button[contains(text(),'Get OTP')]")
    })
    private WebElement getOtpButton;
    
    // OTP Input
    @FindAll({
        @FindBy(id = "otp"),
        @FindBy(name = "otp"),
        @FindBy(css = ".otp-input")
    })
    private WebElement otpInput;
    
    @FindAll({
        @FindBy(id = "verifyOtp"),
        @FindBy(xpath = "//button[contains(text(),'Verify')]")
    })
    private WebElement verifyOtpButton;
    
    // ==================== PROFILE ELEMENTS ====================
    
    // Profile Information
    @FindAll({
        @FindBy(id = "userName"),
        @FindBy(css = ".user-name")
    })
    private WebElement userNameField;
    
    @FindBy(css = ".user-email")
    private WebElement userEmailField;
    
    @FindBy(name = "phoneNumber")
    private WebElement phoneNumberField;
    
    // Profile Icon/Tab
    @FindAll({
        @FindBy(css = ".profile-icon"),
        @FindBy(className = "user-profile"),
        @FindBy(id = "profileIcon")
    })
    private WebElement profileIcon;
    
    // Profile Sections
    @FindBy(linkText = "My Bookings")
    private WebElement myBookingsLink;
    
    @FindBy(linkText = "My Trips")
    private WebElement myTripsLink;
    
    @FindBy(linkText = "Travellers")
    private WebElement travellersLink;
    
    @FindBy(linkText = "Settings")
    private WebElement settingsLink;
    
    @FindBy(linkText = "Logout")
    private WebElement logoutLink;
    
    // ==================== TRAVELLER MANAGEMENT ELEMENTS ====================
    
    // Add Traveller Button
    @FindBys({
        @FindBy(tagName = "button"),
        @FindBy(className = "add-traveller-btn")
    })
    private WebElement addTravellerButton;
    
    // Traveller Form Fields
    @FindAll({
        @FindBy(name = "travellerName"),
        @FindBy(id = "travelerName")
    })
    private WebElement travellerNameInput;
    
    @FindAll({
        @FindBy(name = "travellerAge"),
        @FindBy(id = "travelerAge")
    })
    private WebElement travellerAgeInput;
    
    @FindBy(name = "travellerGender")
    private WebElement travellerGenderSelect;
    
    @FindBy(name = "idType")
    private WebElement idTypeSelect;
    
    @FindBy(name = "idNumber")
    private WebElement idNumberInput;
    
    // Save Button
    @FindBy(className = "save-button")
    private WebElement saveButton;
    
    @FindBy(className = "cancel-button")
    private WebElement cancelButton;
    
    // Saved Travellers List
    @FindAll({
        @FindBy(className = "traveller-card"),
        @FindBy(css = ".saved-traveller")
    })
    private List<WebElement> savedTravellers;
    
    // Error Messages
    @FindBys({
        @FindBy(className = "error-message"),
        @FindBy(css = ".alert-danger")
    })
    private WebElement errorMessage;
    
    @FindBy(css = ".validation-error")
    private List<WebElement> validationErrors;
    
    // ==================== CONSTRUCTOR ====================
    
    public ProfilePage(WebDriver driver) {
        super(driver);
    }
    
    // ==================== LOGIN METHODS ====================
    
    /**
     * Enter mobile number
     */
    public void enterMobileNumber(String mobileNumber) {
        System.out.println("→ Entering mobile number: " + mobileNumber);
        enterText(mobileNumberInput, mobileNumber);
    }
    
    /**
     * Click Get OTP button
     */
    public void clickGetOtp() {
        System.out.println("→ Clicking Get OTP button");
        clickElement(getOtpButton);
        waitForPageLoad();
        takeScreenshot("Profile_GetOTP");
    }
    
    /**
     * Get OTP from console (user input)
     */
    public String getOtpFromConsole() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n╔═══════════════════════════════════════╗");
        System.out.println("║     OTP VERIFICATION REQUIRED         ║");
        System.out.println("╚═══════════════════════════════════════╝");
        System.out.print("→ Please enter the OTP received: ");
        String otp = scanner.nextLine().trim();
        System.out.println("✓ OTP received: " + otp);
        return otp;
    }
    
    /**
     * Enter OTP
     */
    public void enterOtp(String otp) {
        System.out.println("→ Entering OTP");
        enterText(otpInput, otp);
    }
    
    /**
     * Click Verify OTP button
     */
    public void clickVerifyOtp() {
        System.out.println("→ Clicking Verify OTP button");
        clickElement(verifyOtpButton);
        waitForPageLoad();
        takeScreenshot("Profile_VerifyOTP");
    }
    
    /**
     * Complete login with mobile and OTP (with console input)
     */
    public void loginWithMobileOtp(String mobileNumber) {
        try {
            enterMobileNumber(mobileNumber);
            clickGetOtp();
            Thread.sleep(3000);
            
            String otp = getOtpFromConsole();
            enterOtp(otp);
            clickVerifyOtp();
            Thread.sleep(3000);
            
            System.out.println("✓ Login completed successfully");
            takeScreenshot("Profile_LoginComplete");
        } catch (Exception e) {
            System.out.println("✗ Login failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // ==================== PROFILE METHODS ====================
    
    /**
     * TC_Profile_01: Hover over profile icon
     */
    public void hoverProfileIcon() {
        System.out.println("→ Hovering over profile icon");
        // Implement hover action if needed
        clickElement(profileIcon);
        waitForPageLoad();
    }
    
    /**
     * TC_Profile_01: Check if profile page is displayed
     */
    public boolean isProfilePageDisplayed() {
        System.out.println("→ Checking if profile page is displayed");
        boolean displayed = isElementDisplayed(userNameField);
        if (displayed) {
            System.out.println("✓ Profile page displayed");
        }
        return displayed;
    }
    
    /**
     * TC_Profile_01: Get user name
     */
    public String getUserName() {
        System.out.println("→ Retrieving user name");
        String name = getElementText(userNameField);
        System.out.println("✓ User name: " + name);
        return name;
    }
    
    /**
     * Get user email
     */
    public String getUserEmail() {
        return getElementText(userEmailField);
    }
    
    /**
     * Get phone number
     */
    public String getPhoneNumber() {
        return getElementText(phoneNumberField);
    }
    
    /**
     * TC_Profile_01: Click My Bookings
     */
    public void clickMyBookings() {
        System.out.println("→ Clicking My Bookings");
        clickElement(myBookingsLink);
        waitForPageLoad();
        takeScreenshot("Profile_MyBookings");
    }
    
    /**
     * TC_Profile_01: Click My Trips
     */
    public void clickMyTrips() {
        System.out.println("→ Clicking My Trips");
        clickElement(myTripsLink);
        waitForPageLoad();
        takeScreenshot("Profile_MyTrips");
    }
    
    /**
     * TC_Profile_01: Click Travellers
     */
    public void clickTravellers() {
        System.out.println("→ Clicking Travellers");
        clickElement(travellersLink);
        waitForPageLoad();
        takeScreenshot("Profile_Travellers");
    }
    
    /**
     * TC_Profile_01: Click Settings
     */
    public void clickSettings() {
        System.out.println("→ Clicking Settings");
        clickElement(settingsLink);
        waitForPageLoad();
        takeScreenshot("Profile_Settings");
    }
    
    /**
     * Logout
     */
    public void logout() {
        System.out.println("→ Logging out");
        clickElement(logoutLink);
        waitForPageLoad();
        takeScreenshot("Profile_Logout");
    }
    
    // ==================== TRAVELLER MANAGEMENT METHODS ====================
    
    /**
     * TC_Profile_02 & TC_Profile_03: Click Add Traveller button
     */
    public void clickAddTraveller() {
        System.out.println("→ Clicking Add Traveller button");
        clickElement(addTravellerButton);
        waitForPageLoad();
        takeScreenshot("Profile_AddTravellerForm");
    }
    
    /**
     * TC_Profile_02 & TC_Profile_03: Enter traveller details
     */
    public void enterTravellerDetails(String name, String age, String gender, 
                                     String idType, String idNumber) {
        System.out.println("→ Entering traveller details");
        System.out.println("  Name: " + name);
        System.out.println("  Age: " + age);
        System.out.println("  Gender: " + gender);
        System.out.println("  ID Type: " + idType);
        System.out.println("  ID Number: " + idNumber);
        
        enterText(travellerNameInput, name);
        enterText(travellerAgeInput, age);
        enterText(travellerGenderSelect, gender);
        enterText(idTypeSelect, idType);
        enterText(idNumberInput, idNumber);
    }
    
    /**
     * Click Save button
     */
    public void clickSave() {
        System.out.println("→ Clicking Save button");
        clickElement(saveButton);
        waitForPageLoad();
        takeScreenshot("Profile_TravellerSaved");
    }
    
    /**
     * Click Cancel button
     */
    public void clickCancel() {
        System.out.println("→ Clicking Cancel button");
        clickElement(cancelButton);
        waitForPageLoad();
    }
    
    /**
     * TC_Profile_03: Add traveller (complete flow)
     */
    public void addTraveller(String name, String age, String gender, 
                           String idType, String idNumber) {
        clickAddTraveller();
        enterTravellerDetails(name, age, gender, idType, idNumber);
        clickSave();
        System.out.println("✓ Traveller added successfully");
    }
    
    /**
     * TC_Profile_02: Check if error message is displayed
     */
    public boolean isErrorMessageDisplayed() {
        System.out.println("→ Checking for error message");
        boolean displayed = isElementDisplayed(errorMessage);
        if (displayed) {
            String error = getElementText(errorMessage);
            System.out.println("⚠ Error message: " + error);
        }
        return displayed;
    }
    
    /**
     * TC_Profile_02: Get error message text
     */
    public String getErrorMessage() {
        return getElementText(errorMessage);
    }
    
    /**
     * TC_Profile_02: Get validation errors count
     */
    public int getValidationErrorsCount() {
        return validationErrors.size();
    }
    
    /**
     * TC_Profile_02: Check if validation errors are displayed
     */
    public boolean areValidationErrorsDisplayed() {
        return !validationErrors.isEmpty() && 
               isElementDisplayed(validationErrors.get(0));
    }
    
    /**
     * TC_Profile_03: Check if traveller is added
     */
    public boolean isTravellerAdded(String travellerName) {
        System.out.println("→ Checking if traveller is added: " + travellerName);
        boolean found = savedTravellers.stream()
            .anyMatch(t -> getElementText(t).contains(travellerName));
        
        if (found) {
            System.out.println("✓ Traveller found in list");
        } else {
            System.out.println("✗ Traveller not found in list");
        }
        return found;
    }
    
    /**
     * Get saved travellers count
     */
    public int getSavedTravellersCount() {
        int count = savedTravellers.size();
        System.out.println("→ Total saved travellers: " + count);
        return count;
    }
    
    /**
     * Validate profile page elements
     */
    public boolean validateProfilePage() {
        System.out.println("→ Validating Profile page");
        boolean isValid = isProfilePageDisplayed() &&
                         getUserName() != null &&
                         !getUserName().isEmpty();
        
        if (isValid) {
            System.out.println("✓ Profile page validation successful");
        } else {
            System.out.println("✗ Profile page validation failed");
        }
        return isValid;
    }
}