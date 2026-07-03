package tests.Browse_and_Filter_Products;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.HomePage;
import org.testng.Assert;
import tests.BaseTest.BaseTest;

import java.util.Map;

public class BrowseFilterStepDev extends BaseTest {

    private String expectedResult;

    @When("navigate to electronics page")
    public void navigateToElectronicsPage() {
        homePage = new HomePage(driver);
        electronicsPage = homePage.goToElectronics();
    }

    @When("apply price filter using saved data")
    public void applyPriceFilterUsingSavedData() {
        String minPrice = (String) jsonFileManger.getValue("minPrice");
        String maxPrice = (String) jsonFileManger.getValue("maxPrice");

        electronicsPage.applyPriceFilter(minPrice, maxPrice);
    }

    @When("sort by customer rating")
    public void sortByCustomerRating() {
        electronicsPage.sortByCustomerRating();
    }

    @When("apply invalid price filter from excel test case {string}")
    public void applyInvalidPriceFilterFromExcelTestCase(String testCaseName) {

        Map<String, String> row = excelFileManger.getRowByTestCase(testCaseName);

        if (row == null) {
            Assert.fail("Test case not found in Excel: " + testCaseName);
        }

        expectedResult = row.get("ExpectedResult");

        electronicsPage.applyPriceFilter(
                row.get("MinPrice"),
                row.get("MaxPrice")
        );
    }

    @Then("validation message should match expected result")
    public void validationMessageShouldMatchExpectedResult() {
        String actual = electronicsPage.getValidationMessage();
        Assert.assertEquals(actual, expectedResult,
                "Validation message mismatch");
    }
}