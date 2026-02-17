package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FramePage {
    private WebDriver driver;
    private By nestedFrameLink = By.linkText("Nested Frames");

    public FramePage(WebDriver driver){
        this.driver=driver;
    }

    public FramePage clickNestedFrame(){
        driver.findElement(nestedFrameLink).click();
        return this;
    }
}
