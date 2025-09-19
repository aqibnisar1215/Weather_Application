package Tests.Home;

import BaseTest.BaseTest;
import Utils.ExtentReportManager;
import Utils.ScreenshotUtil;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CookieTest extends BaseTest {
    ExtentReports extent = ExtentReportManager.getReport();
    ExtentTest test;

    @Test
    public void verifyCookieAcceptBtn() {
        test = extent.createTest("Cookie Accept Button Test");

        try {
            // Wait for cookie popup button
            WebElement cookieAcceptButton = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//button[normalize-space()='Accept']")));
            test.info("Cookie Accept button is visible on the page.");

            // Click on "Accept All"
            cookieAcceptButton.click();
            test.pass("Clicked on Cookie Accept button successfully.");

        } catch (TimeoutException e) {
            // If popup not found, assume it's already accepted or not shown.
            test.info("Cookie popup was not displayed. It might be already accepted or not applicable.");
            System.out.println("Cookie popup was not displayed.");
        } catch (Exception e) {
            String screenshotPath = ScreenshotUtil.captureScreenshotToFile(driver,"CookieTest");
            test.fail("Failed while handling Cookie popup: " + e.getMessage());
            try {
                test.addScreenCaptureFromPath(screenshotPath);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            Assert.fail("Cookie test failed with exception: ", e);
        }
    }
}
