package com.utils;

import org.openqa.selenium.By;

/**
 * Locators - Centralized locator repository
 * Using WORKING locators from successful Cucumber project
 */
public class Locators {
    
    // ==================== LOGIN LOCATORS ====================
    
    public static By loginbutton = By.xpath("//button[text()='Log in/Sign up']");
    public static By mobile = By.xpath("//input[@placeholder='Enter Mobile Number']");
    public static By continuebutton = By.xpath("//button[text()='Continue']");
    public static By otpInputs = By.xpath("//input[@type='tel' or @inputmode='numeric']");
    public static By verify = By.xpath("//*[text()='Verify' or normalize-space()='Verify']");
    
    // ==================== NAVIGATION LOCATORS ====================
    
    public static By flight = By.xpath("//a[@href='/flights']");
    public static By oneway = By.xpath("//button[text()='One Way']");
    
    // ==================== SEARCH LOCATORS ====================
    
    public static By from = By.xpath("/html/body/main/div[2]/div[1]/div[3]/div[2]/div[1]/div[1]/div[1]/div");
    public static By click_from = By.xpath("/html/body/main/div[2]/div[1]/div[3]/div[2]/div[1]/div[1]/div[2]/div/div/div[2]/input");
    public static By to = By.xpath("(//div[contains(@class,'autocompleter')])[2]");
    public static By click_to = By.xpath("(//input[contains(@class,'outline-none') and contains(@class,'text-primary')])[2]");
    public static By searchButton = By.xpath("//button[normalize-space()='Search']");
    
    // ==================== POPUP LOCATORS ====================
    
    public static By closeButton = By.id("closeButton");
    public static By iframePopup = By.id("wiz-iframe-intent");
    
    // ==================== OFFERS LOCATORS ====================
    
    public static By offersLink = By.xpath("//a[contains(@href,'offer') or contains(text(),'Offer')]");
    
    // ==================== ERROR MESSAGE LOCATORS ====================
    
    public static By invalidPhoneError = By.xpath("//div[text()='Please enter a valid phone number']");
}