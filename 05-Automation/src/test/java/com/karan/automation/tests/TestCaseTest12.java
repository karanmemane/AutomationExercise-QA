
package com.karan.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.karan.automation.pages.CartPage;
import com.karan.automation.pages.HomePage;
import com.karan.automation.pages.ProductPage;

public class TestCaseTest12 extends BaseTest {

    @Test
    public void testCase12() {

        System.out.println("Test Case 12: Add Products in Cart");

        HomePage homePage = new HomePage(driver);
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);

        // Step 1-3: Launch browser, open URL and verify home page
        homePage.openHomePage();

        Assert.assertTrue(
                homePage.isHomePageVisible(),
                "Home page is not visible"
        );

        // Step 4: Click Products
        homePage.clickProduct();

        Assert.assertTrue(
                productPage.allProductHeadingVisible(),
                "All Products heading is not visible"
        );

        Assert.assertTrue(
                productPage.productsListVisible(),
                "Products list is not visible"
        );

        // Step 5: Hover first product and Add to Cart
        productPage.addFirstProductToCart();

        // Step 6: Click Continue Shopping
        productPage.clickContinueShoppingButton1();

        // Step 7: Hover second product and Add to Cart
        productPage.addSecondProductToCart();

        // Step 8: Click View Cart
        productPage.clickViewCartButton();

        // Step 9: Verify both products are added to Cart
        Assert.assertTrue(
                cartPage.isCartHeadingVisible(),
                "Cart page is not visible"
        );

        Assert.assertTrue(
                cartPage.areBothProductsVisible(),
                "Both products are not added to Cart"
        );

        // Verify product names
        Assert.assertEquals(
                cartPage.getFirstProductName(),
                "Blue Top",
                "First product name is incorrect"
        );

        Assert.assertEquals(
                cartPage.getSecondProductName(),
                "Men Tshirt",
                "Second product name is incorrect"
        );

        // Step 10: Verify product prices
        Assert.assertEquals(
                cartPage.getFirstProductPrice(),
                "Rs. 500",
                "First product price is incorrect"
        );

        Assert.assertEquals(
                cartPage.getSecondProductPrice(),
                "Rs. 400",
                "Second product price is incorrect"
        );

        // Verify product quantities
        Assert.assertEquals(
                cartPage.getFirstProductQuantity(),
                "1",
                "First product quantity is incorrect"
        );

        Assert.assertEquals(
                cartPage.getSecondProductQuantity(),
                "1",
                "Second product quantity is incorrect"
        );

        // Verify individual total prices
        Assert.assertEquals(
                cartPage.getFirstProductTotal(),
                "Rs. 500",
                "First product total price is incorrect"
        );

        Assert.assertEquals(
                cartPage.getSecondProductTotal(),
                "Rs. 400",
                "Second product total price is incorrect"
        );

        System.out.println("Test Case 12 Passed!");
    }
}
