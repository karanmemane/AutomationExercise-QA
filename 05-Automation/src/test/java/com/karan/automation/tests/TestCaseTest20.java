
package com.karan.automation.tests;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.karan.automation.pages.ProductPage;
import com.karan.automation.pages.HomePage;
import com.karan.automation.pages.LoginPage;
import com.karan.automation.utils.AccountApiHelper;
import com.karan.automation.utils.AccountApiHelper.TestUser;

public class TestCaseTest20 extends BaseTest {

    private final String searchProduct = "Tshirt";

    @Test
    public void testCase20() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        // Create a new test account through API
        TestUser testUser = AccountApiHelper.createUniqueUser();
        HomePage homePage = new HomePage(driver);
        System.out.println("Test account created: " + testUser.email());

        // Step 1 & 2: Launch browser and navigate to website
        driver.get("https://automationexercise.com");

        // Step 3: Click Products button
        driver.findElement(By.xpath("//a[@href='/products']")).click();

        ProductPage productPage = new ProductPage(driver);

        // Step 4: Verify ALL PRODUCTS page
        Assert.assertTrue(
                driver.getCurrentUrl().contains("/products"),
                "User is not navigated to Products page");

        System.out.println("ALL PRODUCTS page is displayed.");

        // Step 5: Search for product
        productPage.searchProduct(searchProduct);

        // Step 6: Verify SEARCHED PRODUCTS heading
        Assert.assertTrue(
                productPage.searchedProductVisible(),
                "SEARCHED PRODUCTS heading is not visible");

        System.out.println("SEARCHED PRODUCTS heading is visible.");

        // Step 8: Add searched products to cart
        productPage.addFirstProductToCart();
        productPage.clickContinueShoppingButton1();

        productPage.addSecondProductToCart();
        productPage.clickContinueShoppingButton1();

        System.out.println("Searched products added to cart.");

        // Step 9: Open Cart page
        homePage.clickCartLink();

        List<String> productsBeforeLogin = getCartProductNames(wait);

        Assert.assertFalse(
                productsBeforeLogin.isEmpty(),
                "Cart is empty before login");

        System.out.println(
                "Products before login: " + productsBeforeLogin);

        // Step 10: Click Signup / Login
        driver.findElement(By.xpath("//a[@href='/login']")).click();

        LoginPage loginPage = new LoginPage(driver);

        // Login using API-created account
        loginPage.enterLoginEmail(testUser.email());
        loginPage.enterLoginPassword(testUser.password());
        loginPage.clickLoginButton();

        // Verify successful login
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[@href='/logout']")));

        System.out.println("User logged in successfully.");

        // Step 11: Navigate to Cart page again
        driver.findElement(By.xpath("//a[@href='/view_cart']")).click();

        // Step 12: Verify cart products after login
        List<String> productsAfterLogin = getCartProductNames(wait);

        System.out.println(
                "Products after login: " + productsAfterLogin);

        Assert.assertEquals(
                productsAfterLogin,
                productsBeforeLogin,
                "Cart products are different after login");

        System.out.println(
                "All searched products remain in cart after login.");
    }

    // Get product names displayed in the cart
    private List<String> getCartProductNames(WebDriverWait wait) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#cart_info")));

        List<WebElement> productElements = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.cssSelector(
                                "#cart_info_table .cart_description h4 a")));

        List<String> productNames = new ArrayList<>();

        for (WebElement product : productElements) {
            productNames.add(product.getText().trim());
        }

        return productNames;
    }
}
