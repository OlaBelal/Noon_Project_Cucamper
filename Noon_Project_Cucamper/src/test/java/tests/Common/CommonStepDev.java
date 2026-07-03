package tests.Common;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.example.HomePage;
import org.testng.asserts.SoftAssert;
import tests.BaseTest.BaseTest;
import tests.Reuse.ConfigHandler;
import tests.driver.WebDriverFactory;

public class CommonStepDev extends BaseTest {

    @Given("site is opened")
    public void site_is_opened() {
        driver.get(configHandler.getValue("url"));
    }

    @When("search for {string}")
    public void searchFor(String keyword) {
        homePage = new HomePage(driver);
        searchResultsPage = homePage.searchFor(keyword);
    }

    @When("search for product from json")
    public void searchForProductFromJson() {
        String keyword = (String) jsonFileManger.getValue("searchKeyword");
        searchFor(keyword);
    }

    @When("search for product from json key {string}")
    public void searchForProductFromJsonKey(String jsonKey) {
        String keyword = (String) jsonFileManger.getValue(jsonKey);
        searchFor(keyword);
    }

    @When("go to cart page")
    public void goToCartPage() {
        cartPage = searchResultsPage.goToCart();
    }
}