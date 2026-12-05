
package com.karan.automation.driver;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {

    public static WebDriver createDriver() {

        ChromeOptions options = new ChromeOptions();

        // Do not wait for every page resource to finish loading
        options.setPageLoadStrategy(
                org.openqa.selenium.PageLoadStrategy.EAGER);

        WebDriver driver = new ChromeDriver(options);

        driver.manage().timeouts()
                .implicitlyWait(Duration.ZERO);

        driver.manage().timeouts()
                .pageLoadTimeout(Duration.ofSeconds(60));

        driver.manage().timeouts()
                .scriptTimeout(Duration.ofSeconds(30));

        return driver;
    }
}
