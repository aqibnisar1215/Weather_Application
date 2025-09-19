package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class WeatherAPIPage extends BasePage{

    //Constructor
    public WeatherAPIPage(WebDriver driver){
        super(driver);
    }

    public String getHeadingMessage(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[normalize-space()='Weather API']"))).getText();
    }

    public void clickSubscribe(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[@data-ga-action='subscribe_one_call_small_btn']"))).click();
    }
}
