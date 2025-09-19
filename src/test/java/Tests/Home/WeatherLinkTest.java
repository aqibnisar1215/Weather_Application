package Tests.Home;

import BaseTest.BaseTest;
import Utils.ExtentReportManager;
import Utils.ScreenshotUtil;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.List;

public class WeatherLinkTest extends BaseTest {
    ExtentReports extent = ExtentReportManager.getReport();
    ExtentTest test;

    @Test
    public void verifyWeatherLinkText() {
        test = extent.createTest("Weather Link Text Verification Test");

        try {
            // Wait for the Page title
            wait.until(ExpectedConditions.titleIs("Current weather and forecast - OpenWeatherMap"));
            test.info("Verified landing page title: Current weather and forecast - OpenWeatherMap");

            // Collect all the links
            List<WebElement> allLinks = driver.findElements(
                    By.xpath("//body/nav[@id='nav-website']/ul[@id='first-level-nav']/li[@id='desktop-menu']/ul[1]//child::li//child::a"));
            test.info("Collected total weather menu links: " + allLinks.size());

            int validLinksCount = 0;

            // Iterate all links
            for (WebElement link : allLinks) {
                String linkText = link.getText().trim();

                // Filter the links
                if (!linkText.isEmpty()) {
                    validLinksCount++;
                    test.pass("Verified weather menu link text: " + linkText);
                    System.out.println("Link Text : " + linkText);
                }
            }

            if (validLinksCount > 0) {
                test.pass("Total valid (non-empty) weather menu links found: " + validLinksCount);
            } else {
                test.warning("No valid weather menu links found on the page.");
            }

        } catch (Exception e) {
            String screenshotPath = ScreenshotUtil.captureScreenshotToFile(driver, "WeatherLinkText");
            test.fail("Weather link text verification failed: " + e.getMessage());
            try {
                test.addScreenCaptureFromPath(screenshotPath);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            Assert.fail("Weather link text test failed with exception: ", e);
        }
    }
}
