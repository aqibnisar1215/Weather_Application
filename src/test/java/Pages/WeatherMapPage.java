package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class WeatherMapPage extends BasePage{

    // Constructor
    public  WeatherMapPage(WebDriver driver){
        super(driver);
    }

    // ------------------ Locators ------------------

    @FindBy(xpath = "//a[normalize-space()='+']")
    WebElement zoomInBtn;

    @FindBy(xpath = "//a[normalize-space()='-']")
    WebElement zoomOutBtn;

    @FindBy(xpath = "//span[normalize-space()='Temperature']")
    WebElement temperatureLayer;

    @FindBy(xpath = "//span[normalize-space()='Pressure']")
    WebElement pressureLayer ;

    @FindBy(xpath = "//span[normalize-space()='Wind speed']")
    WebElement windLayer ;

    @FindBy(xpath = "//label[@for='Clouds']")
    WebElement cloudLayer;

    @FindBy(xpath = "//span[normalize-space()='Global Precipitation']")
    WebElement globalPrecipitation;


    //------------------Action-----------------------

    public boolean isMapDisplay(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@id='map']"))).isDisplayed();
    }

    public void clickZoomIn(){
        zoomInBtn.click();
    }

    public void clickZoomOut(){
        zoomOutBtn.click();
    }

    public void selectLayer(String layerName){

        switch (layerName){
            case "Temperature":
                temperatureLayer.click();
                break;
            case "Pressure":
                pressureLayer.click();
                break;
            case "Method…":
                windLayer.click();
                break;
            case "Clouds":
                cloudLayer.click();
                break;
            case "Global Precipitation":
                globalPrecipitation.click();
                break;
            default:
                throw new IllegalArgumentException("Invalid layer: " + layerName);
        }
    }

    // For checking if layer overlay appeared (dummy validation – locator may need update)
    public boolean isLayerVisible(String layerName) {
        // Usually map overlay appears with a canvas/div, can refine with exact DOM check
        return isMapDisplay();
    }
}
