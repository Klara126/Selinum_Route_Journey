package login;

import base.Base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.Loginpage;

public class LoginTest extends Base {

    private Loginpage loginpage;

    @Test
    public void loginFrom(){

        loginpage = new Loginpage(driver);

        loginpage.enterUsername("tomsmith");
        loginpage.enterpassword("SuperSecretPassword");
        loginpage.clickLoginButton();


    }


}



