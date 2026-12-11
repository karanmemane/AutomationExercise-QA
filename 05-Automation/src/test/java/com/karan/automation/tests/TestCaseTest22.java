package com.karan.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.karan.automation.pages.HomePage;

public class TestCaseTest22 extends BaseTest {

    @Test
    public void testCase22() {
        System.out.println("Test Case 22: Verify Recommended Items");
        HomePage homePage = new HomePage(driver);
        homePage.openHomePage();
        
        Assert.assertTrue(homePage.isHomePageVisible(), "Home page is not visible!");
        
        homePage.scrollToRecommendedItems();
        Assert.assertTrue(
                homePage.isRecommendedItemsHeadingVisible(),
                "Recommended Items section is not visible!"
        );
        System.out.println("Recommended Items section is visible.");

        homePage.clickRecommendedProductAddToCart();
        homePage.clickRecommendedProductViewCart();

        Assert.assertTrue(
                homePage.isRecommendedProductVisibleInCart("Winter Top"),
                "Recommended product is not visible in the cart!"
        );

        System.out.println("Recommended product is visible in the cart.");
    }
}
