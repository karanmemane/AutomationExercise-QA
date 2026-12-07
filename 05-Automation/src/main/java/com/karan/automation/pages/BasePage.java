package com.karan.automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Base class for all Page Objects providing shared explicit waits and resilient UI actions.
 */
public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(20);

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, DEFAULT_TIMEOUT);
    }

    protected WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void type(By locator, String text) {
        WebElement element = waitForVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected void safeClick(By locator) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", element);
        try {
            wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    protected boolean isVisible(By locator) {
        try {
            return waitForVisible(locator).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected String getText(By locator) {
        return waitForVisible(locator).getText();
    }

    protected void waitForUrlContains(String fraction) {
        wait.until(ExpectedConditions.urlContains(fraction));
    }

    /**
     * Clicks a navigation link and recovers if a #google_vignette ad hijacks the navigation.
     */
    protected void clickAndBypassVignette(By locator, String expectedUrlFraction) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        String targetHref = element.getAttribute("href");
        safeClick(locator);

        if (driver.getCurrentUrl().contains("#google_vignette")) {
            if (targetHref != null && !targetHref.isBlank()) {
                driver.get(targetHref);
            } else {
                driver.navigate().refresh();
                safeClick(locator);
            }
        }
        waitForUrlContains(expectedUrlFraction);
    }
}
