package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.WikipediaPage;

/**
 * Test Class: Wikipedia Navigation Tests
 * Tests: 3 test cases covering search and navigation
 * Site: https://www.wikipedia.org (public site, no login needed)
 */
public class WikipediaTest extends BaseTest {

    // ══════════════════════════════════════════════════
    // TC_008: Verify Wikipedia home page loads
    // ══════════════════════════════════════════════════
    @Test(priority = 1,
          description = "Verify Wikipedia homepage loads successfully")
    public void tc008_verifyWikipediaLoads() {
        extentTest.get().info("TC_008: Verify Wikipedia homepage loads");

        WikipediaPage wikiPage = new WikipediaPage(getDriver());
        wikiPage.openWikipedia();

        String title = wikiPage.getPageTitle();
        String url   = wikiPage.getCurrentUrl();

        log.info("Page title: " + title);
        log.info("Current URL: " + url);
        extentTest.get().info("Title: " + title + " | URL: " + url);

        Assert.assertTrue(title.toLowerCase().contains("wikipedia"),
            "Title should contain 'Wikipedia'. Actual: " + title);
        Assert.assertTrue(url.contains("wikipedia.org"),
            "URL should contain 'wikipedia.org'. Actual: " + url);

        extentTest.get().pass("TC_008 PASSED: Wikipedia homepage loaded. Title: " + title);
    }

    // ══════════════════════════════════════════════════
    // TC_009: Search for Selenium on Wikipedia
    // ══════════════════════════════════════════════════
   // @Test(priority = 2, description = "Search for Selenium WebDriver article on Wikipedia")
    public void tc009_searchSeleniumOnWikipedia() {
        extentTest.get().info("TC_009: Search for Selenium on Wikipedia");

        WikipediaPage wikiPage = new WikipediaPage(getDriver());
        wikiPage.openWikipedia();
        wikiPage.searchFor("Selenium software");

        boolean articleLoaded = wikiPage.isArticleLoaded();
        String articleTitle   = wikiPage.getArticleTitle();

        log.info("Article loaded: " + articleLoaded);
        log.info("Article title: " + articleTitle);
        extentTest.get().info("Article loaded: " + articleLoaded);
        extentTest.get().info("Article title found: " + articleTitle);

        Assert.assertTrue(articleLoaded, "Wikipedia article should load after search");
        Assert.assertTrue(wikiPage.isTitleCorrect("Selenium"),
            "Article title should contain 'Selenium'. Actual: " + articleTitle);

        extentTest.get().pass("TC_009 PASSED: Wikipedia article found: " + articleTitle);
    }

    // ══════════════════════════════════════════════════
    // TC_010: Search for AWS on Wikipedia
    // ══════════════════════════════════════════════════
    @Test(priority = 3,
          description = "Search for Amazon Web Services article on Wikipedia")
    public void tc010_searchAWSOnWikipedia() {
        extentTest.get().info("TC_010: Search for AWS on Wikipedia");

        WikipediaPage wikiPage = new WikipediaPage(getDriver());
        wikiPage.openWikipedia();
        wikiPage.searchFor("Amazon Web Services");

        boolean articleLoaded = wikiPage.isArticleLoaded();
        String articleTitle   = wikiPage.getArticleTitle();
        String currentUrl     = wikiPage.getCurrentUrl();

        log.info("Article loaded: " + articleLoaded);
        log.info("Article title: " + articleTitle);
        log.info("URL: " + currentUrl);

        extentTest.get().info("Article: " + articleTitle + " | URL: " + currentUrl);

        // Take screenshot for report
        String screenshot = takeScreenshot("tc010_awsWikipedia");
        if (screenshot != null) {
            extentTest.get().addScreenCaptureFromPath(screenshot, "AWS Wikipedia Article");
        }

        Assert.assertTrue(articleLoaded, "AWS Wikipedia article should load");
        Assert.assertTrue(
            articleTitle.contains("Amazon") || articleTitle.contains("AWS"),
            "Article title should contain 'Amazon' or 'AWS'. Actual: " + articleTitle
        );

        extentTest.get().pass("TC_010 PASSED: AWS Wikipedia article found: " + articleTitle);
    }
}
