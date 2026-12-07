package com.karan.automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ContactUsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private String pageTitle = "Contact Us - Automation Exercise";
    private String pageUrl = "https://automationexercise.com/contact_us";

    private By getInTouchText = By.xpath("//*[@id='contact-page']/div[2]/div[1]/div/h2");
    private By nameTextArea = By.name("name");
    private By emailTextArea = By.name("email");
    private By subjectTextArea = By.name("subject");
    private By yourMessageTextArea = By.id("message");
    private By chooseFileButton = By.name("upload_file");
    private By submitButton = By.name("submit");
    private By successMessage = By.xpath("//div[contains(@class,'status') or contains(text(),'Success')]");
    private By homeButton = By.cssSelector("#form-section a.btn.btn-success");

    public ContactUsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getPageTitle() {
        return pageTitle;
    }

    public String getPageUrl() {
        return pageUrl;
    }

    public boolean isGetInTouchTextVisible() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(getInTouchText)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void enterName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameTextArea))
                .sendKeys(name);
    }

    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailTextArea))
                .sendKeys(email);
    }

    public void enterSubject(String subject) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(subjectTextArea))
                .sendKeys(subject);
    }

    public void enterYourMessage(String message) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(yourMessageTextArea))
                .sendKeys(message);
    }

    public void uploadFile(String filePath) {
        wait.until(ExpectedConditions.presenceOfElementLocated(chooseFileButton))
                .sendKeys(filePath);
    }

    public void clickSubmitButton() {

        WebElement submitBtn = wait.until(
                ExpectedConditions.presenceOfElementLocated(submitButton));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                submitBtn);

        try {
            wait.until(
                    ExpectedConditions.elementToBeClickable(submitButton))
                    .click();

        } catch (ElementClickInterceptedException e) {

            System.out.println(
                    "Submit button intercepted by an overlay. Using JavaScript click.");

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();", submitBtn);
        }
    }

    public void acceptAlert() {
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }

    public boolean isSuccessMessageVisible() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(successMessage)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickHomeButton() {
        wait.until(ExpectedConditions.elementToBeClickable(homeButton)).click();
    }
}