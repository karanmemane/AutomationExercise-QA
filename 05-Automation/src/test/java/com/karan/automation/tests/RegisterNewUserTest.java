
package com.karan.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.karan.automation.pages.HomePage;
import com.karan.automation.pages.SignupPage;
import com.karan.automation.pages.AccountPage;

public class RegisterNewUserTest extends BaseTest {

    @Test
    public void registerNewUser() {

        // Initialize Page Objects
        HomePage homePage = new HomePage(driver);
        SignupPage signupPage = new SignupPage(driver);
        AccountPage accountPage = new AccountPage(driver);

        // Test data
        String username = "Karan Test12";
        String email = "karan1234test@mail.com";
        String password = "1234567";

        System.out.println(
            "Test: Register a New User"
        );

        System.out.println(
            "Registration Email: " + email
        );

        // Step 1 and 2: Open browser and navigate to website
        homePage.openHomePage();

        // Step 3: Verify home page
        Assert.assertTrue(
            homePage.isHomePageVisible(),
            "Home page is not visible!"
        );

        // Step 4: Click Signup / Login
        homePage.clickSignupLogin();

        // Step 5: Verify New User Signup
        Assert.assertTrue(
            signupPage.isNewUserSignupVisible(),
            "New User Signup heading is not visible!"
        );

        // Step 6: Enter name and email
        signupPage.registerUserName(username);
        signupPage.registerUserEmail(email);

        // Step 7: Click Signup
        signupPage.clickSignupButton();

        // Step 8: Verify Account Information
        Assert.assertTrue(
            signupPage.isAccountInformationVisible(),
            "ENTER ACCOUNT INFORMATION is not visible!"
        );

        // Step 9: Fill personal information
        signupPage.selectTitleMr();
        signupPage.enterPassword(password);
        signupPage.selectDay("1");
        signupPage.selectMonth("1");
        signupPage.selectYear("2000");

        // Step 10 and 11: Select preferences
        signupPage.selectNewsletter();
        signupPage.selectSpecialOffers();

        // Step 12: Fill address information
        signupPage.enterFirstName("Karan");
        signupPage.enterLastName("Test12");
        signupPage.enterCompany("Test Company");
        signupPage.enterAddress("123 Test Street");
        signupPage.enterAddress2("Apt 456");
        signupPage.selectCountry("United States");
        signupPage.enterState("Test State");
        signupPage.enterCity("Test City");
        signupPage.enterZipcode("12345");
        signupPage.enterMobileNumber("1234567890");

        // Step 13: Create account
        signupPage.clickCreateAccountButton();

        // Step 14: Verify account created
        Assert.assertTrue(
            accountPage.isAccountCreated(),
            "ACCOUNT CREATED! message is not visible!"
        );

        // Step 15: Click Continue
        accountPage.clickContinueButton();

        // Step 16: Verify logged-in username
        Assert.assertTrue(
            accountPage.isLoggedInAsUser(username),
            "Logged in as " + username + " is not visible!"
        );

        System.out.println(
            "New user registered and logged in successfully!"
        );

        // Do not delete the account.
        // This account is intended for reuse in TC02 and TC04.
    }
}
