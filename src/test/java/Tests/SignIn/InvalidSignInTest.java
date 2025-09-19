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

public class InvalidSignInTest extends BaseTest {

        ExtentReports extent = ExtentReportManager.getReport();
        ExtentTest test;
        SigninPage signinPage;

        @Test(dataProvider = "invalidCredentials", dataProviderClass = MyDataProviders.class)
        public void verifyInvalidSignin(String username, String password, boolean rememberMe) {

            test = extent.createTest("Invalid SignIn Test")
                    .assignCategory("SignIn Tests")
                    .assignAuthor("Automation QA");

            try {
                test.info("Starting Invalid SignIn test with Username: " + username +
                        " | Password: " + password + " | RememberMe: " + rememberMe);

                // Click on Sign In link
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//li[@class='user-li']//a[normalize-space()='Sign in']"))).click();
                test.info("Clicked on Sign In link.");

                // Perform Sign In
                signinPage = new SigninPage(driver);
                signinPage.performSignin(username, password, rememberMe);
                test.info("Entered credentials and clicked Sign In.");

                // Capture error message
                String errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[@class='panel-body']"))).getText();

                // Verify error message
                Assert.assertTrue(errorMsg.contains("Invalid Email or password."),
                        "Error message not appear for user: " + username);
                test.pass("Error message verified successfully: " + errorMsg);

                System.out.println(username + " | " + password + " | " + rememberMe + " | " + errorMsg);

            } catch (Exception e) {
                String screenshotPath = ScreenshotUtil.captureScreenshotToFile(driver, "InvalidSignIn_" + username);
                test.fail("Invalid SignIn test failed for Username: " + username + " | Error: " + e.getMessage());
                try {
                    test.addScreenCaptureFromPath(screenshotPath);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
                Assert.fail("Invalid SignIn test failed with exception: ", e);
            }
        }
}
