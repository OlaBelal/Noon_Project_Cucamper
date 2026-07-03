package tests.Guest_Checkout_Flow;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tests.BaseTest.BaseTest;

public class CheckoutStepDev extends BaseTest {

    @When("add three products to cart")
    public void addThreeProductsToCart() {
        searchResultsPage.addThreeProductsToCart();
    }

    @Then("total price should be greater than 0")
    public void totalPriceShouldBeGreaterThanZero() {
        double totalPrice = cartPage.getTotalPrice();
        softAssert.assertTrue(
                totalPrice > 0,
                "Total price should be greater than 0! Found: " + totalPrice
        );

        softAssert.assertTrue(
                cartPage.isTotalPriceConsistent(1.0),
                "Total price doesn't match sum of item prices!"
        );
    }

    @Then("shipping discount should be displayed")
    public void shippingDiscountShouldBeDisplayed() {
        softAssert.assertTrue(
                !cartPage.getShippingDiscountText().isEmpty(),
                "Shipping discount should be displayed!"
        );
    }

    @When("click checkout button")
    public void clickCheckoutButton() {
        checkoutPage = cartPage.clickCheckout();
        softAssert.assertAll();
    }
}