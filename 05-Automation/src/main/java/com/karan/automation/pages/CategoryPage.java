
package com.karan.automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CategoryPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public CategoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Category section
    private By categorySection = By.id("accordian");

    // Main categories
    private By womenCategory = By.xpath("//a[@href='#Women']");
    private By menCategory = By.xpath("//a[@href='#Men']");
    private By kidsCategory = By.xpath("//a[@href='#Kids']");

    // Women subcategories
    private By womenDress = By.xpath("//div[@id='Women']//a[contains(text(),'Dress')]");
    private By womenTops = By.xpath("//div[@id='Women']//a[contains(text(),'Tops')]");
    private By womenSaree = By.xpath("//div[@id='Women']//a[contains(text(),'Saree')]");

    // Men subcategories
    private By menTshirts = By.xpath("//div[@id='Men']//a[contains(text(),'Tshirts')]");
    private By menJeans = By.xpath("//div[@id='Men']//a[contains(text(),'Jeans')]");

    // Kids subcategories
    private By kidsDress = By.xpath("//div[@id='Kids']//a[contains(text(),'Dress')]");
    private By kidsTops = By.xpath("//div[@id='Kids']//a[contains(text(),'Tops & Shirts')]");

    // Category page heading
    private By categoryPageHeading = By.cssSelector("h2.title.text-center");

    // Reusable click method
    private void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    // Verify category section
    public boolean isCategorySectionVisible() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(categorySection)
        ).isDisplayed();
    }

    // Main category methods
    public void clickWomenCategory() {
        click(womenCategory);
    }

    public void clickMenCategory() {
        WebElement menPanel = driver.findElement(By.id("Men"));

        if (!menPanel.getAttribute("class").contains("in")) {
            click(menCategory);
        }

        wait.until(ExpectedConditions.visibilityOfElementLocated(menJeans));
    }

    public void clickKidsCategory() {
        click(kidsCategory);
    }

    // Women subcategory methods
    public void clickWomenDress() {
        click(womenDress);
    }

    public void clickWomenTops() {
        click(womenTops);
    }

    public void clickWomenSaree() {
        click(womenSaree);
    }

    // Men subcategory methods
    public void clickMenTshirts() {
        click(menTshirts);
    }

    public void clickMenJeans() {
        click(menJeans);
    }

    // Kids subcategory methods
    public void clickKidsDress() {
        click(kidsDress);
    }

    public void clickKidsTops() {
        click(kidsTops);
    }

    // Verify category page heading
    public boolean isCategoryPageHeadingVisible() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(categoryPageHeading)
        ).isDisplayed();
    }

    // Get category page heading text
    public String getCategoryPageHeadingText() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(categoryPageHeading)
        ).getText().trim();
    }
}
