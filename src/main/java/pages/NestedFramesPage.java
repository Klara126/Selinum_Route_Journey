package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NestedFramesPage {

    private WebDriver driver;
    private String topFrame = "frame-top";
    private String leftFrame = "frame-left";
    private By Body = By.tagName("body");
    private String bottomFrame = "frame-bottom";

    public NestedFramesPage(WebDriver driver){
        this.driver = driver ;
    }

    public String getLeftFrame (){
        driver.switchTo().frame(topFrame).switchTo().frame(leftFrame);
        String leftFrameText = driver.findElement(Body).getText();
        driver.switchTo().parentFrame();
        driver.switchTo().parentFrame();//back to top frame

        return  leftFrameText;
    }
    public String getBottomFrame(){
        driver.switchTo().frame(bottomFrame);
        String bottomFrameText = driver.findElement(Body).getText();
        driver.switchTo().defaultContent();

        return bottomFrameText;

    }
}
