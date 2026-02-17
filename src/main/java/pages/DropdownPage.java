package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class DropdownPage {
    private WebDriver driver;
    private By dropdown = By.id("dropdown");
    //private By firstOption = By.xpath("//option[@value = '1' ]");

    //constructor to be reachable
    public DropdownPage (WebDriver driver){
        this.driver =  driver;
    }

   public void selectFromDropdown (String option){
        findDropdownElement().selectByVisibleText(option);
        
   }
   public List<String> getSelectedOptions(){
        List<WebElement> optionElements = findDropdownElement().getAllSelectedOptions();

        List<String> optionText = new ArrayList<>();
        for(WebElement option : optionElements){
            optionText.add(option.getText());
        }
        return optionText;
   }

   private Select findDropdownElement(){
        return new Select (driver.findElement(dropdown));
   }
}
