package Tests.WeatherApi;

import BaseTest.BaseTest;
import Pages.HomePage;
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

import java.util.List;
import java.util.Set;

public class ApiSubscribeNavigationTest extends BaseTest {

    ExtentReports extent = ExtentReportManager.getReport();
    ExtentTest test;

    @Test
    public void verifySubscribeButtonNavigation() {
        test = extent.createTest("API Subscribe Navigation Test")
                .assignCategory("Navigation")
                .assignAuthor("Automation QA");

        try {
            HomePage homePage = new HomePage(driver);
            homePage.clickApiLink();
            test.info("Navigated to API page.");

            String parentWindow = driver.getWindowHandle();

            // Collect all Subscribe links
            List<WebElement> subscribeLinks = wait.until(
                    ExpectedConditions.visibilityOfAllElementsLocatedBy(
                            By.xpath("//a[text()='Subscribe']"))
            );
            int totalLinks = subscribeLinks.size();
            test.info("Total Subscribe links found: " + totalLinks);

            for (int i = 0; i < totalLinks; i++) {
                // Re-locate dynamically by index
                WebElement link = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("(//a[text()='Subscribe'])[" + (i + 1) + "]")));

                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", link);
                test.info("Clicking Subscribe link #" + (i + 1));
                link.click();

                Set<String> allWindows = driver.getWindowHandles();

                if (allWindows.size() > 1) {
                    for (String win : allWindows) {
                        if (!win.equals(parentWindow)) {
                            driver.switchTo().window(win);

                            String url = driver.getCurrentUrl();
                            String title = driver.getTitle();

                            Assert.assertTrue(!url.isEmpty() && !title.isEmpty(),
                                    "Subscribe link did not navigate properly.");
                            test.pass("Verified Subscribe link opened in new tab → URL: " + url);

                            driver.close();
                            driver.switchTo().window(parentWindow);
                        }
                    }
                } else {
                    String url = driver.getCurrentUrl();
                    String title = driver.getTitle();

                    Assert.assertTrue(!url.isEmpty() && !title.isEmpty(),
                            "Subscribe button did not navigate (same tab)");

                    test.pass("Verified Subscribe link in same tab → URL: " + url);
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
            String screenshotPath = ScreenshotUtil.captureScreenshotToFile(driver, "SubscribeNavigation_Fail");
            test.fail("Subscribe navigation test failed: " + e.getMessage());
            try {
                test.addScreenCaptureFromPath(screenshotPath);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            Assert.fail("Subscribe navigation failed with exception: ", e);
        }
    }
}
