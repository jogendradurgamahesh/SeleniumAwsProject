package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.GoogleSearchPage;

/**
 * Test Class: Google Search Tests
 * Tests: 4 test cases covering search functionality
 * Site: https://www.google.com (public site, no login needed)
 */
public class GoogleSearchTest extends BaseTest {

    // ══════════════════════════════════════════════════
    // TC_001: Verify Google home page loads
    // ══════════════════════════════════════════════════
    @Test(priority = 1,
          description = "Verify Google homepage loads successfully")
    public void tc001_verifyGoogleHomePageLoads() {
        extentTest.get().info("TC_001: Verify Google homepage loads");

        GoogleSearchPage googlePage = new GoogleSearchPage(getDriver());
        googlePage.openGoogle();

        String title = googlePage.getPageTitle();
        log.info("Page title: " + title);
        extentTest.get().info("Page title: " + title);

        Assert.assertTrue(title.contains("Google"),
            "Page title should contain 'Google' but was: " + title);

        extentTest.get().pass("TC_001 PASSED: Google homepage loaded. Title: " + title);
    }

    // ══════════════════════════════════════════════════
    // TC_002: Search for 'Selenium' and verify results
    // ══════════════════════════════════════════════════
  //  @Test(priority = 2,description = "Search for Selenium and verify results appear")
    public void tc002_searchForSelenium() {
        extentTest.get().info("TC_002: Search for Selenium WebDriver");

        GoogleSearchPage googlePage = new GoogleSearchPage(getDriver());
        googlePage.openGoogle();
        googlePage.typeSearch("Selenium WebDriver");
        googlePage.pressEnterToSearch();

        boolean resultsVisible = googlePage.areResultsDisplayed();
        String stats = googlePage.getResultStatsText();

        log.info("Search results visible: " + resultsVisible);
        log.info("Result stats: " + stats);

        extentTest.get().info("Results visible: " + resultsVisible);
        extentTest.get().info("Result stats: " + stats);

        Assert.assertTrue(resultsVisible, "Search results should be displayed");

        extentTest.get().pass("TC_002 PASSED: Search results displayed for 'Selenium WebDriver'");
    }

    // ══════════════════════════════════════════════════
    // TC_003: Search for 'AWS Jenkins' and check URL
    // ══════════════════════════════════════════════════
    @Test(priority = 3,
          description = "Search for AWS Jenkins and verify URL updates")
    public void tc003_searchForAWSJenkins() {
        extentTest.get().info("TC_003: Search for AWS Jenkins");

        GoogleSearchPage googlePage = new GoogleSearchPage(getDriver());
        googlePage.openGoogle();
        googlePage.typeSearch("AWS Jenkins CI/CD pipeline");
        googlePage.pressEnterToSearch();

        String currentUrl = googlePage.getCurrentUrl();
        log.info("URL after search: " + currentUrl);
        extentTest.get().info("URL after search: " + currentUrl);

        Assert.assertTrue(currentUrl.contains("google.com"),
            "URL should still be on Google. URL: " + currentUrl);
        Assert.assertTrue(currentUrl.contains("AWS+Jenkins") || currentUrl.contains("AWS"),
            "URL should contain the search query");

        extentTest.get().pass("TC_003 PASSED: URL correctly updated with search query");
    }

    // ══════════════════════════════════════════════════
    // TC_004: Search for 'Docker' and verify title
    // ══════════════════════════════════════════════════
  //  @Test(priority = 4,description = "Search for Docker and verify results page title")
    public void tc004_searchForDocker() {
        extentTest.get().info("TC_004: Search for Docker and verify results title");

        GoogleSearchPage googlePage = new GoogleSearchPage(getDriver());
        googlePage.openGoogle();
        googlePage.typeSearch("Docker container tutorial");
        googlePage.pressEnterToSearch();

        String title = googlePage.getPageTitle();
        log.info("Results page title: " + title);
        extentTest.get().info("Results page title: " + title);
        
        System.out.println("Tit "+title);

        Assert.assertFalse(title.isEmpty(), "Page title should not be empty");
//        Assert.assertTrue(title.toLowerCase().contains("docker"),
//            "Title should contain 'Docker'. Actual: " + title);
        Assert.assertTrue(title.toLowerCase().contains("docker"),
                "Title should contain 'Docker'. Actual: " + title);

        extentTest.get().pass("TC_004 PASSED: Results page title verified: " + title);
    }
}
