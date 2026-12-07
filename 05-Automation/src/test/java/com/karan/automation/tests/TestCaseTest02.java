package com.karan.automation.tests;

import org.testng.annotations.Test;
import org.testng.Assert;
import com.karan.automation.pages.HomePage;
import com.karan.automation.pages.LoginPage;
import com.karan.automation.pages.AccountPage;
import com.karan.automation.utils.AccountApiHelper;
import com.karan.automation.utils.AccountApiHelper.TestUser;

public class TestCaseTest02 extends BaseTest {

    @Test
    public void testCase02() {
        TestUser user = AccountApiHelper.createUniqueUser();

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        AccountPage accountPage = new AccountPage(driver);
        System.out.println(
                "Test Case 02: Verify that an existing user can log in successfully.");
        homePage.openHomePage();

        Assert.assertTrue(
                homePage.isHomePageVisible(),
                "Home page is not visible!");
        homePage.clickSignupLogin();
        Assert.assertTrue(
                loginPage.isLoginHeadingVisible(),
                "Login to your account heading is not visible!");
        loginPage.enterLoginEmail(user.email());
        loginPage.enterLoginPassword(user.password());
        loginPage.clickLoginButton();
        System.out.println("Current URL: " + driver.getCurrentUrl());

        System.out.println(
                "Login error: " + loginPage.getLoginErrorMessage());
        System.out.println("Current URL: " + driver.getCurrentUrl());

        System.out.println(
                "Login error visible: " + loginPage.isLoginErrorVisible());

        Assert.assertTrue(
                accountPage.isLoggedInAsUser(user.name()),
                "Logged in as " + user.name() + " is not visible!");

        System.out.println("Current URL: " + driver.getCurrentUrl());

        System.out.println(
                "Login error visible: " + loginPage.isLoginErrorVisible());

        System.out.println(
                "Logged-in username visible: "
                        + accountPage.isLoggedInAsUser(user.name()));

        homePage.clickDeleteAccount();
        Assert.assertTrue(
                accountPage.isAccountDeleted(),
                "ACCOUNT DELETED! message is not visible!");
    }
}