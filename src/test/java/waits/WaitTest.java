package waits;

import base.Base;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.DynamicLoadingPage;
import pages.Ex1DynamicLoadingPage;
import pages.HomePage;

import static org.testng.Assert.assertEquals;

public class WaitTest extends Base {

    private HomePage homePage;
    private DynamicLoadingPage dynamicLoadingPage;
    private Ex1DynamicLoadingPage ex1DynamicLoadingPage;
    String expectedText = "Hello World!";


    @BeforeMethod
    public void beforeMethod(){
        homePage = new HomePage(driver);
        dynamicLoadingPage = new DynamicLoadingPage(driver);
        ex1DynamicLoadingPage = new Ex1DynamicLoadingPage(driver);
    }

    @Test
    public void WaitTest(){
        homePage.clickDynamicLoading();
        dynamicLoadingPage.clickFirstEx();
        ex1DynamicLoadingPage.waitAction().clickStartButton().waitAction();
        ex1DynamicLoadingPage.getLoadedText();

        assertEquals(ex1DynamicLoadingPage.getLoadedText(), expectedText , "the text doesn't appear");
    }
}
