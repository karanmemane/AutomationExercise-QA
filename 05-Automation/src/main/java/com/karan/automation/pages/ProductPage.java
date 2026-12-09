
package com.karan.automation.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {

        private WebDriver driver;
        private WebDriverWait wait;
        private Actions actions;

        // All Products page
        private By allProductsHeading = By.xpath("//h2[normalize-space()='All Products']");

        private By productsList = By.cssSelector(".features_items");

        private By firstViewProduct = By.xpath("(//a[contains(text(),'View Product')])[1]");

        // Product detail page
        private By productInformation = By.cssSelector(".product-information");

        private By productName = By.cssSelector(".product-information h2");

        private By productCategory = By.cssSelector(".product-information p");

        private By productPrice = By.cssSelector(".product-information > span > span");

        private By productAvailability = By
                        .xpath("//div[@class='product-information']//p[contains(.,'Availability:')]");

        private By productCondition = By.xpath("//div[@class='product-information']//p[contains(.,'Condition:')]");

        private By productBrand = By.xpath("//div[@class='product-information']//p[contains(.,'Brand:')]");

        // Search
        private By searchBox = By.id("search_product");

        private By searchButton = By.id("submit_search");

        private By searchedProduct = By.xpath("//h2[normalize-space()='Searched Products']");

        private By productCards = By.cssSelector(".features_items .single-products .productinfo");

        // Test Case 12 - Add Products to Cart
        private By firstProductCard = By.xpath("(//div[contains(@class,'single-products')])[1]");

        private By secondProductCard = By.xpath("(//div[contains(@class,'single-products')])[2]");

        private By addToCartProduct1 = By
                        .xpath("(//div[@class='productinfo text-center']/a[contains(@class,'add-to-cart')])[1]");

        private By addToCartProduct2 = By
                        .xpath("(//div[@class='productinfo text-center']/a[contains(@class,'add-to-cart')])[2]");

        private By continueShoppingButton = By.xpath("//button[normalize-space()='Continue Shopping']");

        private By viewCartButton = By.xpath("//*[@id=\"cartModal\"]/div/div/div[2]/p[2]/a");

        private By viewProductButton = By
                        .xpath("/html/body/section[2]/div/div/div[2]/div[1]/div[2]/div/div[2]/ul/li/a");

        // Constructor
        public ProductPage(WebDriver driver) {
                this.driver = driver;
                this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                this.actions = new Actions(driver);
        }

        // Verify All Products heading
        public boolean allProductHeadingVisible() {
                return wait.until(
                                ExpectedConditions.visibilityOfElementLocated(allProductsHeading)).isDisplayed();
        }

        // Verify products list
        public boolean productsListVisible() {
                return wait.until(
                                ExpectedConditions.visibilityOfElementLocated(productsList)).isDisplayed();
        }

        // Click first View Product
        public void clickFirstViewProduct() {

                WebElement link = wait.until(
                                ExpectedConditions.presenceOfElementLocated(firstViewProduct));

                ((JavascriptExecutor) driver).executeScript(
                                "arguments[0].scrollIntoView({block:'center'});", link);

                ((JavascriptExecutor) driver).executeScript(
                                "arguments[0].click();", link);
        }

        // Verify product information
        public boolean isProductInformationVisible() {
                return wait.until(
                                ExpectedConditions.visibilityOfElementLocated(productInformation)).isDisplayed();
        }

        // Verify product details
        public boolean verifyProductDetails() {

                String name = wait.until(
                                ExpectedConditions.visibilityOfElementLocated(productName)).getText();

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

        // Search product
        public void searchProduct(String keyword) {

                WebElement input = wait.until(
                                ExpectedConditions.visibilityOfElementLocated(searchBox));

                input.clear();
                input.sendKeys(keyword);

                WebElement button = wait.until(
                                ExpectedConditions.presenceOfElementLocated(searchButton));

                ((JavascriptExecutor) driver).executeScript(
                                "arguments[0].click();", button);
        }

        // Verify searched products heading
        public boolean searchedProductVisible() {
                return wait.until(
                                ExpectedConditions.visibilityOfElementLocated(searchedProduct)).isDisplayed();
        }

        // Verify all searched products

        // Verify all searched products
        public boolean verifyAllSearchedProductsVisible(String keyword) {

                List<WebElement> cards = wait.until(
                                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                                                By.cssSelector(".features_items .product-image-wrapper")));

                if (cards.isEmpty()) {
                        System.out.println("No products found for search.");
                        return false;
                }

                System.out.println("Products found: " + cards.size());

                for (WebElement card : cards) {

                        String productText = card.getText().toLowerCase().trim();

                        System.out.println(
                                        "Product Details: " + productText.replace("\n", " | "));

                        if (!card.isDisplayed()) {
                                System.out.println("Product is not displayed.");
                                return false;
                        }

                        if (!productText.contains(keyword.toLowerCase())) {
                                System.out.println(
                                                "Product does not match search keyword: " + productText);
                                return false;
                        }
                }

                return true;
        }

        // Test Case 12 - Hover over first product and Add to Cart
        public void addFirstProductToCart() {

                WebElement product = wait.until(
                                ExpectedConditions.visibilityOfElementLocated(firstProductCard));

                actions.moveToElement(product).perform();

                clickAddToCart(addToCartProduct1);

                // Wait until the Add to Cart confirmation modal appears
                wait.until(
                                ExpectedConditions.visibilityOfElementLocated(
                                                By.id("cartModal")));
        }

        // Test Case 12 - Continue Shopping
        public void clickContinueShoppingButton1() {

                WebElement button = wait.until(
                                ExpectedConditions.elementToBeClickable(continueShoppingButton));

                button.click();
        }

        // Test Case 12 - Hover over second product and Add to Cart
        public void addSecondProductToCart() {

                WebElement product = wait.until(
                                ExpectedConditions.visibilityOfElementLocated(secondProductCard));

                actions.moveToElement(product).perform();

                clickAddToCart(addToCartProduct2);
        }

        // Test Case 12 - View Cart
        public void clickViewCartButton() {

                WebElement button = wait.until(
                                ExpectedConditions.elementToBeClickable(viewCartButton));

                button.click();
        }

        public void clickViewProductButton() {

                WebElement button = wait.until(
                                ExpectedConditions.elementToBeClickable(viewProductButton));

                button.click();
        }

        private void clickAddToCart(By locator) {

                WebElement button = wait.until(
                                ExpectedConditions.presenceOfElementLocated(locator));

                ((JavascriptExecutor) driver).executeScript(
                                "arguments[0].scrollIntoView({block: 'center'});", button);

                wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

                ((JavascriptExecutor) driver).executeScript(
                                "arguments[0].click();", button);
        }

}
