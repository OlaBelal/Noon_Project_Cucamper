package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class SearchResultsPage extends BasePage {

    private final By addToCartProduct1 = By.xpath(
            "//*[@id='catalog-page-container']/div/div/div[2]/div[3]/div[4]/a/div[1]/div[1]/div[2]/div[2]/div/div/div/button"
    );
    private final By addToCartProduct2 = By.xpath(
            "//*[@id='catalog-page-container']/div/div/div[2]/div[3]/div[10]/a/div[1]/div[1]/div[2]/div[2]/div/div/div/button"
    );
    private final By addToCartProduct3 = By.xpath(
            "//*[@id='catalog-page-container']/div/div/div[2]/div[3]/div[11]/a/div[1]/div[1]/div[2]/div[2]/div/div/div/button"
    );

    private final By productContainer1 = By.xpath(
            "//*[@id='catalog-page-container']/div/div/div[2]/div[3]/div[4]/a"
    );
    private final By productContainer2 = By.xpath(
            "//*[@id='catalog-page-container']/div/div/div[2]/div[3]/div[10]/a"
    );
    private final By productContainer3 = By.xpath(
            "//*[@id='catalog-page-container']/div/div/div[2]/div[3]/div[11]/a"
    );

    private final By cartIcon = By.xpath(
            "//*[@id='default-header-desktop']/header/div[2]/a[3]"
    );

    private final By noResultsMessage = By.xpath(
            "//*[@id='catalog-page-container']/div[1]/div/div[2]/div[1]/div[1]"
    );

    private final By productItems = By.xpath(
            "//*[@id='catalog-page-container']/div/div/div[2]/div[3]/div"
    );

    private final By increaseQuantityButton = By.xpath(
            "(//img[contains(@src,'plus-white.svg')])[1]/ancestor::button[1]"
    );

    private final By quantityDisplay = By.xpath(
            "(//span[contains(@class,'_qty_')])[1]"
    );

    private static final Pattern RATING_OR_COUNT_PATTERN =
            Pattern.compile("^[0-9]+(\\.[0-9]+)?\\s*(K|k)?$");

    private static final Pattern PRICE_PATTERN =
            Pattern.compile(".*EGP.*|.*جنيه.*|^[0-9]+(\\.[0-9]+)?$");

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    private void jsClick(By locator) {
        WebElement element = findElement(locator);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", element
        );
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", element
        );
    }

    private String extractProductTitle(By containerLocator) {
        String fullText = findElement(containerLocator).getText();
        String[] lines = fullText.split("\n");

        String longestValidLine = "";
        for (String line : lines) {
            String trimmed = line.trim();
            if (trimmed.isEmpty()) continue;
            if (RATING_OR_COUNT_PATTERN.matcher(trimmed).matches()) continue;
            if (PRICE_PATTERN.matcher(trimmed).matches()) continue;
            if (trimmed.length() > longestValidLine.length()) {
                longestValidLine = trimmed;
            }
        }
        return longestValidLine.isEmpty() ? fullText.trim() : longestValidLine;
    }

    public List<String> getSelectedProductNames() {
        List<String> names = new ArrayList<>();
        names.add(extractProductTitle(productContainer1));
        names.add(extractProductTitle(productContainer2));
        names.add(extractProductTitle(productContainer3));
        return names;
    }

    public void addThreeProductsToCart() {
        jsClick(addToCartProduct1);
        jsClick(addToCartProduct2);
        jsClick(addToCartProduct3);
    }

    public boolean isNoResultsMessageDisplayed() {
        try {
            WebElement message = findElement(noResultsMessage);
            return message.isDisplayed() && !message.getText().trim().isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public int getProductCount() {
        try {
            List<WebElement> products = driver.findElements(productItems);
            return products.size();
        } catch (Exception e) {
            return 0;
        }
    }

    public CartPage goToCart() {
        findElement(cartIcon).click();
        return new CartPage(driver);
    }

    public void addProductToCartMultipleTimes(int times) {

        jsClick(addToCartProduct1);
        waitForQuantityToBe(1);

        for (int i = 2; i <= times; i++) {
            jsClick(increaseQuantityButton);
            waitForQuantityToBe(i);
        }
    }

    private void waitForQuantityToBe(int expectedQty) {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(d -> {
                    try {
                        String text = findElement(quantityDisplay).getText().trim();
                        return String.valueOf(expectedQty).equals(text);
                    } catch (Exception e) {
                        return false;
                    }
                });
    }
    // Locator for the first product's image (used to navigate to Product Details Page)
    private final By firstProductImage = By.xpath(
            "//*[@id='catalog-page-container']/div/div/div[2]/div[3]/div[3]/a/div[1]/div[1]/div[1]/div[1]/div[1]/div/div/img"
    );

    public ProductDetailsPage clickFirstProductImage() {
        jsClick(firstProductImage);
        return new ProductDetailsPage(driver);
    }
}