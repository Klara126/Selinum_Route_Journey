package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JavaScriptAlertPage {
    private WebDriver driver;
    private By alertTriggerButton = By.xpath("//button[contains(., 'Alert')]");
    private By confirmTriggerButton = By.xpath("//button[contains(., 'Confirm')]");
    private By promptTriggerButton = By.xpath("//button[contains(., 'Prompt')]");
    private By results = By.id("result");

    public JavaScriptAlertPage (WebDriver driver){
        this.driver = driver;
    }

    public JavaScriptAlertPage triggerAlert(){
        getAlertTriggerButton(alertTriggerButton);
        return this;
    }
    public JavaScriptAlertPage triggerConfirm(){
        getAlertTriggerButton(confirmTriggerButton);
        return this;
    }
    public JavaScriptAlertPage promptAlert(){
        getAlertTriggerButton(promptTriggerButton);
        return this;
    }
    public JavaScriptAlertPage alertClickAccept(){
        driver.switchTo().alert().accept();
        return this;
    }
    public JavaScriptAlertPage alertClickCancel(){
        driver.switchTo().alert().dismiss();
        return this;
    }
    public JavaScriptAlertPage alertSetText(String value){
        driver.switchTo().alert().sendKeys(value);
        return this;
    }
    public String alertGetText(){
        return driver.switchTo().alert().getText();
    }
    public String getResultText(){
        return driver.findElement(results).getText();
    }


    private void getAlertTriggerButton (By button){
        driver.findElement(button).click();
    }


}
