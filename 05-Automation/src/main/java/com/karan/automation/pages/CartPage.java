
package com.karan.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
    }

    // Locators
    private By cartHeading = By.xpath("//*[@id='cart_items']/div/div[1]/ol/li[2]");
    private By subscriptionHeading = By.xpath("//h2[text()='Subscription']");
    private By emailInput = By.id("susbscribe_email");
    private By subscribeButton = By.id("subscribe");
    private By successMessage = By.xpath("//div[@class='alert-success alert']");

    // Verify cart page
    public boolean isCartHeadingVisible() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(cartHeading)
        ).isDisplayed();
    }

    // Scroll to footer
    public void scrollToFooter() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
    }

    // Verify subscription heading
    public boolean isSubscriptionHeadingVisible() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(subscriptionHeading)
        ).isDisplayed();
    }

    // Enter email and subscribe
    public void subscribeEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput))
                .sendKeys(email);

        wait.until(ExpectedConditions.elementToBeClickable(subscribeButton))
                .click();
    }

    // Verify success message
    public boolean isSuccessSubscribeMessageVisible() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(successMessage)
        ).isDisplayed();
    }
}
