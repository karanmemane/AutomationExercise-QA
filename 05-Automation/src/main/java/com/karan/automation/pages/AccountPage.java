
package com.karan.automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;

public class AccountPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Account page locators
    private By accountCreatedHeading = By.cssSelector("[data-qa='account-created']");

    private By continueButton = By.xpath("//*[@id=\'form\']/div/div/div/div/a");

    private By deleteAccountButton = By.xpath("//a[contains(., 'Delete Account')]");

    private By accountDeletedHeading = By.cssSelector("[data-qa='account-deleted']");

    // Constructor
    public AccountPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Verify account created
    public boolean isAccountCreated() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            accountCreatedHeading))
                    .isDisplayed();

        } catch (TimeoutException e) {
            return false;
        }
    }

    // Click Continue
    // Click Continue
    public void clickContinueButton() {

        WebElement continueBtn = wait.until(
                ExpectedConditions.visibilityOfElementLocated(continueButton));

        // Bring the button into the visible area
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                continueBtn);

        // Click using JavaScript to avoid Google Ads overlay interception
        js.executeScript("arguments[0].click();", continueBtn);

        // Wait until navigation to the homepage is complete
        wait.until(
                ExpectedConditions.urlToBe("https://automationexercise.com/"));
    }

    // Verify logged-in username
    public boolean isLoggedInAsUser(String username) {

        By loggedInUser = By.xpath(
                "//a[contains(., 'Logged in as')]");

        try {
            WebElement userElement = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(loggedInUser));

            System.out.println("Logged-in text found: " + userElement.getText());
            System.out.println("Expected username: " + username);

            return userElement.getText().contains(username);

        } catch (TimeoutException e) {
            System.out.println("Logged-in username element was not found.");
            System.out.println("Current URL: " + driver.getCurrentUrl());
            System.out.println("Current Title: " + driver.getTitle());

            return false;
        }
    }

    // Click Delete Account
    public void clickDeleteAccount() {
        wait.until(
                ExpectedConditions.elementToBeClickable(deleteAccountButton)).click();
    }

    // Verify account deleted
    public boolean isAccountDeleted() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            accountDeletedHeading))
                    .isDisplayed();

        } catch (TimeoutException e) {
            return false;
        }
    }
}
