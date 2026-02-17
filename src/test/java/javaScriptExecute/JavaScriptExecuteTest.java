package javaScriptExecute;

import base.Base;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.InfiniteScrollPage;

public class JavaScriptExecuteTest extends Base {
    private HomePage homePage;
    private InfiniteScrollPage infiniteScrollPage;

    @BeforeMethod
    public void beforeMethod(){
        homePage = new HomePage(driver);
        infiniteScrollPage = new InfiniteScrollPage(driver);

    }

    @Test
    public void scrollToparagraph(){
        homePage.ClickInfiniteScroll();
        infiniteScrollPage.scrollParagraph(5);
    }
}
