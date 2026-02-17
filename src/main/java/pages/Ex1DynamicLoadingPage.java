package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Ex1DynamicLoadingPage {
    private WebDriver driver;
    private By startButton = By.xpath("//div/button");
    private By finishButton = By.cssSelector("#finish h4");



    public Ex1DynamicLoadingPage (WebDriver driver){
        this.driver = driver;

    }

    public Ex1DynamicLoadingPage clickStartButton(){
        driver.findElement(startButton).click();
        return this;
    }

    public Ex1DynamicLoadingPage waitAction(){
        try {
            Thread.sleep(Duration.ofSeconds(5));
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return this;
     }

    public String getLoadedText (){

        return driver.findElement(finishButton).getText();
    }
}
