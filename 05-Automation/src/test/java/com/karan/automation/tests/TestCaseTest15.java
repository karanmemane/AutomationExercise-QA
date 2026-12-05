
package com.karan.automation.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.karan.automation.pages.AccountPage;
import com.karan.automation.pages.CartPage;
import com.karan.automation.pages.CheckoutPage;
import com.karan.automation.pages.HomePage;
import com.karan.automation.pages.LoginPage;
import com.karan.automation.pages.PaymentPage;
import com.karan.automation.pages.ProductPage;
import com.karan.automation.pages.SignupPage;

public class TestCaseTest15 extends BaseTest {

    @Test
    public void testCase15() {

        System.out.println(
                "Test Case 15: Place Order - Register before Checkout");

        // Initialize Page Objects
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        SignupPage signupPage = new SignupPage(driver);
        AccountPage accountPage = new AccountPage(driver);
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        PaymentPage paymentPage = new PaymentPage(driver);

        // Step 1 & 2: Launch browser and navigate to home page
        homePage.openHomePage();

        // Step 3: Verify home page
        Assert.assertTrue(
                homePage.isHomePageVisible(),
                "Home page is not visible");

        // Step 4: Click Signup / Login
        homePage.clickSignupLogin();

        // Step 5: Fill signup details
        String email = "john.doe"
                + System.currentTimeMillis()
                + "@example.com";

        loginPage.enterSignUpName("John Doe");
        loginPage.enterSignUpEmail(email);

        signupPage.clickSignupButton();

        Assert.assertTrue(
                signupPage.isAccountInformationVisible(),
                "Account Information form is not visible");

        // Fill account information
        signupPage.selectTitleMr();
        signupPage.enterPassword("password123");
        signupPage.selectDay("1");
        signupPage.selectMonth("1");
        signupPage.selectYear("1990");

        signupPage.selectNewsletter();
        signupPage.selectSpecialOffers();

        signupPage.enterFirstName("John");
        signupPage.enterLastName("Doe");
        signupPage.enterCompany("Example Company");
        signupPage.enterAddress("123 Main St");
        signupPage.enterAddress2("Apt 4B");
        signupPage.selectCountry("United States");
        signupPage.enterState("California");
        signupPage.enterCity("Los Angeles");
        signupPage.enterZipcode("90001");
        signupPage.enterMobileNumber("1234567890");

        signupPage.clickCreateAccountButton();

        System.out.println("Current URL: " + driver.getCurrentUrl());

        System.out.println(
                "Account Created Heading Count: " +
                        driver.findElements(
                                By.cssSelector("[data-qa='account-created']")).size());

        System.out.println(
                "Existing Email Error Count: " +
                        driver.findElements(
                                By.xpath("//*[contains(text(),'Email Address already exist')]")).size());

        System.out.println(
                "Page Title: " + driver.getTitle());

        // Step 6: Verify account created
        Assert.assertTrue(
                accountPage.isAccountCreated(),
                "Account was not created successfully");

        accountPage.clickContinueButton();
        // Step 7: Verify logged-in user
        Assert.assertTrue(
                accountPage.isLoggedInAsUser("John Doe"),
                "User is not logged in");

        // Step 8: Add product to cart
        productPage.addFirstProductToCart();

        // Step 9: Click Cart
        productPage.clickViewCartButton();

        // Step 10: Verify cart page
        Assert.assertTrue(
                cartPage.isCartHeadingVisible(),
                "Cart page is not visible");

        Assert.assertTrue(
                cartPage.isFirstProductDisplayed(),
                "Product was not added to cart");

        System.out.println(
                "Product added: " + cartPage.getFirstProductName());

        // Step 11: Proceed to checkout
        cartPage.clickProceedToCheckout();

        // Step 12: Verify Address Details
        Assert.assertTrue(
                checkoutPage.isAddressDetailsHeadingVisible(),
                "Address Details heading is not visible");

        Assert.assertTrue(
                checkoutPage.isDeliveryAddressVisible(),
                "Delivery address is not visible");

        Assert.assertTrue(
                checkoutPage.isBillingAddressVisible(),
                "Billing address is not visible");

        Assert.assertTrue(
                checkoutPage.isReviewOrderHeadingVisible(),
                "Review Your Order heading is not visible");

        Assert.assertTrue(
                checkoutPage.isOrderDetailsVisible(),
                "Order details are not visible");

        Assert.assertTrue(
                checkoutPage.isFirstProductVisible(),
                "Product is not visible in order review");

        System.out.println(
                "Delivery Address: " + checkoutPage.getDeliveryAddress());

        System.out.println(
                "Billing Address: " + checkoutPage.getBillingAddress());

        System.out.println(
                "Product: " + checkoutPage.getFirstProductName());

        // Step 13: Enter comment and place order
        checkoutPage.enterComment(
                "Please deliver between 9 AM and 5 PM.");

        checkoutPage.clickPlaceOrder();

        // Step 14: Enter payment details
        paymentPage.enterNameOnCard("John Doe");
        paymentPage.enterCardNumber("4111111111111111");
        paymentPage.enterCVC("123");
        paymentPage.enterExpiryMonth("01");
        paymentPage.enterExpiryYear("2028");

        // Step 15: Pay and confirm order
        paymentPage.clickPayAndConfirmOrder();

        // Step 16: Verify order confirmation
        Assert.assertTrue(
                paymentPage.isOrderConfirmationMessageVisible(),
                "Order confirmation message is not visible");

        System.out.println("Order placed successfully!");

        // Step 17: Delete account
        paymentPage.clickContinueButton();
        homePage.clickDeleteAccount();

        // Step 18: Verify account deleted
        Assert.assertTrue(
                accountPage.isAccountDeleted(),
                "Account was not deleted successfully");

        accountPage.clickContinueButton();

        System.out.println("Test Case 15 Passed!");
    }
}
