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

import java.util.List;
import java.util.Set;

public class ApiDocNavigationTest extends BaseTest {

        ExtentReports extent = ExtentReportManager.getReport();
        ExtentTest test;

        @Test
        public void verifySubscribeButtonNavigation() {
            test = extent.createTest("API Doc Navigation Test")
                    .assignCategory("Navigation")
                    .assignAuthor("Automation QA");

            try {
                homePage.clickApiLink(); // Navigate to API page
                test.info("Navigated to API page.");

                String parentWindow = driver.getWindowHandle();

                // Collect all API doc links
                List<WebElement> apiDocLinks = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.xpath("//a[text()='API doc']")));

                int totalLinks = apiDocLinks.size();
                test.info("Total API doc links found: " + totalLinks);

                for (int i = 0; i < totalLinks; i++) {
                    // Re-locate element each time (to avoid StaleElementException)
                    WebElement link = wait.until(ExpectedConditions.elementToBeClickable(
                            By.xpath("(//a[text()='API doc'])[" + (i + 1) + "]")));

                    String linkText = link.getText();
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", link);

                    test.info("Clicking API doc link: " + linkText);
                    link.click();

                    Set<String> allWindows = driver.getWindowHandles();

                    if (allWindows.size() > 1) {
                        for (String win : allWindows) {
                            if (!win.equals(parentWindow)) {
                                driver.switchTo().window(win);

                                String childUrl = driver.getCurrentUrl();
                                String childTitle = driver.getTitle();

                                Assert.assertTrue(!childUrl.isEmpty() && !childTitle.isEmpty(),
                                        "API doc link did not navigate properly.");

                                test.pass("Verified API doc link → URL: " + childUrl + " | Title: " + childTitle);

                                driver.close();
                                driver.switchTo().window(parentWindow);
                            }
                        }
                    } else {
                        // same tab case
                        String pageUrl = driver.getCurrentUrl();
                        String pageTitle = driver.getTitle();

                        Assert.assertTrue(!pageUrl.isEmpty() && !pageTitle.isEmpty(),
                                "Subscribe button did not navigate (same tab)");

                        test.pass("Verified API doc navigation (same tab) → URL: " + pageUrl + " | Title: " + pageTitle);

                        driver.navigate().back();
                        test.info("Navigated back to API page.");

                        // ensure API page is reopened
                        if (driver.getCurrentUrl().contains("openweathermap.org")) {
                            homePage.clickApiLink();
                            test.info("Reopened API page for next link.");
                        }
                    }
                }

            } catch (Exception e) {
                String screenshotPath = ScreenshotUtil.captureScreenshotToFile(driver, "ApiDocNavigation_Fail");
                test.fail("API doc navigation test failed: " + e.getMessage());
                try {
                    test.addScreenCaptureFromPath(screenshotPath);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
                Assert.fail("API doc navigation failed with exception: ", e);
            }
        }
    }
