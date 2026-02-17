package javaScriptAlerts;

import base.Base;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.JavaScriptAlertPage;

import static org.testng.Assert.assertEquals;

public class JavaScriptAlertsTest extends Base {
    private HomePage homePage;
    private JavaScriptAlertPage javaScriptAlertPage;
    private String alertTextResult;
    private String jsConfirmAlertText;
    private String jsConfirmAlertTextResult;
    private String promptAlertText;

    @BeforeMethod
    public void settingUp(){
        homePage = new HomePage(driver);
        javaScriptAlertPage = new JavaScriptAlertPage(driver);
        alertTextResult = "You successfully clicked an alert";
        jsConfirmAlertText = "I am a JS Confirm";
        jsConfirmAlertTextResult = "You clicked: Cancel";
        promptAlertText = "I am a JS prompt";
    }

    @Test
    public void testAlert(){
        homePage.javascriptAlert();
        javaScriptAlertPage.triggerAlert().alertClickAccept();

        assertEquals(javaScriptAlertPage.getResultText() , alertTextResult , "Alert is not clicked");

    }

    @Test
    public void testConfirmAlert(){
        homePage.javascriptAlert();
        javaScriptAlertPage.triggerConfirm();

        assertEquals(javaScriptAlertPage.alertGetText(), jsConfirmAlertText , "Confirm is not clicked");

        javaScriptAlertPage.alertClickCancel();

        assertEquals(javaScriptAlertPage.getResultText() , jsConfirmAlertTextResult , "cancel button is not clicked");
    }

    @Test
    public void promptAlert(){
        homePage.javascriptAlert();
        javaScriptAlertPage.promptAlert().alertSetText(promptAlertText);

        assertEquals(javaScriptAlertPage.alertGetText() , promptAlertText , "You didn't click prompt text");

    }
}