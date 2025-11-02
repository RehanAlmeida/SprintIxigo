package com.pages;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.objectrepository.Locators;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    // iframe for login popup
    public static By loginFrame = By.xpath("//iframe[contains(@src,'accounts') or contains(@id,'authentication')]");

    public LoginPage(WebDriver driver){
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public void handlePopupIfExists() {
        try {
            WebElement closeBtn = new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(By.id("closeButton")));
            closeBtn.click();
            new WebDriverWait(driver, Duration.ofSeconds(1))
                .until(ExpectedConditions.invisibilityOf(closeBtn));
        } catch (Exception ignore) {}

        try {
            java.util.List<WebElement> iframes = driver.findElements(By.id("wiz-iframe-intent"));
            if (!iframes.isEmpty()) {
                driver.switchTo().frame("wiz-iframe-intent");
                WebElement closeBtn = new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.elementToBeClickable(By.id("closeButton")));
                closeBtn.click();
                new WebDriverWait(driver, Duration.ofSeconds(1))
                    .until(ExpectedConditions.invisibilityOf(closeBtn));
                driver.switchTo().defaultContent();
            }
        } catch(Exception e) {
            try { driver.switchTo().defaultContent(); } catch(Exception ex) {}
        }
    }

    public boolean clickLoginButton() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(Locators.loginbutton)).click();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean enterMobileNumber(String number) {
        try {
            WebElement frame = wait.until(ExpectedConditions.presenceOfElementLocated(loginFrame));
            driver.switchTo().frame(frame);

            WebElement mobileInput = wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.mobile));
            mobileInput.sendKeys(number);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean clickContinueButton() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(Locators.continuebutton)).click();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean enterOtp(String otp) {
        try {
            char[] digits = otp.toCharArray();
            java.util.List<WebElement> inputs = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(Locators.otpInputs));
            for(int i=0;i<digits.length;i++){
                inputs.get(i).sendKeys(String.valueOf(digits[i]));
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean clickVerifyButton() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(Locators.verify)).click();
            driver.switchTo().defaultContent(); // return from iframe
            return true;
        } catch(Exception e) {
            return false;
        }
    }
}
