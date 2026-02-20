package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;

    //Locators
    private By username = By.xpath("//input[@name='username']");
    private By password = By.xpath("//input[@name='password']");
    private By loginBtn = By.xpath("//button[@type='submit']");
    private By flashMessage = By.xpath("//div[@id='flash' and contains(@class,'flash')]");
    private By logoutBtn = By.xpath("//a[@href='/logout']");

    //Constructor
    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    //Actions
    //username
    public void enterUsername(String user){
        driver.findElement(username).clear();
        driver.findElement(username).sendKeys(user);
    }
    //password
    public void enterPassword(String pass){
        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(pass);
    }
    //login button
    public void clickLogin(){
        driver.findElement(loginBtn).click();
    }
    //Reusable Method
    public void login(String user , String pass){
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }
    //logout
    public void clickLogout(){
        driver.findElement(logoutBtn).click();
    }
    //Get Message
    public String getFlashMessage(){
        return driver.findElement(flashMessage).getText();
    }
}
