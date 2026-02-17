package dropDown;

import base.Base;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.DropdownPage;
import pages.HomePage;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class DropDownTest extends Base {

    private HomePage homePage;
    private DropdownPage dropdownPage;
    private String option = "Option 2";

    @BeforeMethod
    public void initPages(){
        homePage = new HomePage(driver);
        dropdownPage = new DropdownPage(driver);
    }

    @Test
    public void selectDropdown(){
        homePage.clickDropdown();
        dropdownPage.selectFromDropdown(option);

        var selectedOptions = dropdownPage.getSelectedOptions();
        assertEquals(selectedOptions.size(), 1, "size incorrect");
        assertTrue(selectedOptions.contains(option), "option is not selected");
    }
}
