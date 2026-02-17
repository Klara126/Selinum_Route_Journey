package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MultiWindowPage {
    private WebDriver driver;
    private By linkTextLocator = By.linkText("Click Here");

    public MultiWindowPage (WebDriver driver){
        this.driver = driver;
    }

    public MultiWindowPage clickLink(){
        driver.findElement(linkTextLocator).click();
        return this;
    }

}
