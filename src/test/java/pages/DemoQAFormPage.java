package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

/**
 * Page Object for DemoQA Practice Form.
 * URL: https://demoqa.com/automation-practice-form
 */
public class DemoQAFormPage {

    private WebDriver driver;

    // ── Locators ──
    private final By firstNameField  = By.id("firstName");
    private final By lastNameField   = By.id("lastName");
    private final By emailField      = By.id("userEmail");
    private final By mobileField     = By.id("userNumber");
    private final By genderMale      = By.cssSelector("label[for='gender-radio-1']");
    private final By submitButton    = By.id("submit");
    private final By successModal    = By.id("example-modal-sizes-title-lg");
    private final By closeButton     = By.id("closeLargeModal");
    private final By pageHeader      = By.className("practice-form-wrapper");

    public DemoQAFormPage(WebDriver driver) {
        this.driver = driver;
    }

    // ── Page Actions ──

    public void openForm() {
        driver.get("https://demoqa.com/automation-practice-form");
        BaseTest.extentTest.get().info("Opened DemoQA Practice Form");
    }

    public boolean isFormLoaded() {
        try {
            WebElement header = WaitUtils.waitForVisible(pageHeader);
            return header.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void enterFirstName(String firstName) {
        WebElement field = WaitUtils.waitForVisible(firstNameField);
        field.clear();
        field.sendKeys(firstName);
        BaseTest.extentTest.get().info("Entered First Name: " + firstName);
    }

    public void enterLastName(String lastName) {
        WebElement field = WaitUtils.waitForVisible(lastNameField);
        field.clear();
        field.sendKeys(lastName);
        BaseTest.extentTest.get().info("Entered Last Name: " + lastName);
    }

    public void enterEmail(String email) {
        WebElement field = WaitUtils.waitForVisible(emailField);
        field.clear();
        field.sendKeys(email);
        BaseTest.extentTest.get().info("Entered Email: " + email);
    }

    public void enterMobile(String mobile) {
        WebElement field = WaitUtils.waitForVisible(mobileField);
        field.clear();
        field.sendKeys(mobile);
        BaseTest.extentTest.get().info("Entered Mobile: " + mobile);
    }

    public void selectGenderMale() {
        // Use JavaScript click (avoids element interception in headless)
        WebElement radio = WaitUtils.waitForVisible(genderMale);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", radio);
        BaseTest.extentTest.get().info("Selected Gender: Male");
    }

    public void clickSubmit() {
        WebElement btn = WaitUtils.waitForClickable(submitButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        BaseTest.extentTest.get().info("Clicked Submit button");
    }

    public boolean isSuccessModalVisible() {
        try {
            WebElement modal = WaitUtils.waitForVisible(successModal);
            String text = modal.getText();
            BaseTest.extentTest.get().info("Modal text: " + text);
            return text.contains("Thanks for submitting the form");
        } catch (Exception e) {
            return false;
        }
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}
