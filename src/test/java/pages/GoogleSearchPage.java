package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

/**
 * Page Object for Google Search Page.
 * Contains all locators and actions for google.com
 */
public class GoogleSearchPage {

    private WebDriver driver;

    // ── Locators ──
    private final By searchBox       = By.name("q");
    private final By searchButton    = By.name("btnK");
    private final By searchResults   = By.id("search");
    private final By resultStats     = By.id("result-stats");
    private final By firstResultLink = By.cssSelector("div#search .g a");

    public GoogleSearchPage(WebDriver driver) {
        this.driver = driver;
    }

    // ── Page Actions ──

    public void openGoogle() {
        driver.get("https://www.google.com");
        BaseTest.extentTest.get().info("Opened: https://www.google.com");
    }

    public void typeSearch(String keyword) {
        WebElement box = WaitUtils.waitForVisible(searchBox);
        box.clear();
        box.sendKeys(keyword);
        BaseTest.extentTest.get().info("Typed search: " + keyword);
    }

    public void pressEnterToSearch() {
        driver.findElement(searchBox).sendKeys(Keys.ENTER);
        BaseTest.extentTest.get().info("Pressed ENTER to search");
    }

    public boolean isResultsPageLoaded() {
        return WaitUtils.waitForVisible(searchResults) != null;
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public boolean areResultsDisplayed() {
        try {
            WebElement results = WaitUtils.waitForVisible(searchResults);
            return results.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getResultStatsText() {
        try {
            WebElement stats = WaitUtils.waitForVisible(resultStats);
            return stats.getText();
        } catch (Exception e) {
            return "Stats not found";
        }
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
