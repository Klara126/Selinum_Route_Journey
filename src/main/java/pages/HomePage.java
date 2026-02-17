package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {

    private WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    public void clickFormAuth()
    {
        clickLink("Form Authentication");

    }

    public void clickDropdown(){
        clickLink("Dropdown");

    }

    public void clickFrame(){
        clickLink("Frames");
    }
    public void clickDynamicLoading(){
        clickLink("Dynamic Loading");
    }
    public void javascriptAlert(){
        clickLink("JavaScript Alerts");
    }
    public void ClickInfiniteScroll(){
        clickLink("Infinite Scroll");
    }
    public void clickMultipleWindows(){
        clickLink("Multiple Windows");
    }
    //generic select method
    private void clickLink(String linkText){
        driver.findElement(By.linkText(linkText)).click();


    }


}




