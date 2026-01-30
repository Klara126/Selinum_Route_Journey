package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {

    private WebDriver driver;
    private By formAuth = By.linkText("Form Authentication");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }



    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    public void clickFormAuth()
    {
        driver.findElement(formAuth).click();
    }
}
