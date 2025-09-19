package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SearchResultsPage extends BasePage{

    // Constructor
    public SearchResultsPage(WebDriver driver) {
       super(driver);
    }
    // ===== Locators =====
    public By cityName = By.xpath("//h2[normalize-space()='Delhi, IN']");
    public By CityWeather = By.xpath("//div[normalize-space()='Feels like 26°C. Overcast clouds. Light breeze']");

    public String getDisplayedCityName(){
        WebElement city_Name = driver.findElement(cityName);
        return city_Name.getText();
    }

    public String isWeatherDataDisplayed(){
        WebElement City_Weather = driver.findElement(CityWeather);
        return City_Weather.getText();
    }

}
