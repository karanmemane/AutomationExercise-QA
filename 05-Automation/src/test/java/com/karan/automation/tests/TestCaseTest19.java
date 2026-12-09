
package com.karan.automation.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.karan.automation.pages.BrandsPage;

public class TestCaseTest19 extends BaseTest {

    @Test
    public void testCase19() {

        // Step 1 & 2: Launch browser and navigate to website
        driver.get("https://automationexercise.com");

        // Step 3: Click Products button
        driver.findElement(By.xpath("//a[@href='/products']")).click();

        BrandsPage brandsPage = new BrandsPage(driver);

        // Step 4: Verify Brands section is visible
        Assert.assertTrue(
                brandsPage.isBrandsSectionVisible(),
                "Brands section is not visible");

        Assert.assertTrue(
                brandsPage.getBrandCount() > 0,
                "No brands are available");

        System.out.println("Total Brands: " + brandsPage.getBrandCount());

        // Step 5: Click first brand - Polo
        brandsPage.clickPoloBrand();

        // Step 6: Verify Polo brand page and products
        String poloUrl = brandsPage.getCurrentUrl();

        System.out.println("Polo Page URL: " + poloUrl);

        Assert.assertTrue(
                poloUrl.contains("/brand_products/Polo"),
                "User is not navigated to Polo brand page");

        String poloTitle = brandsPage.getPageTitle();

        System.out.println("Polo Brand Page Title: [" + poloTitle + "]");

        Assert.assertTrue(
                poloTitle.toUpperCase().contains("POLO"),
                "Polo brand page title does not match. Actual: " + poloTitle);

        Assert.assertTrue(
                brandsPage.areBrandProductsDisplayed(),
                "Polo brand products are not displayed");

        System.out.println("First Brand: Polo");
        System.out.println("Polo products are displayed successfully.");

        // Step 7: Click another brand - H&M
        brandsPage.clickHMBrand();

        // Step 8: Verify H&M brand page and products
        String hmUrl = brandsPage.getCurrentUrl();

        System.out.println("H&M Page URL: " + hmUrl);

        Assert.assertTrue(
                hmUrl.contains("/brand_products/H"),
                "User is not navigated to H&M brand page");

        String hmTitle = brandsPage.getPageTitle();

        System.out.println("H&M Brand Page Title: [" + hmTitle + "]");

        Assert.assertTrue(
                hmTitle.toUpperCase().contains("H&M"),
                "H&M brand page title does not match. Actual: " + hmTitle);

        Assert.assertTrue(
                brandsPage.areBrandProductsDisplayed(),
                "H&M brand products are not displayed");

        System.out.println("Second Brand: H&M");
        System.out.println("H&M products are displayed successfully.");
    }
}
