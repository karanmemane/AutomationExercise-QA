
package com.karan.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.karan.automation.pages.HomePage;
import com.karan.automation.pages.ProductPage;

public class TestCaseTest08 extends BaseTest {

    @Test
    public void testCase08() {

        System.out.println("Test Case 8: Verify All Products and Product Detail Page");

        HomePage homePage = new HomePage(driver);
        ProductPage productPage = new ProductPage(driver);

        homePage.openHomePage();

        Assert.assertTrue(homePage.isHomePageVisible(),
                "Home page is not visible!");

        homePage.clickProduct();

        Assert.assertTrue(productPage.allProductHeadingVisible(),
                "All Products page is not visible!");

        Assert.assertTrue(productPage.productsListVisible(),
                "Products list is not visible!");

        productPage.clickFirstViewProduct();

        Assert.assertTrue(productPage.isProductInformationVisible(),
                "Product details are not visible!");

        Assert.assertTrue(productPage.verifyProductDetails(),
                "Product details verification failed!");
    }
}
