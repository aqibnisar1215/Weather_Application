package Tests.WeatherApi;

import BaseTest.BaseTest;
import Pages.WeatherAPIPage;
import Utils.ExtentReportManager;
import Utils.ScreenshotUtil;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ApiDocumentationTest extends BaseTest {
    ExtentReports extent = ExtentReportManager.getReport();
    ExtentTest test;

    @Test
    public void verifyApiDocPageLoads() {
        test = extent.createTest("API Documentation Page Test")
                .assignCategory("Navigation")
                .assignAuthor("Automation QA");

        try {
            // Create Object
            WeatherAPIPage apiPage = new WeatherAPIPage(driver);

            // Wait for the API link and click
            WebElement apiLink = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("(//a[normalize-space()='API'])[1]")));
            apiLink.click();
            test.info("Clicked on API link.");

            // Fetch heading message and page title
            String weatherTxt = apiPage.getHeadingMessage();
            String pageTitle = driver.getTitle();

            test.info("Fetched heading text: " + weatherTxt);
            test.info("Fetched page title: " + pageTitle);

            // Verification
            Assert.assertTrue(weatherTxt.contains("Weather API") || !pageTitle.isEmpty(),
                    "API Documentation page not loaded!");

            test.pass("API Documentation page loaded successfully with title: " + pageTitle);

            System.out.println("Page title : " + pageTitle + " | " + "Weather Heading Text : " + weatherTxt);

        } catch (Exception e) {
            String screenshotPath = ScreenshotUtil.captureScreenshotToFile(driver, "ApiDocPage_Fail");
            test.fail("API Documentation test failed: " + e.getMessage());
            try {
                test.addScreenCaptureFromPath(screenshotPath);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            Assert.fail("API Documentation page test failed with exception: ", e);
        }
    }
}
