package com.karan.automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class TestCasesPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By testCasesHeading = By.xpath("//h2[contains(., 'Test Cases')]");

    public TestCasesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean testCasesHeadingVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(testCasesHeading))
                .isDisplayed();
    }
}