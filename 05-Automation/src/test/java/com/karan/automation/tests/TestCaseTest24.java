
package com.karan.automation.tests;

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

public class TestCaseTest24 extends BaseTest {

    @Test
    public void testCase24() {

        System.out.println(
                "Test Case 24: Download Invoice after Purchase Order");

        // Initialize Page Objects
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        SignupPage signupPage = new SignupPage(driver);
        AccountPage accountPage = new AccountPage(driver);
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        PaymentPage paymentPage = new PaymentPage(driver);

        // Step 1 & 2: Launch browser and navigate to homepage
        homePage.openHomePage();

        // Step 3: Verify homepage
        Assert.assertTrue(
                homePage.isHomePageVisible(),
                "Home page is not visible");

        // Step 4: Add product to cart
        productPage.addFirstProductToCart();

        // Step 5: Click Cart
        productPage.clickViewCartButton();

        // Step 6: Verify cart page
        Assert.assertTrue(
                cartPage.isCartHeadingVisible(),
                "Cart page is not visible");

        Assert.assertTrue(
                cartPage.isFirstProductDisplayed(),
                "Product was not added to cart");

        System.out.println(
                "Product added: " + cartPage.getFirstProductName());

        // Step 7: Proceed to checkout
        cartPage.clickProceedToCheckout();

        // Step 8: Click Register / Login
        checkoutPage.clickRegisterLogin();

        // Step 9: Register a new user
        String name = "John Doe";
        String email = "john.doe"
                + System.currentTimeMillis()
                + "@example.com";

        loginPage.enterSignUpName(name);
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

        System.out.println(
                "Current URL: " + driver.getCurrentUrl());

        System.out.println(
                "Page Title: " + driver.getTitle());

        // Step 10: Verify account created
        Assert.assertTrue(
                accountPage.isAccountCreated(),
                "Account was not created successfully");

        accountPage.clickContinueButton();

        // Step 11: Verify logged-in user
        Assert.assertTrue(
                accountPage.isLoggedInAsUser(name),
                "User is not logged in");

        // Step 12: Click Cart again
        homePage.clickCartLink();

        // Step 13: Proceed to checkout again
        Assert.assertTrue(
                cartPage.isCartHeadingVisible(),
                "Cart page is not visible after registration");

        cartPage.clickProceedToCheckout();

        // Step 14: Verify Address Details and Review Your Order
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
                "Delivery Address: "
                        + checkoutPage.getDeliveryAddress());

        System.out.println(
                "Billing Address: "
                        + checkoutPage.getBillingAddress());

        System.out.println(
                "Product: "
                        + checkoutPage.getFirstProductName());

        // Step 15: Enter comment and place order
        checkoutPage.enterComment(
                "Please deliver between 9 AM and 5 PM.");

        checkoutPage.clickPlaceOrder();

        // Step 16: Enter payment details
        paymentPage.enterNameOnCard("John Doe");
        paymentPage.enterCardNumber("4111111111111111");
        paymentPage.enterCVC("123");
        paymentPage.enterExpiryMonth("01");
        paymentPage.enterExpiryYear("2028");

        // Step 17: Pay and confirm order
        paymentPage.clickPayAndConfirmOrder();

        // Step 18: Verify order confirmation
        Assert.assertTrue(
                paymentPage.isOrderConfirmationMessageVisible(),
                "Order confirmation message is not visible");

        System.out.println(
                "Order placed successfully!");

        // Step 19: Download invoice
        cartPage.clickDownloadInvoice();

        System.out.println(
                "Invoice downloaded successfully!");

        // Step 20: Click Continue
        paymentPage.clickContinueButton();

        // Step 21: Delete account
        homePage.clickDeleteAccount();

        // Step 22: Verify account deleted
        Assert.assertTrue(
                accountPage.isAccountDeleted(),
                "Account was not deleted successfully");

        accountPage.clickContinueButton();

        System.out.println(
                "Test Case 24 Passed Successfully!");
    }
}
