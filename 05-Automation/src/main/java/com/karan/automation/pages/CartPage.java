
package com.karan.automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

        private WebDriver driver;
        private WebDriverWait wait;

        // Constructor
        public CartPage(WebDriver driver) {
                this.driver = driver;
                this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        }

        // Cart page
        private By cartHeading = By.xpath("//*[@id='cart_items']/div/div[1]/ol/li[2]");

        // Subscription
        private By subscriptionHeading = By.xpath("//h2[normalize-space()='Subscription']");

        private By emailInput = By.id("susbscribe_email");

        private By subscribeButton = By.id("subscribe");

        private By successMessage = By.id("success-subscribe");

        // Test Case 12 - Cart products
        private By firstProduct = By.id("product-1");

        private By secondProduct = By.id("product-2");

        // Product names
        private By firstProductName = By.xpath("//*[@id='product-1']//td[@class='cart_description']/h4/a");

        private By secondProductName = By.xpath("//*[@id='product-2']//td[@class='cart_description']/h4/a");

        // Product prices
        private By firstProductPrice = By.xpath("//*[@id='product-1']//td[@class='cart_price']/p");

        private By secondProductPrice = By.xpath("//*[@id='product-2']//td[@class='cart_price']/p");

        // Product quantities
        private By firstProductQuantity = By.xpath("//*[@id='product-1']//td[@class='cart_quantity']/button");

        private By secondProductQuantity = By.xpath("//*[@id='product-2']//td[@class='cart_quantity']/button");

        // Product total prices
        private By firstProductTotal = By.xpath("//*[@id='product-1']//td[@class='cart_total']/p");

        private By secondProductTotal = By.xpath("//*[@id='product-2']//td[@class='cart_total']/p");
        private By proceedToCheckoutButton = By.xpath("//*[@id=\"do_action\"]/div[1]/div/div/a");
        private By registerAndLoginButton = By.cssSelector("#checkoutModal a[href='/login']");
        private By addressDetails = By.xpath("//*[@id=\"cart_items\"]/div/div[2]/h2");
        private By removeProductButton = By.xpath("//*[@id=\"product-1\"]/td[6]/a");
        private By emptyCartMessage = By.id("empty_cart");
        private By downloadInvoiceButton = By.xpath("//*[@id=\"form\"]/div/div/div/a");
        // Verify cart page
        public boolean isCartHeadingVisible() {
                return wait.until(
                                ExpectedConditions.visibilityOfElementLocated(cartHeading)).isDisplayed();
        }

        // Scroll to footer
        public void scrollToFooter() {
                JavascriptExecutor js = (JavascriptExecutor) driver;

                js.executeScript(
                                "window.scrollTo(0, document.body.scrollHeight);");
        }

        // Verify subscription heading
        public boolean isSubscriptionHeadingVisible() {
                return wait.until(
                                ExpectedConditions.visibilityOfElementLocated(subscriptionHeading)).isDisplayed();
        }

        // Enter email and subscribe
        public void subscribeEmail(String email) {

                wait.until(
                                ExpectedConditions.visibilityOfElementLocated(emailInput)).sendKeys(email);

                wait.until(
                                ExpectedConditions.elementToBeClickable(subscribeButton)).click();
        }

        // Verify subscription success message
        public boolean isSuccessSubscribeMessageVisible() {
                return wait.until(
                                ExpectedConditions.visibilityOfElementLocated(successMessage)).isDisplayed();
        }

        // TC12 - Verify both products are added to Cart
        public boolean areBothProductsVisible() {

                boolean firstVisible = wait.until(
                                ExpectedConditions.visibilityOfElementLocated(firstProduct)).isDisplayed();

                boolean secondVisible = wait.until(
                                ExpectedConditions.visibilityOfElementLocated(secondProduct)).isDisplayed();

                return firstVisible && secondVisible;
        }

        // Get first product name
        public String getFirstProductName() {
                return wait.until(
                                ExpectedConditions.visibilityOfElementLocated(firstProductName)).getText();
        }

        // Get second product name
        public String getSecondProductName() {
                return wait.until(
                                ExpectedConditions.visibilityOfElementLocated(secondProductName)).getText();
        }

        // Get first product price
        public String getFirstProductPrice() {
                return wait.until(
                                ExpectedConditions.visibilityOfElementLocated(firstProductPrice)).getText();
        }

        // Get second product price
        public String getSecondProductPrice() {
                return wait.until(
                                ExpectedConditions.visibilityOfElementLocated(secondProductPrice)).getText();
        }

        // Get first product quantity
        public String getFirstProductQuantity() {
                return wait.until(
                                ExpectedConditions.visibilityOfElementLocated(firstProductQuantity)).getText();
        }

        // Get second product quantity
        public String getSecondProductQuantity() {
                return wait.until(
                                ExpectedConditions.visibilityOfElementLocated(secondProductQuantity)).getText();
        }

        // Get first product total price
        public String getFirstProductTotal() {
                return wait.until(
                                ExpectedConditions.visibilityOfElementLocated(firstProductTotal)).getText();
        }

        // Get second product total price
        public String getSecondProductTotal() {
                return wait.until(
                                ExpectedConditions.visibilityOfElementLocated(secondProductTotal)).getText();
        }

        // TC13 - Verify product is displayed in Cart
        public boolean isFirstProductDisplayed() {

                return wait.until(
                                ExpectedConditions.visibilityOfElementLocated(firstProduct)).isDisplayed();
        }

        // TC13 - Get first product quantity
        public String getProductQuantity() {

                return wait.until(
                                ExpectedConditions.visibilityOfElementLocated(firstProductQuantity)).getText();
        }

        public void clickProceedToCheckout() {

                WebElement checkoutButton = wait.until(
                                ExpectedConditions.visibilityOfElementLocated(
                                                proceedToCheckoutButton));

                wait.until(
                                ExpectedConditions.elementToBeClickable(checkoutButton));

                checkoutButton.click();
        }

        public void clickRegisterAndLogin() {

                wait.until(
                                ExpectedConditions.elementToBeClickable(registerAndLoginButton)).click();
        }

        public void addressDetails() {

        }

        public void removeProduct() {

                WebElement removeButton = wait.until(
                                ExpectedConditions.elementToBeClickable(removeProductButton));

                wait.until(
                                ExpectedConditions.elementToBeClickable(removeButton));

                removeButton.click();
        }

        public boolean isEmptyCartMessageVisible() {

                try {
                        return wait.until(
                                        ExpectedConditions.visibilityOfElementLocated(emptyCartMessage)).isDisplayed();
                } catch (Exception e) {
                        return false;
                }
        }

        public void clickDownloadInvoice() {

                WebElement downloadButton = wait.until(
                                ExpectedConditions.elementToBeClickable(downloadInvoiceButton));

                wait.until(
                                ExpectedConditions.elementToBeClickable(downloadButton));

                downloadButton.click();
        }
}