package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SigninPage extends BasePage{

    //Constructor
    public SigninPage(WebDriver driver){
        super(driver);
    }

    // Locators

    @FindBy(xpath = "//li[@class='user-li']//a[normalize-space()='Sign in']")
    WebElement signInLink;

    @FindBy(id = "user_email")
    WebElement usernameField;

    @FindBy(id = "user_password")
    WebElement passwordField;

    @FindBy(xpath = "//label[normalize-space()='Remember me']")
    WebElement rememberMe;

    @FindBy(xpath = "//input[@value='Submit']")
    WebElement submitBtn;

    // Action Method
    public void enterUsername(String username) {

        wait.until(ExpectedConditions.visibilityOf(usernameField));
        usernameField.clear();
        usernameField.sendKeys(username);
    }
    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOf(passwordField));
        passwordField.clear();
        passwordField.sendKeys(password);
    }
    public void setRememberMe(boolean remember) {
        if (rememberMe.isSelected() != remember) {
            rememberMe.click();
        }
    }
    public void clickSignInlink(){
        wait.until(ExpectedConditions.visibilityOf(signInLink)).click();
    }
    public void performSignin(String username, String password, boolean remember) {
        enterUsername(username);
        enterPassword(password);
        setRememberMe(remember);
        submitBtn.click();
    }

    public void performLogout(){
        driver.findElement(By.xpath("//div[@class='inner-user-container']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("(//a[@class='logout'][normalize-space()='Logout'])[1]"))).click();
    }
}
