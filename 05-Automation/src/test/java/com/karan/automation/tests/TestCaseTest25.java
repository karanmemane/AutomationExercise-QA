
package com.karan.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.karan.automation.pages.HomePage;

public class TestCaseTest25 extends BaseTest {

    @Test
    public void testCase25() {

        System.out.println("Test Case 25: Verify Scroll Up and Scroll Down Functionality");

        HomePage homePage = new HomePage(driver);

        // Step 1 & 2: Launch browser and open homepage
        homePage.openHomePage();

        // Step 3: Verify homepage
        Assert.assertTrue(
                homePage.isHomePageVisible(),
                "Home page is not visible!"
        );

        // Step 4: Scroll down
        homePage.scrollToBottom();

        // Step 5: Verify Subscription heading
        Assert.assertTrue(
                homePage.isSubscriptionHeadingVisible(),
                "Subscription section is not visible!"
        );

        // Step 6: Click scroll-up arrow
        homePage.clickScrollUpArrow();

        // Step 7: Verify homepage heading
        Assert.assertTrue(
                homePage.isScrollUpTextVisible(),
                "Scroll up text is not visible!"
        );

        System.out.println("Test Case 25 Passed!");
    }
}
