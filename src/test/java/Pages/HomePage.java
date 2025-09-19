package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;


import java.util.List;

public class HomePage extends BasePage{

    // Constructor
    public HomePage(WebDriver driver) {
        super(driver);  // Refer Parent Class members
    }

    // ===== Locators =====
    @FindBy(xpath = "//input[@placeholder='Search city']")
    WebElement searchField;

    // ===== Actions =====
    public void enterCityName(String cityName) {
        WebElement searchBox = wait.until(ExpectedConditions.visibilityOf(searchField));
        searchBox.clear();
        searchBox.sendKeys(cityName);
    }

    public void clickSearch() {
        WebElement searchBtn = driver.findElement(
                By.xpath("//button[normalize-space()='Search']"));
        searchBtn.click();
    }

    public void clickApiLink(){
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//a[normalize-space()='API'])[1]"))).click();
    }
    public void clickMapLink(){
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//a[normalize-space()='Maps'])[1]"))).click();
    }
}
