
package com.karan.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.karan.automation.pages.AccountPage;
import com.karan.automation.pages.CartPage;
import com.karan.automation.pages.CheckoutPage;
import com.karan.automation.pages.HomePage;
import com.karan.automation.pages.LoginPage;
import com.karan.automation.pages.ProductPage;
import com.karan.automation.utils.AccountApiHelper;
import com.karan.automation.utils.AccountApiHelper.TestUser;

public class TestCaseTest23 extends BaseTest {

    @Test
    public void testCase23() {

        System.out.println(
                "Test Case 23: Verify Address Details in Checkout Page");

        // Step 1: Create a unique test account using API
        TestUser user = AccountApiHelper.createUniqueUser();

        // Initialize Page Objects
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        AccountPage accountPage = new AccountPage(driver);
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        // Step 2: Launch browser and navigate to home page
        homePage.openHomePage();

        // Step 3: Verify home page
        Assert.assertTrue(
                homePage.isHomePageVisible(),
                "Home page is not visible");

        // Step 4: Click Signup / Login
        homePage.clickSignupLogin();

        // Step 5: Login using API-created account
        loginPage.enterLoginEmail(user.email());
        loginPage.enterLoginPassword(user.password());
        loginPage.clickLoginButton();

        // Step 6: Verify logged-in user
        Assert.assertTrue(
                accountPage.isLoggedInAsUser(user.name()),
                "User is not logged in successfully");

        // Step 7: Add product to cart
        productPage.addFirstProductToCart();

        // Step 8: Click Cart
        productPage.clickViewCartButton();

        // Step 9: Verify cart page
        Assert.assertTrue(
                cartPage.isCartHeadingVisible(),
                "Cart page is not visible");

        Assert.assertTrue(
                cartPage.isFirstProductDisplayed(),
                "Product was not added to cart");

        System.out.println(
                "Product added: " + cartPage.getFirstProductName());

        // Step 10: Proceed to checkout
        cartPage.clickProceedToCheckout();

        // Step 11: Verify checkout page
        Assert.assertTrue(
                checkoutPage.isAddressDetailsHeadingVisible(),
                "Address Details heading is not visible");

        Assert.assertTrue(
                checkoutPage.isDeliveryAddressVisible(),
                "Delivery address is not visible");

        Assert.assertTrue(
                checkoutPage.isBillingAddressVisible(),
                "Billing address is not visible");

        // Step 12: Get actual addresses
        String deliveryAddress = checkoutPage.getDeliveryAddress();
        String billingAddress = checkoutPage.getBillingAddress();

        System.out.println(
                "Delivery Address:\n" + deliveryAddress);

        System.out.println(
                "Billing Address:\n" + billingAddress);

        // Step 13: Verify Delivery Address
        Assert.assertTrue(
                deliveryAddress.contains(user.firstName()),
                "Delivery address first name does not match");

        Assert.assertTrue(
                deliveryAddress.contains(user.lastName()),
                "Delivery address last name does not match");

        Assert.assertTrue(
                deliveryAddress.contains(user.address1()),
                "Delivery address street does not match");

        Assert.assertTrue(
                deliveryAddress.contains(user.address2()),
                "Delivery address second line does not match");

        Assert.assertTrue(
                deliveryAddress.contains(user.city()),
                "Delivery address city does not match");

        Assert.assertTrue(
                deliveryAddress.contains(user.state()),
                "Delivery address state does not match");

        Assert.assertTrue(
                deliveryAddress.contains(user.zipcode()),
                "Delivery address zipcode does not match");

        Assert.assertTrue(
                deliveryAddress.contains(user.country()),
                "Delivery address country does not match");

        Assert.assertTrue(
                deliveryAddress.contains(user.mobileNumber()),
                "Delivery address mobile number does not match");

        System.out.println("Delivery address verification passed!");

        // Step 14: Verify Billing Address
        Assert.assertTrue(
                billingAddress.contains(user.firstName()),
                "Billing address first name does not match");

        Assert.assertTrue(
                billingAddress.contains(user.lastName()),
                "Billing address last name does not match");

        Assert.assertTrue(
                billingAddress.contains(user.address1()),
                "Billing address street does not match");

        Assert.assertTrue(
                billingAddress.contains(user.address2()),
                "Billing address second line does not match");

        Assert.assertTrue(
                billingAddress.contains(user.city()),
                "Billing address city does not match");

        Assert.assertTrue(
                billingAddress.contains(user.state()),
                "Billing address state does not match");

        Assert.assertTrue(
                billingAddress.contains(user.zipcode()),
                "Billing address zipcode does not match");

        Assert.assertTrue(
                billingAddress.contains(user.country()),
                "Billing address country does not match");

        Assert.assertTrue(
                billingAddress.contains(user.mobileNumber()),
                "Billing address mobile number does not match");

        System.out.println("Billing address verification passed!");

        // Step 15: Delete account
        homePage.clickDeleteAccount();

        // Step 16: Verify account deleted
        Assert.assertTrue(
                accountPage.isAccountDeleted(),
                "Account was not deleted successfully");

        accountPage.clickContinueButton();

        System.out.println(
                "Test Case 23 Passed Successfully!");
    }
}
