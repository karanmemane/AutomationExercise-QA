
package com.karan.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.karan.automation.pages.HomePage;
import com.karan.automation.pages.LoginPage;
import com.karan.automation.pages.AccountPage;
import com.karan.automation.pages.ProductPage;
import com.karan.automation.pages.CartPage;
import com.karan.automation.pages.CheckoutPage;
import com.karan.automation.pages.PaymentPage;
import com.karan.automation.utils.AccountApiHelper;
import com.karan.automation.utils.AccountApiHelper.TestUser;

public class TestCaseTest16 extends BaseTest {

    @Test
    public void testCase16() {
        TestUser user = AccountApiHelper.createUniqueUser();

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        AccountPage accountPage = new AccountPage(driver);
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        PaymentPage paymentPage = new PaymentPage(driver);

        System.out.println("Test Case 16: Place Order - Login before Checkout");

        // Step 1-3: Launch browser and verify home page
        homePage.openHomePage();

        Assert.assertTrue(
                homePage.isHomePageVisible(),
                "Home page is not visible!"
        );

        // Step 4-5: Login
        homePage.clickSignupLogin();

        Assert.assertTrue(
                loginPage.isLoginHeadingVisible(),
                "Login heading is not visible!"
        );

        loginPage.enterLoginEmail(user.email());
        loginPage.enterLoginPassword(user.password());
        loginPage.clickLoginButton();

        // Step 6: Verify logged-in username
        Assert.assertTrue(
                accountPage.isLoggedInAsUser(user.name()),
                "User is not logged in!"
        );

        // Step 7: Add products to cart
        productPage.addFirstProductToCart();
        productPage.addSecondProductToCart();

        // Step 8-9: Open and verify cart
        homePage.clickCartLink();

        Assert.assertTrue(
                cartPage.isCartHeadingVisible(),
                "Cart page is not visible!"
        );

        // Step 10: Proceed to checkout
        cartPage.clickProceedToCheckout();

        // Step 11: Verify address details and order review
        Assert.assertTrue(
                checkoutPage.isAddressDetailsHeadingVisible(),
                "Address Details are not visible!"
        );

        Assert.assertTrue(
                checkoutPage.isReviewOrderHeadingVisible(),
                "Review Your Order section is not visible!"
        );

        // Step 12: Enter comment and place order
        checkoutPage.enterComment("Please deliver the order carefully.");
        checkoutPage.clickPlaceOrder();

        // Step 13: Enter payment details
        paymentPage.enterNameOnCard("Karan Test");
        paymentPage.enterCardNumber("4111111111111111");
        paymentPage.enterCVC("123");
        paymentPage.enterExpiryMonth("12");
        paymentPage.enterExpiryYear("2030");

        // Step 14: Pay and confirm order
        paymentPage.clickPayAndConfirmOrder();

        // Step 15: Verify order confirmation
        Assert.assertTrue(
                paymentPage.isOrderConfirmationMessageVisible(),
                "Order confirmation message is not visible!"
        );

        // Step 16: Delete account
        accountPage.clickDeleteAccount();

        // Step 17: Verify account deletion
        Assert.assertTrue(
                accountPage.isAccountDeleted(),
                "ACCOUNT DELETED! message is not visible!"
        );

        accountPage.clickContinueButton();

        System.out.println("Test Case 16 completed successfully!");
    }
}
