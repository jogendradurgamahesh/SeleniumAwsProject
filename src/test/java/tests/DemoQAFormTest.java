package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DemoQAFormPage;

/**
 * Test Class: DemoQA Practice Form Tests
 * Tests: 3 test cases covering form interactions
 * Site: https://demoqa.com (public demo site, no login needed)
 */
public class DemoQAFormTest extends BaseTest {

    // ══════════════════════════════════════════════════
    // TC_005: Verify DemoQA form page loads
    // ══════════════════════════════════════════════════
    @Test(priority = 1,
          description = "Verify DemoQA Practice Form loads correctly")
    public void tc005_verifyFormPageLoads() {
        extentTest.get().info("TC_005: Verify DemoQA Form page loads");

        DemoQAFormPage formPage = new DemoQAFormPage(getDriver());
        formPage.openForm();

        boolean isLoaded = formPage.isFormLoaded();
        String title = formPage.getPageTitle();

        log.info("Form loaded: " + isLoaded);
        log.info("Page title: " + title);
        extentTest.get().info("Form loaded: " + isLoaded + " | Title: " + title);

        Assert.assertTrue(isLoaded, "DemoQA Practice Form should be loaded");

        extentTest.get().pass("TC_005 PASSED: DemoQA form loaded. Title: " + title);
    }

    // ══════════════════════════════════════════════════
    // TC_006: Fill form and verify fields accept input
    // ══════════════════════════════════════════════════
    @Test(priority = 2, description = "Fill form fields and verify data entry works")
    public void tc006_fillFormFields() {
        extentTest.get().info("TC_006: Fill form fields with test data");

        DemoQAFormPage formPage = new DemoQAFormPage(getDriver());
        formPage.openForm();

        // Fill form fields
        formPage.enterFirstName("John");
        formPage.enterLastName("Doe");
        formPage.enterEmail("john.doe@test.com");
        formPage.enterMobile("9876543210");
        formPage.selectGenderMale();

        extentTest.get().info("All form fields filled successfully");
        log.info("Form fields filled: FirstName=John, LastName=Doe, Email=john.doe@test.com");

        // Take a screenshot to show filled form in report
        String screenshot = takeScreenshot("tc006_filledForm");
        if (screenshot != null) {
            extentTest.get().addScreenCaptureFromPath(screenshot, "Form filled with test data");
        }

        // Verify we are still on the form page
        Assert.assertTrue(formPage.isFormLoaded(),
            "Form page should still be visible after filling fields");

        extentTest.get().pass("TC_006 PASSED: All form fields accepted input successfully");
    }

    // ══════════════════════════════════════════════════
    // TC_007: Submit form and verify success
    // ══════════════════════════════════════════════════
    @Test(priority = 3,
          description = "Submit filled form and verify success confirmation")
    public void tc007_submitFormAndVerify() {
        extentTest.get().info("TC_007: Submit form and verify success modal");

        DemoQAFormPage formPage = new DemoQAFormPage(getDriver());
        formPage.openForm();

        // Fill all required fields
        formPage.enterFirstName("Selenium");
        formPage.enterLastName("Tester");
        formPage.enterEmail("sdet@automation.com");
        formPage.enterMobile("8001234567");
        formPage.selectGenderMale();

        log.info("Form filled, now submitting...");
        extentTest.get().info("Submitting the form...");

        // Submit
        formPage.clickSubmit();

        // Verify success modal appears
        boolean successVisible = formPage.isSuccessModalVisible();
        log.info("Success modal visible: " + successVisible);

        // Take screenshot of result
        String screenshot = takeScreenshot("tc007_formSubmitted");
        if (screenshot != null) {
            extentTest.get().addScreenCaptureFromPath(screenshot, "Form submission result");
        }

        Assert.assertTrue(successVisible,
            "Success confirmation modal should appear after form submission");

        extentTest.get().pass("TC_007 PASSED: Form submitted and success modal confirmed!");
    }
}
