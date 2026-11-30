
package com.karan.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.karan.automation.pages.HomePage;

public class TestCaseTest10 extends BaseTest {

    @Test
    public void testCase10() {

        System.out.println("Test Case 10: Verify Subscription in home page");

        HomePage homePage = new HomePage(driver);

        homePage.openHomePage();

        Assert.assertTrue(homePage.isHomePageVisible(),
                "Home page is not visible!");

        Assert.assertTrue(homePage.isSubscriptionHeadingVisible(),
                "Subscription heading is not visible!");

        homePage.subscribeEmail("katrr@mail.com");

        homePage.sendButtonSubscribemail();

        Assert.assertTrue(homePage.successSubscribeMessageVisible(),
                "Subscription success message is not visible!");
    }
}
