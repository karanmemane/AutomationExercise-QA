package com.karan.automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By signupLoginButton = By.linkText("Signup / Login");
    private By productsLink = By.cssSelector("#header a[href='/products']");
    private By contactUsLink = By.cssSelector("#header a[href='/contact_us']");
    private By testCasesLink = By.cssSelector("#header a[href='/test_cases']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openHomePage() {
        driver.get("https://automationexercise.com/");
    }

    public boolean isHomePageVisible() {
        return driver.getTitle().contains("Automation Exercise");
    }

    public void clickSignupLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(signupLoginButton)).click();
    }

    public void clickContactUs() {
        wait.until(ExpectedConditions.elementToBeClickable(contactUsLink)).click();
    }

    public void clickTestCases() {
        wait.until(ExpectedConditions.elementToBeClickable(testCasesLink)).click();
    }

    public void clickProduct() {
        WebElement products = wait.until(ExpectedConditions.presenceOfElementLocated(productsLink));
        // JS click avoids ad overlays intercepting the click on this site
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", products);
    }
}