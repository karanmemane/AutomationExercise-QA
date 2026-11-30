package com.karan.automation.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // All Products page
    private By allProductsHeading = By.xpath("//h2[normalize-space()='All Products']");
    private By productsList = By.cssSelector(".features_items");
    private By firstViewProduct = By.xpath("(//a[contains(text(),'View Product')])[1]");

    // Product detail page
    private By productInformation = By.cssSelector(".product-information");
    private By productName = By.cssSelector(".product-information h2");
    private By productCategory = By.cssSelector(".product-information p");
    private By productPrice = By.cssSelector(".product-information > span > span");
    private By productAvailability = By.xpath("//div[@class='product-information']//p[contains(.,'Availability:')]");
    private By productCondition = By.xpath("//div[@class='product-information']//p[contains(.,'Condition:')]");
    private By productBrand = By.xpath("//div[@class='product-information']//p[contains(.,'Brand:')]");

    // Search
    private By searchBox = By.id("search_product");
    private By searchButton = By.id("submit_search");
    private By searchedProduct = By.xpath("//h2[normalize-space()='Searched Products']");
    private By productCards = By.cssSelector(".features_items .single-products .productinfo");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean allProductHeadingVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(allProductsHeading)).isDisplayed();
    }

    public boolean productsListVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productsList)).isDisplayed();
    }

    public void clickFirstViewProduct() {
        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(firstViewProduct));
        // JS click avoids ad overlays intercepting the click on this site
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", link);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);
    }

    public boolean isProductInformationVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productInformation)).isDisplayed();
    }

    public boolean verifyProductDetails() {
        String name = wait.until(ExpectedConditions.visibilityOfElementLocated(productName)).getText();
        String category = driver.findElement(productCategory).getText();
        String price = driver.findElement(productPrice).getText();
        String availability = driver.findElement(productAvailability).getText();
        String condition = driver.findElement(productCondition).getText();
        String brand = driver.findElement(productBrand).getText();

        System.out.println("Product Name: " + name);
        System.out.println("Product Category: " + category);
        System.out.println("Product Price: " + price);
        System.out.println("Product Availability: " + availability);
        System.out.println("Product Condition: " + condition);
        System.out.println("Product Brand: " + brand);

        return name.equals("Blue Top")
                && category.contains("Women > Tops")
                && price.equals("Rs. 500")
                && availability.contains("In Stock")
                && condition.contains("New")
                && brand.contains("Polo");
    }

    public void searchProduct(String keyword) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        input.clear();
        input.sendKeys(keyword);

        WebElement button = wait.until(ExpectedConditions.presenceOfElementLocated(searchButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
    }

    public boolean searchedProductVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchedProduct)).isDisplayed();
    }

    public boolean verifyAllSearchedProductsVisible(String keyword) {
        List<WebElement> cards = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(productCards));

        if (cards.isEmpty()) {
            System.out.println("No products found for search");
            return false;
        }

        System.out.println("Products found: " + cards.size());

        for (WebElement card : cards) {
            String text = card.getText().toLowerCase();
            System.out.println("Product: " + text.replace("\n", " | "));

            if (!card.isDisplayed() || !text.contains(keyword.toLowerCase())) {
                System.out.println("FAILED on product: " + text);
                return false;
            }
        }
        return true;
        
    }
}