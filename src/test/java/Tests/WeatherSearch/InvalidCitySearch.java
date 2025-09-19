package Tests.WeatherSearch;

import BaseTest.BaseTest;
import Utils.ExtentReportManager;
import Utils.MyDataProviders;
import Utils.ScreenshotUtil;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InvalidCitySearch extends BaseTest {
    ExtentReports extent = ExtentReportManager.getReport();
    ExtentTest test;

    @Test(dataProvider = "InvalidCityData", dataProviderClass = MyDataProviders.class)
    public void verifyInvalidCitySearch(String cityName) {
        test = extent.createTest("Invalid City Search Test")
                .assignCategory("Search Functionality")
                .assignAuthor("Automation QA");

        try {
            // Enter city name
            homePage.enterCityName(cityName);
            test.info("Entered invalid city name: " + cityName);

            // Click search
            homePage.clickSearch();
            test.info("Clicked search button.");

            // Wait for error message
            WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[@class='widget-notification']")));

            // Scroll into view if necessary
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", errorMsg);

            // Validate the error message
            Assert.assertTrue(errorMsg.isDisplayed() || errorMsg.getText().contains("No results"),
                    "Error message not appear");
            test.pass("Error message displayed correctly: " + errorMsg.getText());

            System.out.println("Error Message : " + errorMsg.getText());

        } catch (Exception e) {
            String screenshotPath = ScreenshotUtil.captureScreenshotToFile(driver, "InvalidCitySearch_Fail");
            test.fail("Invalid city search test failed: " + e.getMessage());
            try {
                test.addScreenCaptureFromPath(screenshotPath);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}
