package tests.BrowseFilterTest;

import io.cucumber.java.en.When;
import org.example.HomePage;
import tests.BaseTest.BaseTest;

public class BrowseFilterStepDev extends BaseTest {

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
}