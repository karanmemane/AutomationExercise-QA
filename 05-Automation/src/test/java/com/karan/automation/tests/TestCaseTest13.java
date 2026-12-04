
package com.karan.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.karan.automation.pages.HomePage;
import com.karan.automation.pages.ProductDetailsPage;
import com.karan.automation.pages.CartPage;

public class TestCaseTest13 extends BaseTest {

    @Test
    public void testCase13() {

        System.out.println("Test Case 13: Verify Product Quantity in Cart");

        // Step 1 & 2: Launch browser and navigate to home page
        HomePage homePage = new HomePage(driver);
        homePage.openHomePage();

        // Step 3: Verify home page is visible
        Assert.assertTrue(
                homePage.isHomePageVisible(),
                "Home page is not visible"
        );

        // Step 4: Click View Product
        homePage.clickFirstProductViewProduct();

        ProductDetailsPage productDetailsPage =
                new ProductDetailsPage(driver);

        // Step 5: Verify product details page is opened
        Assert.assertTrue(
                productDetailsPage.isProductDetailsPageOpened(),
                "Product details page is not opened"
        );

        // Step 6: Increase quantity to 4
        productDetailsPage.enterQuantity("4");

        // Step 7: Click Add to Cart
        productDetailsPage.clickAddToCart();

        // Step 8: Click View Cart
        productDetailsPage.clickViewCart();

        CartPage cartPage = new CartPage(driver);

        // Step 9: Verify product is displayed in cart
        Assert.assertTrue(
                cartPage.isFirstProductDisplayed(),
                "Product is not displayed in cart"
        );

        // Verify exact product quantity
        String actualQuantity = cartPage.getProductQuantity();

        Assert.assertEquals(
                actualQuantity,
                "4",
                "Product quantity in cart is incorrect"
        );

        System.out.println("Product Name: "
                + cartPage.getFirstProductName());

        System.out.println("Expected Quantity: 4");
        System.out.println("Actual Quantity: " + actualQuantity);

        System.out.println("Test Case 13 Passed!");
    }
}
