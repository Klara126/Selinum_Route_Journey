package frames;

import base.Base;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.FramePage;
import pages.HomePage;
import pages.NestedFramesPage;

import static org.testng.Assert.assertEquals;

public class FrameTest extends Base {
    private HomePage homePage;
    private FramePage framePage;
    private NestedFramesPage nestedFramesPage;

    @BeforeMethod
    public void initPages(){
        homePage = new HomePage(driver);
        framePage = new FramePage(driver);
        nestedFramesPage = new NestedFramesPage(driver);
    }

    @Test
    public void nestedFrameTest (){
        homePage.clickFrame();
        framePage.clickNestedFrame();

        assertEquals(nestedFramesPage.getLeftFrame(), "LEFT" , "you are not on the targeted frame");
        assertEquals(nestedFramesPage.getBottomFrame(), "BOTTOM" , "you are not on the targeted frame");
    }
}
