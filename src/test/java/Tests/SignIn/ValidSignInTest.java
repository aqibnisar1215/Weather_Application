package Tests.SignIn;

import BaseTest.BaseTest;
import Pages.SigninPage;
import Utils.ExtentReportManager;
import Utils.MyDataProviders;
import Utils.ScreenshotUtil;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ValidSignInTest extends BaseTest {

        ExtentReports extent = ExtentReportManager.getReport();
        ExtentTest test;

        @Test(priority = 1, dataProvider = "validCredentials", dataProviderClass = MyDataProviders.class)
        public void verifyValidSignin(String username, String password, boolean rememberMe) {

            test = extent.createTest("Valid SignIn Test")
                    .assignCategory("SignIn Tests")
                    .assignAuthor("Automation QA");

            try {
                test.info("Starting SignIn test with Username: " + username +
                        " | Password: " + password + " | RememberMe: " + rememberMe);

                // Wait for the SignIn link and click on link
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//li[@class='user-li']//a[normalize-space()='Sign in']"))).click();
                test.info("Clicked on Sign In link.");

                // Create Object
                SigninPage signinPage = new SigninPage(driver);

                // Perform SignIn
                signinPage.performSignin(username, password, rememberMe);
                test.info("Performed SignIn with credentials.");

                // Wait for the Success message
                String successMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[@class='panel-body']"))).getText();

                // Verify the success message
                Assert.assertTrue(successMsg.contains("successfully."),
                        "Success message not appear for user: " + username);

                test.pass("SignIn successful. Success message displayed: " + successMsg);
                System.out.println(username + " | " + password + " | " + rememberMe + " | " + successMsg);

                // Logout
                signinPage.performLogout();
                test.info("Performed logout successfully.");

            } catch (Exception e) {
                String screenshotPath = ScreenshotUtil.captureScreenshotToFile(driver, "ValidSignIn_" + username);
                test.fail("SignIn test failed for Username: " + username + " | Error: " + e.getMessage());
                try {
                    test.addScreenCaptureFromPath(screenshotPath);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
                Assert.fail("Valid SignIn test failed with exception: ", e);
            }
        }
    }
