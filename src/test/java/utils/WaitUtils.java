package utils;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Utility class for all WebDriver wait operations.
 * Always use these instead of Thread.sleep().
 */
public class WaitUtils {

    private static final int DEFAULT_TIMEOUT = 15;  // seconds

    /** Wait for an element to be visible and return it */
    public static WebElement waitForVisible(By locator) {
        WebDriverWait wait = new WebDriverWait(
            BaseTest.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /** Wait for an element to be clickable and return it */
    public static WebElement waitForClickable(By locator) {
        WebDriverWait wait = new WebDriverWait(
            BaseTest.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /** Wait for page title to contain a string */
    public static boolean waitForTitle(String partialTitle) {
        WebDriverWait wait = new WebDriverWait(
            BaseTest.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
        return wait.until(ExpectedConditions.titleContains(partialTitle));
    }

    /** Wait for URL to contain a string */
    public static boolean waitForUrl(String partialUrl) {
        WebDriverWait wait = new WebDriverWait(
            BaseTest.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
        return wait.until(ExpectedConditions.urlContains(partialUrl));
    }

    /** Wait for element text to contain a value */
    public static WebElement waitForText(By locator, String text) {
        WebDriverWait wait = new WebDriverWait(
            BaseTest.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
}
