
package com.karan.automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PaymentPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public PaymentPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Payment Page Locators
    private By nameOnCardField = By.name("name_on_card");
    private By cardNumberField = By.name("card_number");
    private By cvcField = By.name("cvc");
    private By expiryMonthField = By.name("expiry_month");
    private By expiryYearField = By.name("expiry_year");

    private By payAndConfirmOrderButton = By.id("submit");

    private By orderConfirmationMessage =
            By.xpath("//*[@id='form']/div/div/div/p");

    private By continueButton =
            By.xpath("//*[@id='form']/div/div/div/div/a");


    // Enter Name on Card
    public void enterNameOnCard(String name) {

        WebElement nameField = wait.until(
                ExpectedConditions.elementToBeClickable(nameOnCardField));

        nameField.clear();
        nameField.sendKeys(name);
    }

    // Enter Card Number
    public void enterCardNumber(String cardNumber) {

        WebElement cardField = wait.until(
                ExpectedConditions.elementToBeClickable(cardNumberField));

        cardField.clear();
        cardField.sendKeys(cardNumber);
    }

    // Enter CVC
    public void enterCVC(String cvc) {

        WebElement cvcFieldElement = wait.until(
                ExpectedConditions.elementToBeClickable(cvcField));

        cvcFieldElement.clear();
        cvcFieldElement.sendKeys(cvc);
    }

    // Enter Expiry Month
    public void enterExpiryMonth(String expiryMonth) {

        WebElement monthField = wait.until(
                ExpectedConditions.elementToBeClickable(expiryMonthField));

        monthField.clear();
        monthField.sendKeys(expiryMonth);
    }

    // Enter Expiry Year
    public void enterExpiryYear(String expiryYear) {

        WebElement yearField = wait.until(
                ExpectedConditions.elementToBeClickable(expiryYearField));

        yearField.clear();
        yearField.sendKeys(expiryYear);
    }

    // Click Pay and Confirm Order
    public void clickPayAndConfirmOrder() {

        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(
                        payAndConfirmOrderButton));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                button);

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        payAndConfirmOrderButton));

        button.click();
    }

    // Verify Order Confirmation
    public boolean isOrderConfirmationMessageVisible() {

        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            orderConfirmationMessage))
                    .isDisplayed();

        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    // Click Continue
    public void clickContinueButton() {

        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(continueButton));

        button.click();
    }
}
