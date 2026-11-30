
package com.karan.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.karan.automation.pages.HomePage;
import com.karan.automation.pages.TestCasesPage;

public class TestCaseTest07 extends BaseTest {

    @Test
    public void testCase07() {

        System.out.println("Test Case 7: Verify Test Cases Page");

        HomePage homePage = new HomePage(driver);
        TestCasesPage testCasesPage = new TestCasesPage(driver);

        homePage.openHomePage();

        Assert.assertTrue(homePage.isHomePageVisible(),
                "Home page is not visible!");

        homePage.clickTestCases();

        Assert.assertTrue(testCasesPage.testCasesHeadingVisible(),
                "Test Cases page heading is not visible!");
    }
}
