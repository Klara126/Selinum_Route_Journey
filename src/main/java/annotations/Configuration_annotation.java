package annotations;

import org.testng.annotations.*;

public class Configuration_annotation {

    @BeforeSuite
    public void beforeSuite(){
        System.out.println("Chrome - set up property");
    }

    @BeforeTest
    public void beforeTest(){
        System.out.println("Open Chrome");
    }

    @BeforeClass
    public void beforeClass(){
        System.out.println("Open test applications");
    }

    @BeforeMethod
    public void beforeMethod(){
        System.out.println("Sign in");
    }

    @Test
    public void searchCustomer(){
        System.out.println("Search for Customer");
    }

    @Test
    public void searchProduct(){
        System.out.println("Search for product");
    }

    @AfterMethod
    public void afterMethod(){
        System.out.println("Sign out");
    }

    @AfterClass
    public void afterClass(){
        System.out.println("Close test application");
    }

    @AfterTest
    public void afterTest(){
        System.out.println("Close Chrome");
    }

    @AfterSuite
    public void afterSuite(){
        System.out.println("Chrome - clean up all cookies");
    }

}
