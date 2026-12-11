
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

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Home Page Locators
    private By signupLoginButton = By.linkText("Signup / Login");
    private By productsLink = By.cssSelector("#header a[href='/products']");
    private By contactUsLink = By.cssSelector("#header a[href='/contact_us']");
    private By testCasesLink = By.cssSelector("#header a[href='/test_cases']");

    // Subscription Locators
    private By subscriptionHeading = By.xpath("//h2[contains(text(),'Subscription')]");
    private By subscribeEmailBox = By.id("susbscribe_email");
    private By subscribeButton = By.id("subscribe");
    private By successSubscribe = By.id("success-subscribe");
    private By cartLink = By.xpath("//*[@id='header']/div/div/div/div[2]/div/ul/li[3]/a");
    private By firstProductViewButton = By.xpath("//a[@href='/product_details/1']");
    private By deleteAccountButton = By
            .cssSelector("#header > div > div > div > div.col-sm-8 > div > ul > li:nth-child(5) > a");
    private By recommendedItemsHeading = By.cssSelector(".recommended_items h2.title");

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Open Home Page
    public void openHomePage() {
        driver.get("https://automationexercise.com/");
    }

    // Verify Home Page
    public boolean isHomePageVisible() {
        String actualTitle = driver.getTitle();

        System.out.println("Actual Page Title: " + actualTitle);

        return actualTitle.contains("Automation Exercise");
    }

    // Click Signup / Login
    public void clickSignupLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(signupLoginButton)).click();
    }

    // Click Contact Us
    public void clickContactUs() {
        wait.until(ExpectedConditions.elementToBeClickable(contactUsLink)).click();
    }

    // Click Test Cases
    public void clickTestCases() {
        wait.until(ExpectedConditions.elementToBeClickable(testCasesLink)).click();
    }

    // Click Products
    public void clickProduct() {
        WebElement products = wait.until(
                ExpectedConditions.presenceOfElementLocated(productsLink));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", products);
    }

    public void clickDeleteAccount() {

        WebElement deleteAccount = wait.until(
                ExpectedConditions.visibilityOfElementLocated(deleteAccountButton));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                deleteAccount);

        wait.until(ExpectedConditions.elementToBeClickable(deleteAccount));

        js.executeScript("arguments[0].click();", deleteAccount);
    }

    // Verify Subscription Heading
    public boolean isSubscriptionHeadingVisible() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(subscriptionHeading)).isDisplayed();
    }

    // Enter Subscription Email
    public void subscribeEmail(String email) {
        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(subscribeEmailBox));

        input.clear();
        input.sendKeys(email);
    }

    // Click Subscribe Button
    public void sendButtonSubscribemail() {
        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(subscribeButton));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", button);
    }

    // Verify Subscription Success Message
    public boolean successSubscribeMessageVisible() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(successSubscribe)).isDisplayed();
    }

    public void clickCartLink() {
        WebElement cart = wait.until(
                ExpectedConditions.presenceOfElementLocated(cartLink));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", cart);
    }

    // Scroll to Footer
    public void scrollToFooter() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
    }

    // TC13 - Click View Product for first product
    public void clickFirstProductViewProduct() {

        WebElement viewProduct = wait.until(
                ExpectedConditions.elementToBeClickable(firstProductViewButton));

        viewProduct.click();
    }

    public boolean isRecommendedItemsHeadingVisible() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(recommendedItemsHeading)).isDisplayed();
    }

    public void clickRecommendedProductAddToCart() {

        By addToCartButton = By.xpath(
                "//*[@id=\"recommended-item-carousel\"]/div/div[2]/div[2]/div/div/div/a");

        WebElement addToCart = wait.until(
                ExpectedConditions.visibilityOfElementLocated(addToCartButton));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                addToCart);

        wait.until(
                ExpectedConditions.elementToBeClickable(addToCart)).click();
    }

    public void clickRecommendedProductViewCart() {
        By recommendedProductViewCart = By.xpath("//*[@id=\'cartModal\']/div/div/div[2]/p[2]/a/u");

        WebElement viewProduct = wait.until(
                ExpectedConditions.elementToBeClickable(recommendedProductViewCart));

        viewProduct.click();
    }

    public void scrollToRecommendedItems() {
        WebElement element = driver.findElement(By.xpath("//div[@class='recommended_items']"));
        new Actions(driver).scrollToElement(element).perform();
    }

    public boolean isRecommendedProductVisibleInCart(String expectedProduct) {
        // Wait until the cart table rows are visible on the Cart page
        List<WebElement> cartRows = wait.until(
                ExpectedConditions
                        .visibilityOfAllElementsLocatedBy(By.xpath("//table[@id='cart_info_table']/tbody/tr")));

        // Iterate through each row to check the product name
        for (WebElement row : cartRows) {
            String actualProduct = row.findElement(By.xpath(".//td[@class='cart_description']//a")).getText();

            if (actualProduct.equalsIgnoreCase(expectedProduct)) {
                return true;
            }
        }
        return false;
    }

    public void scrollToBottom() {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "window.scrollTo(0, document.body.scrollHeight);");
    }

    public void clickScrollUpArrow() {

        WebElement arrow = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("scrollUp")));

        wait.until(
                ExpectedConditions.elementToBeClickable(arrow));

        arrow.click();
    }

    public boolean isScrollUpTextVisible() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        try {
            WebElement heading = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//div[@id='slider-carousel']/div/div[1]/div[1]/h2")));

            return heading.isDisplayed();

        } catch (Exception e) {
            return false;
        }
    }

    public void scrollToTop() {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollTo(0, 0);");

    }
}
