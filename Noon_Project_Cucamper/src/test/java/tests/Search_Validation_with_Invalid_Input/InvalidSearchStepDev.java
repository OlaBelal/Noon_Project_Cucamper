package tests.Search_Validation_with_Invalid_Input;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.HomePage;
import tests.BaseTest.BaseTest;

public class InvalidSearchStepDev extends BaseTest {

    @When("search for invalid keyword")
    public void searchForInvalidKeyword() {
        String invalidKeyword = (String) jsonFileManger.getValue("invalidSearchKeyword");

        homePage = new HomePage(driver);
        searchResultsPage = homePage.searchFor(invalidKeyword);
    }

    @Then("no results message should be displayed")
    public void noResultsMessageShouldBeDisplayed() {
        softAssert.assertTrue(
                searchResultsPage.isNoResultsMessageDisplayed(),
                "BUG DETECTED: System should show 'No results found' for invalid input but instead displayed products!"
        );
    }

    @Then("product count should be 0")
    public void productCountShouldBeZero() {
        int productCount = searchResultsPage.getProductCount();
        softAssert.assertEquals(
                productCount, 0,
                "BUG DETECTED: Expected 0 products for invalid search but found: " + productCount
        );
        softAssert.assertAll();
    }
}