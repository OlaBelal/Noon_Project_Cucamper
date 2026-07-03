package tests.BaseTest;

import org.example.*;
import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;
import tests.Reuse.ConfigHandler;
import tests.Reuse.ExcelFileManger;
import tests.Reuse.JsonFileManger;


public class BaseTest {
    protected static SoftAssert softAssert;
    protected static ConfigHandler configHandler;
    protected static JsonFileManger jsonFileManger;
    protected static ExcelFileManger excelFileManger;
    protected static WebDriver driver=null;
    protected static CartPage cartPage ;
    protected static CheckoutPage checkoutPage;
    protected static ElectronicsPage electronicsPage;
    protected static HomePage homePage;
    protected static  ProductDetailsPage productDetailsPage;
    protected static SearchResultsPage searchResultsPage;


}
