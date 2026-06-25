package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

/**
 * Page Object for Wikipedia.
 * Used to demonstrate navigation and content validation tests.
 */
public class WikipediaPage {

    private WebDriver driver;

    // ── Locators ──
    private final By searchInput      = By.id("searchInput");
    private final By searchButton     = By.cssSelector("button[type='submit']");
    private final By pageTitle        = By.id("firstHeading");
    private final By pageContent      = By.id("mw-content-text");
    private final By logoLink         = By.id("p-logo");

    public WikipediaPage(WebDriver driver) {
        this.driver = driver;
    }

    // ── Page Actions ──

    public void openWikipedia() {
        driver.get("https://www.wikipedia.org");
        BaseTest.extentTest.get().info("Opened: https://www.wikipedia.org");
    }

    public void searchFor(String term) {
        WebElement box = WaitUtils.waitForVisible(searchInput);
        box.clear();
        box.sendKeys(term);
        box.sendKeys(Keys.ENTER);
        BaseTest.extentTest.get().info("Searched Wikipedia for: " + term);
    }

    public String getArticleTitle() {
        WebElement title = WaitUtils.waitForVisible(pageTitle);
        return title.getText();
    }

    public boolean isArticleLoaded() {
        try {
            WebElement content = WaitUtils.waitForVisible(pageContent);
            return content.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean isTitleCorrect(String expectedTitle) {
        String actual = getArticleTitle();
        BaseTest.extentTest.get().info("Article title found: " + actual);
        return actual.toLowerCase().contains(expectedTitle.toLowerCase());
    }
}
