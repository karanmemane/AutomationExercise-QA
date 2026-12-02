
package com.karan.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.karan.automation.pages.HomePage;
import com.karan.automation.pages.CartPage;

public class TestCaseTest11 extends BaseTest {

    @Test
    public void testCase11() {

        System.out.println("Test Case 11: Verify Subscription in Cart Page");

        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        // Step 1 & 2: Launch browser and navigate to URL
        homePage.openHomePage();

        // Step 3: Verify home page
        Assert.assertTrue(
                homePage.isHomePageVisible(),
                "Home page is not visible"
        );

        // Step 4: Click Cart
        homePage.clickCartLink();

        // Step 5: Scroll down to footer
        cartPage.scrollToFooter();

        // Step 6: Verify Subscription heading
        Assert.assertTrue(
                cartPage.isSubscriptionHeadingVisible(),
                "Subscription heading is not visible"
        );

        // Step 7: Enter email and subscribe
        cartPage.subscribeEmail("test@example.com");

        // Step 8: Verify success message
        Assert.assertTrue(
                cartPage.isSuccessSubscribeMessageVisible(),
                "Subscription success message is not visible"
        );
    }
}
