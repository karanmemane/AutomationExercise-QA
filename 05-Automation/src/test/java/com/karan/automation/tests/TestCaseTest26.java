
package com.karan.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.karan.automation.pages.HomePage;

public class TestCaseTest26 extends BaseTest {

    @Test
    public void testCase26() {

        System.out.println("Test Case 26: Verify Scroll Up without Arrow Button");

        HomePage homePage = new HomePage(driver);

        // Step 1 & 2: Launch browser and open homepage
        homePage.openHomePage();

        // Step 3: Verify homepage
        Assert.assertTrue(
                homePage.isHomePageVisible(),
                "Home page is not visible!"
        );

        System.out.println("Home page is visible successfully.");

        // Step 4: Scroll down to bottom
        homePage.scrollToBottom();

        // Step 5: Verify Subscription heading
        Assert.assertTrue(
                homePage.isSubscriptionHeadingVisible(),
                "Subscription section is not visible!"
        );

        System.out.println("Subscription section is visible.");

        // Step 6: Scroll up without clicking arrow
        homePage.scrollToTop();

        // Step 7: Verify homepage heading
        Assert.assertTrue(
                homePage.isScrollUpTextVisible(),
                "Homepage heading is not visible after scrolling up!"
        );

        System.out.println("Page scrolled up successfully.");
        System.out.println("Test Case 26 Passed!");
    }
}
