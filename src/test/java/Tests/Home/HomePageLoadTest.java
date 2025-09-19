package Tests.Home;

import BaseTest.BaseTest;
import Utils.ExtentReportManager;
import Utils.ScreenshotUtil;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageLoadTest extends BaseTest {

    ExtentReports extent = ExtentReportManager.getReport();
    ExtentTest test;

    @Test
    public void verifyHomePageLoad(){
        try {
            test = extent.createTest("Home page Load Test");
            // Validate the Url or title of the page
            String pageTitle = driver.getTitle();
            String pageUrl = driver.getCurrentUrl();

            // Take screenshot and save it as file
            String screenshotPath = ScreenshotUtil.captureScreenshotToFile(driver, "Homepageload");
            test.addScreenCaptureFromPath(screenshotPath);

            // Validate the Url or title of the page
            Assert.assertTrue(pageTitle.contains("weather") || pageUrl.contains("openweathermap"),"Home page not loaded !");

            test.info(pageTitle+" | "+pageUrl);

        } catch (Exception e) {

            String screenshotPath = ScreenshotUtil.captureScreenshotToFile(driver,"homePageloadError");
            test.fail("The Home page did not load : "+e.getMessage());
            test.addScreenCaptureFromPath(screenshotPath);
            Assert.fail("Logout test failed with exception: ", e);
        }
    }
}
