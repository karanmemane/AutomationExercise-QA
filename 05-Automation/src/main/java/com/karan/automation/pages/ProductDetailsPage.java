
package com.karan.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductDetailsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By productName = By.xpath("//div[@class='product-information']/h2");
    private By productCategory = By.xpath("//div[@class='product-information']/p[1]");
    private By productPrice = By.xpath("//div[@class='product-information']/span/span");
    private By productAvailability = By.xpath("//div[@class='product-information']/p[2]");
    private By productCondition = By.xpath("//div[@class='product-information']/p[3]");
    private By productBrand = By.xpath("//div[@class='product-information']/p[4]");
    // TC13 - Product quantity and Add to Cart
    private By quantityInput = By.id("quantity");

    private By addToCartButton = By.xpath("//button[contains(.,'Add to cart')]");

    private By viewCartButton = By.xpath("//div[@id='cartModal']//a[@href='/view_cart']");

    public ProductDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Verify product details page is opened
    public boolean isProductDetailsPageOpened() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(productName)).isDisplayed();
    }

    // Verify all product information is visible
    public boolean areProductDetailsVisible() {

        return driver.findElement(productName).isDisplayed()
                && driver.findElement(productCategory).isDisplayed()
                && driver.findElement(productPrice).isDisplayed()
                && driver.findElement(productAvailability).isDisplayed()
                && driver.findElement(productCondition).isDisplayed()
                && driver.findElement(productBrand).isDisplayed();
    }

    public String getProductName() {
        return driver.findElement(productName).getText();
    }

    // TC13 - Enter product quantity
    public void enterQuantity(String quantity) {

        WebElement quantityField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(quantityInput));

        quantityField.clear();
        quantityField.sendKeys(quantity);
    }

    // TC13 - Click Add to Cart
    public void clickAddToCart() {

        wait.until(
                ExpectedConditions.elementToBeClickable(addToCartButton)).click();
    }

    // TC13 - Click View Cart
    public void clickViewCart() {

        wait.until(
                ExpectedConditions.elementToBeClickable(viewCartButton)).click();
    }
}
