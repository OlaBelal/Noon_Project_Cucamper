package tests.Add_Multiple_Products_to_Cart;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tests.BaseTest.BaseTest;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class AddToCartStepDev extends BaseTest {

    private List<String> expectedProducts;
    private List<String> actualProducts;


    @When("get the names of the top three products")
    public void getTheNamesOfTheTopThreeProducts() {
        expectedProducts = searchResultsPage.getSelectedProductNames();
    }

    @When("add three products to cart")
    public void addThreeProductsToCart() {
        searchResultsPage.addThreeProductsToCart();
    }

    @Then("cart should contain {int} products")
    public void cartShouldContainProducts(int expectedCount) {
        actualProducts = cartPage.getCartItemNames();
        softAssert.assertEquals(
                actualProducts.size(), expectedCount,
                "Cart should contain exactly " + expectedCount + " items!"
        );
    }

    @Then("the added products should match the cart items")
    public void theAddedProductsShouldMatchTheCartItems() {
        for (String expected : expectedProducts) {
            List<String> expectedWords = extractSignificantWords(expected);

            boolean found = actualProducts.stream().anyMatch(actual -> {
                String normalizedActual = normalize(actual);
                long matchCount = expectedWords.stream()
                        .filter(normalizedActual::contains)
                        .count();
                double matchRatio = expectedWords.isEmpty() ? 0 :
                        (double) matchCount / expectedWords.size();
                return matchRatio >= 0.7;
            });

            softAssert.assertTrue(
                    found,
                    "Product not found in cart: " + expected
            );
        }
        softAssert.assertAll();
    }

    private String normalize(String text) {
        return text.toLowerCase().replaceAll("[^a-z0-9\\s]", " ");
    }

    private List<String> extractSignificantWords(String text) {
        String normalized = normalize(text);
        return Arrays.stream(normalized.split("\\s+"))
                .filter(w -> w.length() >= 3)
                .collect(Collectors.toList());
    }
    @When("click add to cart button {int} times for the first product")
    public void clickAddToCartButtonTimesForFirstProduct(int times) {
        searchResultsPage.addProductToCartMultipleTimes(times);
    }

    @Then("the quantity of the product in cart should be {int}")
    public void theQuantityOfTheProductInCartShouldBe(int expectedQty) {
        int actualQty = cartPage.getQuantityForFirstProduct();
        softAssert.assertEquals(
                actualQty, expectedQty,
                "Quantity mismatch in cart"
        );
        softAssert.assertAll();
    }

    public class ProductDetailsSteps extends BaseTest {

        @When("open first product details page")
        public void openFirstProductDetailsPage() {
            productDetailsPage = searchResultsPage.clickFirstProductImage();
        }

        @When("add product to cart from product details page")
        public void addProductToCartFromProductDetailsPage() {
            productDetailsPage.addToCart();
        }

        @When("continue shopping from product details page")
        public void continueShoppingFromProductDetailsPage() {
            productDetailsPage.clickContinueShopping();
        }

        @When("click increase quantity button {int} times on product details page")
        public void clickIncreaseQuantityButtonTimesOnProductDetailsPage(int times) {
            productDetailsPage.increaseQuantityMultipleTimes(times);
        }

        @Then("the quantity of the product on product details page should be {int}")
        public void theQuantityOfTheProductOnProductDetailsPageShouldBe(int expectedQty) {
            int actualQty = productDetailsPage.getCurrentQuantity();
            softAssert.assertEquals(
                    actualQty, expectedQty,
                    "Quantity mismatch on product details page"
            );
            softAssert.assertAll();
        }
    }
}