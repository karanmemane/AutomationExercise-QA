
package com.karan.automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage extends BasePage {

        private WebDriverWait checkoutWait;

        // Constructor
        public CheckoutPage(WebDriver driver) {
                super(driver);
                this.checkoutWait = new WebDriverWait(
                                driver, Duration.ofSeconds(20));
        }

        // Address Details
        private By addressDetailsHeading = By.xpath(
                        "//h2[normalize-space()='Address Details']");

        private By deliveryAddress = By.id("address_delivery");

        private By billingAddress = By.id("address_invoice");

        // Review Your Order
        private By reviewOrderHeading = By.xpath(
                        "//h2[normalize-space()='Review Your Order']");

        private By orderDetails = By.id("cart_info");

        private By firstProduct = By.cssSelector("#cart_info #product-1");

        private By firstProductName = By.cssSelector(
                        "#cart_info #product-1 .cart_description h4 a");

        private By firstProductQuantity = By.cssSelector(
                        "#cart_info #product-1 .cart_quantity button");

        private By commentTextArea = By.xpath("//*[@id='ordermsg']/textarea");

        private By placeOrderButton = By.cssSelector("a[href='/payment']");

        private By registerAndLoginButton = By.xpath(
                        "//*[@id='checkoutModal']/div/div/div[2]/p[2]/a");

        // Verify Address Details heading
        public boolean isAddressDetailsHeadingVisible() {

                try {
                        return checkoutWait.until(
                                        ExpectedConditions.visibilityOfElementLocated(
                                                        addressDetailsHeading))
                                        .isDisplayed();

                } catch (org.openqa.selenium.TimeoutException e) {

                        System.out.println("Address Details heading was not found.");
                        System.out.println("Current URL: " + driver.getCurrentUrl());
                        System.out.println("Current Title: " + driver.getTitle());

                        return false;
                }
        }

        // Verify Delivery Address
        public boolean isDeliveryAddressVisible() {

                return checkoutWait.until(
                                ExpectedConditions.visibilityOfElementLocated(
                                                deliveryAddress)).isDisplayed();
        }

        // Verify Billing Address
        public boolean isBillingAddressVisible() {

                return checkoutWait.until(
                                ExpectedConditions.visibilityOfElementLocated(
                                                billingAddress)).isDisplayed();
        }

        // Get Delivery Address
        public String getDeliveryAddress() {

                return checkoutWait.until(
                                ExpectedConditions.visibilityOfElementLocated(
                                                deliveryAddress)).getText();
        }

        // Get Billing Address
        public String getBillingAddress() {

                return checkoutWait.until(
                                ExpectedConditions.visibilityOfElementLocated(
                                                billingAddress)).getText();
        }

        // Verify Review Your Order heading
        public boolean isReviewOrderHeadingVisible() {

                return checkoutWait.until(
                                ExpectedConditions.visibilityOfElementLocated(
                                                reviewOrderHeading)).isDisplayed();
        }

        // Verify Order Details
        public boolean isOrderDetailsVisible() {

                return checkoutWait.until(
                                ExpectedConditions.visibilityOfElementLocated(
                                                orderDetails)).isDisplayed();
        }

        // Verify First Product in Order
        public boolean isFirstProductVisible() {

                return checkoutWait.until(
                                ExpectedConditions.visibilityOfElementLocated(
                                                firstProduct)).isDisplayed();
        }

        // Get Product Name
        public String getFirstProductName() {

                return checkoutWait.until(
                                ExpectedConditions.visibilityOfElementLocated(
                                                firstProductName)).getText();
        }

        // Get Product Quantity
        public String getFirstProductQuantity() {

                return checkoutWait.until(
                                ExpectedConditions.visibilityOfElementLocated(
                                                firstProductQuantity)).getText();
        }

        // Enter Comment
        public void enterComment(String comment) {
                type(commentTextArea, comment);
        }

        // Click Place Order
        public void clickPlaceOrder() {
                clickAndBypassVignette(placeOrderButton, "/payment");
        }

        // Click Register / Login
        public void clickRegisterLogin() {

                checkoutWait.until(
                                ExpectedConditions.elementToBeClickable(
                                                registerAndLoginButton)).click();
        }
}
