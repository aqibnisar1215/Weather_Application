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

import java.util.ArrayList;
import java.util.List;

public class ValidCitySearch extends BaseTest {

    ExtentReports extent = ExtentReportManager.getReport();
    ExtentTest test;

    @Test(dataProvider = "cityData", dataProviderClass = MyDataProviders.class)
    public void verifyValidCitySearch(String cityName) {
        test = extent.createTest("Valid City Search Test")
                .assignCategory("Search Functionality")
                .assignAuthor("Automation QA");

        try {
            // Enter the city name
            homePage.enterCityName(cityName);
            test.info("Entered city name: " + cityName);

            // Click search
            homePage.clickSearch();
            test.info("Clicked search button.");

            // Wait for dropdown suggestions
            WebElement dropdown = wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.xpath("//ul[@class='search-dropdown-menu']")));
            test.info("Search suggestions dropdown is visible.");

            // Fetch all suggestions
            List<WebElement> allSuggestions = driver.findElements(
                    By.xpath("//ul[@class='search-dropdown-menu']//li//span[1]"));

            List<String> allCities = new ArrayList<>();
            for (WebElement suggestion : allSuggestions) {
                String txt = suggestion.getText().trim();
                if (!txt.isEmpty()) {
                    allCities.add(txt);
                    test.info("Suggestion found: " + txt);
                    break; // remove this if you want to check all suggestions
                }
            }

            // Iterate over suggested cities
            for (String city : allCities) {
                WebElement cityDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[normalize-space()='" + city + "']")));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", cityDropdown);
                cityDropdown.click();
                test.info("Selected city from dropdown: " + city);

                // Wait for city header
                WebElement cityHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[normalize-space()='" + city + "']")));

                Assert.assertTrue(cityHeader.isDisplayed() || cityHeader.getText().contains(cityName),
                        "City header verification failed!");
                test.pass("City header displayed correctly: " + cityHeader.getText());

                System.out.println("City Name : " + cityHeader.getText());
            }

        } catch (Exception e) {
            String screenshotPath = ScreenshotUtil.captureScreenshotToFile(driver, "CitySearch_Fail");
            test.fail("City search test failed: " + e.getMessage());
            try {
                test.addScreenCaptureFromPath(screenshotPath);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}
