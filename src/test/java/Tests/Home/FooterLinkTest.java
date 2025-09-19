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

import java.util.List;

public class FooterLinkTest extends BaseTest {

    ExtentReports extent = ExtentReportManager.getReport();
    ExtentTest test;

    @Test
    public void verifyFooterLinkTerms() {

        test = extent.createTest("Footer Links Visibility Test");

        try {
            WebElement productCollection = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//p[normalize-space()='Product Collections']")));
            test.info("Product Collections section is visible.");

            // Scroll into view using JavaScriptExecutor
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", productCollection);
            test.info("Scrolled into view of Product Collections section.");

            // Get all footer links
            List<WebElement> footerLinks = driver.findElements(
                    By.xpath("//div[@class = 'section-content']/child::ul/child::li/child::a"));
            test.info("Collected total footer links: " + footerLinks.size());

            // Verify each footer link
            for (WebElement footerLink : footerLinks) {
                boolean linkDisplayed = footerLink.isDisplayed();
                Assert.assertTrue(linkDisplayed, "Footer link not visible!");
                test.pass("Verified footer link visible: " + footerLink.getText());
            }

        } catch (Exception e) {
            String screenshotPath = ScreenshotUtil.captureScreenshotToFile(driver, "FooterLinks");
            test.fail("Footer Links verification failed: " + e.getMessage());
            try {
                test.addScreenCaptureFromPath(screenshotPath);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            Assert.fail("Footer Links test failed with exception: ", e);
        }
    }
}
