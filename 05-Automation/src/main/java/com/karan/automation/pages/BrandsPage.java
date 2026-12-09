
package com.karan.automation.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BrandsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    // Brands section
    private By brandsSection = By.cssSelector(".brands_products");

    // Brands heading
    private By brandsHeading = By.cssSelector(".brands_products h2");

    // All brand links
    private By brandLinks = By.cssSelector(".brands_products .brands-name ul li a");

    // Individual brand names (based on href)
    private By poloBrand = By.cssSelector("a[href='/brand_products/Polo']");

    private By hmBrand = By.cssSelector("a[href='/brand_products/H&M']");

    private By madameBrand = By.cssSelector("a[href='/brand_products/Madame']");

    private By mastHarbourBrand = By.cssSelector("a[href='/brand_products/Mast & Harbour']");

    private By babyhugBrand = By.cssSelector("a[href='/brand_products/Babyhug']");

    private By allenSollyJuniorBrand = By.cssSelector("a[href='/brand_products/Allen Solly Junior']");

    private By kookieKidsBrand = By.cssSelector("a[href='/brand_products/Kookie Kids']");

    private By bibaBrand = By.cssSelector("a[href='/brand_products/Biba']");

    // Brand products
    private By brandProducts = By.cssSelector(".features_items .product-image-wrapper");

    // Brand page heading
    private By pageTitle = By.cssSelector(".title.text-center");

    public BrandsPage(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10));
    }

    // Verify Brands section is visible
    public boolean isBrandsSectionVisible() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(brandsSection)).isDisplayed();
    }

    // Verify Brands heading is visible
    public boolean isBrandsHeadingVisible() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(brandsHeading)).isDisplayed();
    }

    // Get all brand links
    public List<WebElement> getBrandLinks() {
        return wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(brandLinks));
    }

    // Get total number of brands
    public int getBrandCount() {
        return getBrandLinks().size();
    }

    // Get brand name without product count
    public String getBrandName(WebElement brand) {
        return brand.getText()
                .replaceFirst("^\\(\\d+\\)", "")
                .trim();
    }

    // Get all brand names
    public List<String> getAllBrandNames() {
        return getBrandLinks().stream()
                .map(this::getBrandName)
                .toList();
    }

    // Get product count of a particular brand
    public int getBrandProductCount(WebElement brand) {
        String text = brand.findElement(By.tagName("span")).getText();
        return Integer.parseInt(
                text.replaceAll("[^0-9]", ""));
    }

    // Click any brand by name
    public void clickBrand(String brandName) {

        By brand = By.xpath(
                "//div[@class='brands_products']//a[contains(@href,"
                        + "'" + brandName + "')]");

        wait.until(
                ExpectedConditions.elementToBeClickable(brand)).click();
    }

    // Verify brand products are displayed
    public boolean areBrandProductsDisplayed() {
        List<WebElement> products = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(brandProducts));

        return !products.isEmpty();
    }

    // Get brand page heading
    public String getPageTitle() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
    }

    // Get current URL
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    // Click Polo brand
    public void clickPoloBrand() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@href='/brand_products/Polo']"))).click();
    }

    public void poloBrandHeadingVisible() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[contains(text(),'Polo Products')]")));
    }

    // Click H&M brand
    public void clickHMBrand() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@href='/brand_products/H&M']"))).click();
    }

    // Click Madame brand
    public void clickMadameBrand() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@href='/brand_products/Madame']"))).click();
    }

    // Click Mast & Harbour brand
    public void clickMastAndHarbourBrand() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@href='/brand_products/Mast & Harbour']"))).click();
    }

    // Click Babyhug brand
    public void clickBabyhugBrand() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@href='/brand_products/Babyhug']"))).click();
    }

    // Click Allen Solly Junior brand
    public void clickAllenSollyJuniorBrand() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@href='/brand_products/Allen Solly Junior']"))).click();
    }

    // Click Kookie Kids brand
    public void clickKookieKidsBrand() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@href='/brand_products/Kookie Kids']"))).click();
    }

    // Click Biba brand
    public void clickBibaBrand() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@href='/brand_products/Biba']"))).click();
    }

}
