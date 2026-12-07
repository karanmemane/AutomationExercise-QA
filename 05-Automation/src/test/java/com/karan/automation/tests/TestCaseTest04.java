
package com.karan.automation.tests;

import org.testng.annotations.Test;
import org.testng.Assert;

import com.karan.automation.pages.HomePage;
import com.karan.automation.pages.LoginPage;
import com.karan.automation.pages.AccountPage;
import com.karan.automation.pages.LogoutPage;
import com.karan.automation.utils.AccountApiHelper;
import com.karan.automation.utils.AccountApiHelper.TestUser;

public class TestCaseTest04 extends BaseTest {

    @Test
    public void testCase04() {
        TestUser user = AccountApiHelper.createUniqueUser();

        try {
            HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        AccountPage accountPage = new AccountPage(driver);
        LogoutPage logoutPage = new LogoutPage(driver);

        System.out.println(
                "Test Case 04: Verify that a user can log in and logout successfully.");

        homePage.openHomePage();

        Assert.assertTrue(
                homePage.isHomePageVisible(),
                "Home page is not visible!");

        homePage.clickSignupLogin();

        Assert.assertTrue(
                loginPage.isLoginHeadingVisible(),
                "Login heading is not visible!");

            loginPage.enterLoginEmail(user.email());
            loginPage.enterLoginPassword(user.password());
            loginPage.clickLoginButton();

            Assert.assertTrue(
                    accountPage.isLoggedInAsUser(user.name()),
                    "Logged in as " + user.name() + " is not visible!");
            System.out.println("Current URL: " + driver.getCurrentUrl());

            System.out.println(
                    "Login error visible: " + loginPage.isLoginErrorVisible());

            System.out.println(
                    "Logged-in username visible: "
                            + accountPage.isLoggedInAsUser(user.name()));

            logoutPage.clickLogoutButton();

            Assert.assertTrue(
                    loginPage.isLoginHeadingVisible(),
                    "Login page is not visible after logout!");
        } finally {
            AccountApiHelper.deleteUser(user.email(), user.password());
        }
    }
}
