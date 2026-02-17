package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DynamicLoadingPage {
    private WebDriver driver;
    private By firstEx = By.partialLinkText("Example 1");
    private By secondEx = By.partialLinkText("Example 2");

    public DynamicLoadingPage (WebDriver driver){
        this.driver = driver;

    }
//    public DynamicLoadingPage clickLink (String linkText){
//        driver.findElement(By.linkText(linkText)).click();
//        return this;
//    }
    public DynamicLoadingPage clickFirstEx(){
        driver.findElement(firstEx).click();
        return this;
     }
    public DynamicLoadingPage clickSecondEx(){
        driver.findElement(secondEx).click();
        return this;
    }
}
