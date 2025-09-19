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

public class FooterRedirectionTest extends BaseTest {

    ExtentReports extent = ExtentReportManager.getReport();
    ExtentTest test;

    @Test
    public void verifyFooterLinksRedirection(){

        try {
            test = extent.createTest("Footer Links Redirection Test");

            // Scroll to the End of the page
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
            test.info("Scrolled to the bottom of the page to access footer links.");

            // Collect all footer link texts
            List<WebElement> footerLinks = driver.findElements(
                    By.xpath("//div[@id='footer-website']//child::ul//a"));
            test.info("Collected all footer links. Total found: " + footerLinks.size());

            // Take an array list for store the link text
            List<String> linkTexts = new ArrayList<>();

            // Filter only required links
            for (WebElement link : footerLinks) {
                String txt = link.getText().trim();
                if (!txt.isEmpty() && !txt.contains("Dashboard")) {
                    linkTexts.add(txt);
                }
            }
            test.info("Filtered required footer links. Final count: " + linkTexts.size());

            for (String linkText : linkTexts) {
                // Re-locate the link again (fresh element)
                WebElement link = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//a[normalize-space()='" + linkText + "']")));

                // Scroll to footer element before clicking
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", link);
                test.info("Scrolling into view and clicking link: " + linkText);

                String originalWindow = driver.getWindowHandle();
                Set<String> oldWindows = driver.getWindowHandles();

                // Click link
                link.click();
                test.info("Clicked on footer link: " + linkText);

                // Take screenshot and save it as file
                String screenshotPath = ScreenshotUtil.captureScreenshotToFile(driver, "Homepageload");
                System.out.println("Screenshot saved at: " + screenshotPath);
                test.addScreenCaptureFromPath(screenshotPath);

                // Fetching New windows
                Set<String> newWindows = driver.getWindowHandles();

                if (newWindows.size() > oldWindows.size()) {
                    // New tab opened → switch to it
                    for (String windowHandle : newWindows) {
                        if (!oldWindows.contains(windowHandle)) {
                            driver.switchTo().window(windowHandle);
                            break;
                        }
                    }

                    String pageUrl = driver.getCurrentUrl();
                    String pageTitle = driver.getTitle();

                    Assert.assertTrue(!pageTitle.isEmpty() || !pageUrl.isEmpty(),
                            "Page title empty for link: " + linkText);

                    test.info("Verified footer link in new tab: " + linkText +
                            " → Title: " + pageTitle + " | URL: " + pageUrl);

                    // Close new tab and switch back to original
                    driver.close();
                    driver.switchTo().window(originalWindow);
                    test.info("Closed new tab and switched back to original window.");

                } else {
                    // Same tab case
                    String currentUrl = driver.getCurrentUrl();
                    String pageTitle = driver.getTitle();

                    Assert.assertTrue(!pageTitle.isEmpty(),
                            "Page title empty for link: " + linkText);

                    test.info("Verified footer link in same tab: " + linkText +
                            " → Title: " + pageTitle + " | URL: " + currentUrl);

                    driver.navigate().back();
                    test.info("Navigated back to original page after verifying link: " + linkText);
                }
            }
            test.pass("All footer links redirection verified successfully.");

        } catch (Exception e) {
            String screenshotPath = ScreenshotUtil.captureScreenshotToFile(driver,"Footer links");
            test.fail("Link Redirection fails: " + e.getMessage());
            test.addScreenCaptureFromPath(screenshotPath);
            Assert.fail("Footer Link test failed with exception: ", e);
        }
    }
}
