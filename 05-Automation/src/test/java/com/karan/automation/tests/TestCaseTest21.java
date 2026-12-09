
package com.karan.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.karan.automation.pages.HomePage;
import com.karan.automation.pages.ProductPage;
import com.karan.automation.pages.ReviewPage;

public class TestCaseTest21 extends BaseTest {

    @Test
    public void testCase21() {

        System.out.println("Test Case 21: Add Review on Product");

        HomePage homePage = new HomePage(driver);
        ReviewPage reviewPage = new ReviewPage(driver);
        ProductPage productPage = new ProductPage(driver);

        // Step 1 & 2: Launch browser and navigate to website
        homePage.openHomePage();

        // Step 3: Verify home page
        Assert.assertTrue(
                homePage.isHomePageVisible(),
                "Home page is not visible");

        // Step 4: Click Products button
        homePage.clickProduct();

        // Step 5: Verify ALL PRODUCTS heading
        Assert.assertTrue(
                productPage.allProductHeadingVisible(),
                "ALL PRODUCTS heading is not visible");

        // Step 6: Click View Product
        homePage.clickFirstProductViewProduct();

        // Step 7: Verify Write Your Review section
        Assert.assertTrue(
                reviewPage.isWriteYourReviewSectionVisible(),
                "Write Your Review section is not visible");

        // Step 8: Enter name
        reviewPage.enterName("John Doe");

        // Step 9: Enter email
        reviewPage.enterEmail("john.doe@example.com");

        // Step 10: Enter review
        reviewPage.enterReview("This is a great product!");

        // Step 11: Click Submit Review
        reviewPage.clickSubmitReviewButton();

        // Step 12: Verify success message
        Assert.assertTrue(
                reviewPage.isReviewSuccessMessageDisplayed(),
                "Review success message is not displayed");

        System.out.println("Product review submitted successfully.");
    }
}
