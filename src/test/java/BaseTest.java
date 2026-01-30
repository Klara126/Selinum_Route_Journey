import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import javax.swing.text.html.HTML;
import java.net.http.WebSocket;
import java.util.List;

public class BaseTest {
    private static WebDriver driver;  //global fielD

    static <WebElements> void main(String[] args) {
        driver = new ChromeDriver();

        //driver.manage().window().maximize();
        //driver.manage().window().fullscreen();
        //driver.manage().window().setSize(new Dimension(350,400));

        driver.get("https://the-internet.herokuapp.com/");

        String title = driver.getTitle();
        System.out.println(title);

         List<WebElement> links = driver.findElements(By.tagName("a"));
         System.out.println("number of links are " + links.size());

         WebElement hoverlink = driver.findElement(By.linkText("Hovers"));
         hoverlink.click();




        //driver.findElement(By.tagName("a"));//return the first element
        //driver.findElement(By.linkText("Hovers")).click();

        //driver.quit();
        //driver.close();


    }
}
