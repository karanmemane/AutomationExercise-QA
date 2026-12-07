
package com.karan.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.karan.automation.pages.CategoryPage;
import com.karan.automation.pages.HomePage;

public class TestCaseTest18 extends BaseTest {

    @Test
    public void testCase18() {

        System.out.println("Test Case 18: Verify Category Products");

        HomePage homePage = new HomePage(driver);
        CategoryPage categoryPage = new CategoryPage(driver);

        // Step 1 & 2: Launch browser and navigate to website
        homePage.openHomePage();

        Assert.assertTrue(
            homePage.isHomePageVisible(),
            "Home page is not visible!"
        );

        // Step 3: Verify categories are visible
        Assert.assertTrue(
            categoryPage.isCategorySectionVisible(),
            "Categories are not visible!"
        );

        // Step 4: Click Women category
        categoryPage.clickWomenCategory();

        // Step 5: Click Dress
        categoryPage.clickWomenDress();

        // Step 6: Verify Women - Dress Products
        Assert.assertEquals(
            categoryPage.getCategoryPageHeadingText(),
            "WOMEN - DRESS PRODUCTS",
            "Incorrect Women category page heading!"
        );

        // Step 7: Click Men category
        categoryPage.clickMenCategory();

        // Click Jeans under Men
        categoryPage.clickMenJeans();

        // Step 8: Verify Men - Jeans Products
        Assert.assertEquals(
            categoryPage.getCategoryPageHeadingText(),
            "MEN - JEANS PRODUCTS",
            "Incorrect Men category page heading!"
        );
    }
}
