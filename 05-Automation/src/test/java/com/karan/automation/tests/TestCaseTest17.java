package com.karan.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.karan.automation.pages.CartPage;
import com.karan.automation.pages.HomePage;
import com.karan.automation.pages.ProductPage;

public class TestCaseTest17 extends BaseTest {

    @Test
    public void testCase17() {

        System.out.println("Test Case 17: Remove Products From Cart");

        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);
        ProductPage productPage = new ProductPage(driver);

        // Step 1: Navigate to home page
        homePage.openHomePage();

        // Step 2: Verify home page
        Assert.assertTrue(
            homePage.isHomePageVisible(),
            "Home page is not visible!"
        );

        // Step 3: Add a product to cart
        productPage.addFirstProductToCart();

        // Step 4: Navigate to cart
        homePage.clickCartLink();

        // Step 5: Verify cart heading
        Assert.assertTrue(
            cartPage.isCartHeadingVisible(),
            "Shopping Cart heading is not visible!"
        );

        // Step 6: Remove product
        cartPage.removeProduct();

        // Step 7: Verify empty cart message
        Assert.assertTrue(
            cartPage.isEmptyCartMessageVisible(),
            "Cart empty message is not displayed!"
        );
    }
}