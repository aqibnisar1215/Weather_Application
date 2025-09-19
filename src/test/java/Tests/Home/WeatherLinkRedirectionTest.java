package Tests.Home;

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

public class WeatherLinkRedirectionTest extends BaseTest {

    ExtentReports extent = ExtentReportManager.getReport();
    ExtentTest test;

    @Test
    public void verifyWeatherLinkRedirection() {
        test = extent.createTest("Weather Links Redirection Test");

        try {
            // Wait for the Page title
            wait.until(ExpectedConditions.titleIs("Current weather and forecast - OpenWeatherMap"));
            test.info("Verified landing page title: Current weather and forecast - OpenWeatherMap");

            // Collect all the links
            List<WebElement> allLinks = driver.findElements(
                    By.xpath("//body/nav[@id='nav-website']/ul[@id='first-level-nav']/li[@id='desktop-menu']/ul[1]//child::li//child::a"));
            test.info("Collected total menu links: " + allLinks.size());

            // Take an array list for storing link texts
            List<String> linkTexts = new ArrayList<>();

            // Filter only required links
            for (WebElement link : allLinks) {
                String txt = link.getText().trim();
                if (!txt.isEmpty()) {
                    linkTexts.add(txt);
                }
            }
            test.info("Filtered non-empty link texts. Final count: " + linkTexts.size());

            for (String linktext : linkTexts) {
                WebElement link = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//li[@id='desktop-menu']//ul//li//a[normalize-space()='" + linktext + "']")));

                // Scroll to element before clicking
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", link);
                test.info("Scrolling into view and clicking link: " + linktext);

                String originalWindow = driver.getWindowHandle();
                Set<String> oldWindows = driver.getWindowHandles();

                // Click link
                link.click();
                test.info("Clicked on weather menu link: " + linktext);

                Set<String> newWindows = driver.getWindowHandles();

                if (newWindows.size() > oldWindows.size()) {
                    // New tab opened → switch to it
                    for (String windowHandle : newWindows) {
                        if (!oldWindows.contains(windowHandle)) {
                            driver.switchTo().window(windowHandle);
                            break;
                        }
                    }

                    // Verification
                    String currentUrl = driver.getCurrentUrl();
                    String pageTitle = driver.getTitle();

                    Assert.assertTrue(!pageTitle.isEmpty(), "Page title empty for link: " + linktext);
                    test.pass("Verified weather link in new tab: " + linktext +
                            " → Title: " + pageTitle + " | URL: " + currentUrl);

                    // Close new tab and switch back
                    driver.close();
                    driver.switchTo().window(originalWindow);
                    test.info("Closed new tab and switched back to original window.");

                } else {
                    // Same tab case
                    String currentUrl = driver.getCurrentUrl();
                    String pageTitle = driver.getTitle();

                    Assert.assertTrue(!pageTitle.isEmpty(), "Page title empty for link: " + linktext);
                    test.pass("Verified weather link in same tab: " + linktext +
                            " → Title: " + pageTitle + " | URL: " + currentUrl);

                    driver.navigate().back();
                    test.info("Navigated back to main page after verifying link: " + linktext);
                }
            }

            test.pass("All weather menu links redirection verified successfully.");

        } catch (Exception e) {
            String screenshotPath = ScreenshotUtil.captureScreenshotToFile(driver, "WeatherLinks");
            test.fail("Weather link redirection test failed: " + e.getMessage());
            try {
                test.addScreenCaptureFromPath(screenshotPath);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            Assert.fail("Weather link redirection test failed with exception: ", e);
        }
    }
}
