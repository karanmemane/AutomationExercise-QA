
package com.karan.automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ReviewPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public ReviewPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(20));
    }

    // Locators
    private By writeYourReviewSection = By.id("review");
    private By nameField = By.id("name");
    private By emailField = By.id("email");
    private By reviewTextArea = By.id("review");
    private By reviewSubmitButton = By.id("button-review");

    private By reviewSuccessMessage = By.xpath(
            "//*[@id='review-section']/div/div/span");

    // Verify Write Your Review section is visible
    public boolean isWriteYourReviewSectionVisible() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        writeYourReviewSection)).isDisplayed();
    }

    // Enter name
    public void enterName(String name) {

        WebElement nameInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        nameField));

        nameInput.sendKeys(name);
    }

    // Enter email
    public void enterEmail(String email) {

        WebElement emailInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        emailField));

        emailInput.sendKeys(email);
    }

    // Enter review
    public void enterReview(String review) {

        WebElement reviewInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        reviewTextArea));

        reviewInput.sendKeys(review);
    }

    // Click Submit Review button
    public void clickSubmitReviewButton() {

        WebElement submitButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        reviewSubmitButton));

        submitButton.click();
    }

    // Verify review success message
    public boolean isReviewSuccessMessageDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        reviewSuccessMessage)).isDisplayed();
    }
}
