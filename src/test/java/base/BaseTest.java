package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class BaseTest {


    // ── Thread-safe WebDriver (supports parallel runs) ──
    protected static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
 
    // ── Extent Report objects ──
    public static ExtentReports extent;
    public static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
 
    // ── Logger ──
    protected static final Logger log = LogManager.getLogger(BaseTest.class);
 
    // ── Folders ──
    private static final String REPORT_PATH   = "test-output/ExtentReport.html";
    private static final String SCREENSHOT_DIR = "screenshots/";
 
    // ══════════════════════════════════════════════
    // BEFORE SUITE — runs once before all tests
    // ══════════════════════════════════════════════
    @BeforeSuite
    public void initReport() {
        log.info("========================================");
        log.info("  SELENIUM AWS SDET PROJECT STARTING   ");
        log.info("========================================");
 
        // Create output directories
        new File("test-output").mkdirs();
        new File(SCREENSHOT_DIR).mkdirs();
 
        // Set up Extent Reports
        ExtentSparkReporter spark = new ExtentSparkReporter(REPORT_PATH);
        spark.config().setTheme(Theme.DARK);
        spark.config().setDocumentTitle("AWS SDET - Selenium Test Report");
        spark.config().setReportName("Selenium Test Results - Build " + getBuildNumber());
        spark.config().setTimeStampFormat("MMM dd, yyyy HH:mm:ss");
 
        extent = new ExtentReports();
        extent.attachReporter(spark);
 
        // System info shown in report
        extent.setSystemInfo("Project",     "SeleniumAWSProject");
        extent.setSystemInfo("Environment", getEnvironment());
        extent.setSystemInfo("Build No",    getBuildNumber());
        extent.setSystemInfo("Tester",      "SDET Automation");
        extent.setSystemInfo("OS",          System.getProperty("os.name"));
        extent.setSystemInfo("Java",        System.getProperty("java.version"));
        extent.setSystemInfo("Browser",     "Chrome (Headless in Docker)");
 
        log.info("Extent Report initialized → " + REPORT_PATH);
    }
 
    // ══════════════════════════════════════════════
    // BEFORE METHOD — runs before each @Test
    // ══════════════════════════════════════════════
    @BeforeMethod
    @Parameters("browser")
    public void setUp(@Optional("chrome") String browser, ITestResult result) {
        log.info("──────────────────────────────────────");
        log.info("Starting test: " + result.getMethod().getMethodName());
 
        // Create Extent test node
        ExtentTest test = extent.createTest(
            result.getMethod().getMethodName(),
            result.getMethod().getDescription()
        );
        extentTest.set(test);
 
        // Set up WebDriver
        WebDriver webDriver = createDriver(browser);
        driver.set(webDriver);
 
        log.info("Browser launched: " + browser);
        test.info("Browser: " + browser + " | Environment: " + getEnvironment());
    }
 
    // ══════════════════════════════════════════════
    // AFTER METHOD — runs after each @Test
    // ══════════════════════════════════════════════
    @AfterMethod
    public void tearDown(ITestResult result) {
        String testName = result.getMethod().getMethodName();
 
        if (result.getStatus() == ITestResult.FAILURE) {
            log.error("TEST FAILED: " + testName);
            // Take screenshot on failure
            String screenshotPath = takeScreenshot(testName);
            extentTest.get().fail("Test Failed: " + result.getThrowable().getMessage());
            if (screenshotPath != null) {
                extentTest.get().addScreenCaptureFromPath(screenshotPath, "Failure Screenshot");
            }
 
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            log.info("TEST PASSED: " + testName);
            extentTest.get().pass("Test Passed Successfully");
 
        } else if (result.getStatus() == ITestResult.SKIP) {
            log.warn("TEST SKIPPED: " + testName);
            extentTest.get().skip("Test Skipped");
        }
 
        // Quit browser
        if (getDriver() != null) {
            getDriver().quit();
            driver.remove();
        }
        log.info("Browser closed for: " + testName);
    }
 
    // ══════════════════════════════════════════════
    // AFTER SUITE — generates final HTML report
    // ══════════════════════════════════════════════
    @AfterSuite
    public void flushReport() {
        if (extent != null) {
            extent.flush();  // ← This generates the HTML file!
        }
        log.info("========================================");
        log.info("  TEST SUITE COMPLETE                   ");
        log.info("  Report: " + REPORT_PATH);
        log.info("========================================");
    }
 
    // ══════════════════════════════════════════════
    // HELPER: Create WebDriver with Chrome Options
    // ══════════════════════════════════════════════
    private WebDriver createDriver(String browser) {
        WebDriverManager.chromedriver().setup();
 
        ChromeOptions options = new ChromeOptions();
 
        // ── Detect if running locally (show browser) or headless (Docker/CI) ──
        String headless = System.getProperty("headless", "true");
        if (headless.equals("false")) {
            // Visible mode — local development
            log.info("Running in VISIBLE mode (local)");
        } else {
            // Headless mode — Docker / Jenkins / CI
            // ── These flags are REQUIRED for Docker/headless ──
            options.addArguments("--headless=new");          // Headless mode
            options.addArguments("--disable-gpu");           // Required in headless
            log.info("Running in HEADLESS mode (Docker/CI)");
        }
 
        // ── These flags are always needed (local + Docker) ──
        options.addArguments("--no-sandbox");            // Required in Docker
        options.addArguments("--disable-dev-shm-usage"); // Required in Docker
        options.addArguments("--window-size=1920,1080"); // Standard resolution
        options.addArguments("--disable-extensions");
        options.addArguments("--remote-allow-origins=*");
 
        return new ChromeDriver(options);
    }
 
    // ── Get driver for current thread ──
    public static WebDriver getDriver() {
        return driver.get();
    }
 
    // ── Screenshot helper ──
    public String takeScreenshot(String testName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) getDriver();
            byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String filePath = SCREENSHOT_DIR + testName + "_" + timestamp + ".png";
            Files.write(Paths.get(filePath), screenshot);
            log.info("Screenshot saved: " + filePath);
            return filePath;
        } catch (IOException e) {
            log.error("Screenshot failed: " + e.getMessage());
            return null;
        }
    }
 
    // ── Get build number from Jenkins env or default ──
    private String getBuildNumber() {
        String build = System.getenv("BUILD_NUMBER");
        return (build != null) ? build : "LOCAL-" +
               new SimpleDateFormat("yyyyMMdd-HHmm").format(new Date());
    }
 
    // ── Detect environment ──
    private String getEnvironment() {
        String jenkinsBuild = System.getenv("BUILD_NUMBER");
        return (jenkinsBuild != null) ? "CI/CD (Jenkins + Docker)" : "Local Development";
    }
}
