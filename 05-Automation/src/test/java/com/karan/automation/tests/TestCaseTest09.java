package com.karan.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.karan.automation.pages.HomePage;
import com.karan.automation.pages.ProductPage;

public class TestCaseTest09 extends BaseTest {

    @Test
    public void testCase09() {

        System.out.println("Test Case 9: Search Product");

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

        productPage.searchProduct("Tshirt");

        Assert.assertTrue(productPage.searchedProductVisible(),
                "'Searched Products' heading is not visible!");

        Assert.assertTrue(productPage.verifyAllSearchedProductsVisible("shirt"),
                "Searched products are not all visible or related to the search!");
        
        System.out.println("Test Case 09 PASSED");
    }
}