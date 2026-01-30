package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Loginpage {
    private WebDriver driver;
    private static final By username = By.id("username");
    private static final By password = By.id("password");
    private static final By LoginButton = By.cssSelector("#login > button");


    public Loginpage(WebDriver driver){
        this.driver =  driver;
    }

    public void enterUsername(String name){
        driver.findElement(username).sendKeys(name);
    }

    public void enterpassword(String pass){
        driver.findElement(password).sendKeys(pass);
    }

    public void clickLoginButton(){
        driver.findElement(LoginButton).click();
    }



//    page factory
//    @FindBy(id = 'username')
//    private WebElement userName;
}
