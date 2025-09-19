package Tests.Profile;

import BaseTest.BaseTest;
import Pages.SigninPage;
import Utils.ConfigReader;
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

public class DashboardTest extends BaseTest {

        ExtentReports extent = ExtentReportManager.getReport();
        ExtentTest test;

        @Test
        public void verifyDashboardAfterLogin() {
            test = extent.createTest("Verify Dashboard After Login");

            try {
                test.info("Clicking on SignIn link");
                SigninPage signinPage = new SigninPage(driver);
                signinPage.clickSignInlink();

                String username = ConfigReader.getProperty("username");
                String password = ConfigReader.getProperty("password");
                test.info("Logging in with username: " + username);
                signinPage.performSignin(username, password, true);

                test.info("Waiting for login success message");
                String successMsg = wait.until(ExpectedConditions
                                .visibilityOfElementLocated(By.xpath("//div[@class='panel-body']")))
                        .getText();

                Assert.assertTrue(successMsg.contains("successfully") ||
                                !driver.getTitle().isEmpty(),
                        "SignIn Failed !");

                test.pass("Login successful: " + successMsg);
                test.info("Page Title: " + driver.getTitle());
                test.info("Current URL: " + driver.getCurrentUrl());

                // Collect dashboard links
                List<WebElement> links = driver.findElements(By.xpath("//ul[@id='myTab']//li//a"));
                test.info("Total dashboard links found: " + links.size());

                for (WebElement link : links) {
                    String txt = link.getText().trim();
                    if (!txt.isEmpty()) {
                        test.info("Dashboard Link: " + txt);
                    }
                }

            } catch (Exception e) {
                String screenshotPath = ScreenshotUtil.captureScreenshotToFile(driver, "homePageLoadError");
                test.fail("Test failed: " + e.getMessage());
                try {
                    test.addScreenCaptureFromPath(screenshotPath);
                } catch (Exception ex) {
                    test.warning("Screenshot not attached due to error: " + ex.getMessage());
                }
                Assert.fail("Dashboard test failed with exception: ", e);
            }
        }
}
