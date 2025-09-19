package BaseTest;

import Pages.HomePage;
import Pages.SearchResultsPage;
import Utils.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {
    public static WebDriver driver;
    public static WebDriverWait wait;
    public HomePage homePage;
    @BeforeClass
    public void setupClass() {
        String browser = ConfigReader.getProperty("browser").toLowerCase(); // Read the browser value from properties file.
        switch (browser) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;
            default:
                throw new IllegalArgumentException("Invalid browser value in config.properties: " + browser);
        }

        // maximize the browser
        driver.manage().window().maximize();
        // Implicit Wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        // Explicit Wait
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @BeforeMethod
    public void setupMethod(){
        // Navigate to the Url
        driver.get(ConfigReader.getProperty("app.url"));
        // Click Accept Cookie button
        handleCookies();
        // Initialize once
        homePage = new HomePage(driver);
    }

    @AfterMethod
    public void afterTestMethod(){
        System.out.println("---Test Case Finished---");
    }

    @AfterClass
    public void tearDown() {
       if (driver !=null){
           driver.quit();
       }
    }
    public void handleCookies(){
        try {
            // Wait for cookie popup button
            WebElement cookieAcceptButton = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath(ConfigReader.getProperty("cookieAcceptButton"))));

            cookieAcceptButton.click();
            System.out.println("Cookies accepted successfully.");
        }
        catch (TimeoutException e) {

            System.out.println("No cookie popup displayed.");
        }
        catch (Exception e) {
            System.out.println("Cookie handling failed: " + e.getMessage());
        }
    }
}
