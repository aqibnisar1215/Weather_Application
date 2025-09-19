package Tests.WeatherApi;

import BaseTest.BaseTest;
import Utils.ExtentReportManager;
import Utils.ScreenshotUtil;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class CurrentWeatherApiTest extends BaseTest {
    ExtentReports extent = ExtentReportManager.getReport();
    ExtentTest test;

    @Test
    public void verifyCurrentWeatherData() {
        test = extent.createTest("Current Weather API Data Links Test")
                .assignCategory("API Links")
                .assignAuthor("Automation QA");

        try {
            // Navigate to API page
            homePage.clickApiLink();
            test.info("Navigated to API page.");

            // Wait for the element
            WebElement currentWeatherData = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//a[normalize-space()='Current weather data']")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", currentWeatherData);
            test.info("Scrolled to 'Current weather data' section.");

            // Collect forecast links
            List<WebElement> links = driver.findElements(
                    By.xpath("//div[@class='col-sm-4']//a[contains(@href,'/forecast5#')]"));
            List<String> linkTexts = new ArrayList<>();

            for (WebElement link : links) {
                String txt = link.getText().trim();
                if (!txt.isEmpty() && !txt.contains("Call 5 day / 3 hour forecast data")) {
                    linkTexts.add(txt);
                    test.info("Found link: " + txt);
                }
            }

            // Iterate each link
            for (String linkText : linkTexts) {
                WebElement link = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//a[contains(normalize-space(text()),'" + linkText + "')]")));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", link);
                test.info("Clicking link: " + linkText);

                String parentWindow = driver.getWindowHandle();
                Set<String> oldWindows = driver.getWindowHandles();

                link.click();

                Set<String> newWindows = driver.getWindowHandles();

                if (newWindows.size() > 1) {
                    for (String window : newWindows) {
                        if (!oldWindows.contains(window)) {
                            driver.switchTo().window(window);
                            break;
                        }
                    }

                    String currentUrl = driver.getCurrentUrl();
                    String pageTitle = driver.getTitle();

                    Assert.assertTrue(!pageTitle.isEmpty(), "Page title is empty for link: " + linkText);
                    test.pass("Verified link in new tab: " + linkText + " → URL: " + currentUrl);

                    driver.close();
                    driver.switchTo().window(parentWindow);

                } else {
                    String currentUrl = driver.getCurrentUrl();
                    String pageTitle = driver.getTitle();

                    Assert.assertTrue(!pageTitle.isEmpty(), "Page title is empty for link: " + linkText);
                    test.pass("Verified link in same tab: " + linkText + " → URL: " + currentUrl);

                    driver.navigate().back();
                    test.info("Navigated back to API page.");

                    // Ensure API page is visible again
                    if (!driver.getCurrentUrl().contains("/api")) {
                        homePage.clickApiLink();
                        test.info("Reopened API page for next link.");
                    }
                }
            }

        } catch (Exception e) {
            String screenshotPath = ScreenshotUtil.captureScreenshotToFile(driver, "CurrentWeatherApi_Fail");
            test.fail("Current Weather API data test failed: " + e.getMessage());
            try {
                test.addScreenCaptureFromPath(screenshotPath);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            Assert.fail("Current Weather API data test failed with exception: ", e);
        }
    }
}
