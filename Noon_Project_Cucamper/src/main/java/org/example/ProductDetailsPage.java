package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductDetailsPage extends BasePage {

    private final By addToCartButton = By.xpath(
            "//*[@id='catalog-page-container']/div/div[1]/div[3]/div/div[2]/div[1]/div/div[5]/div/span/button/div"
    );

    private final By continueShoppingButton = By.xpath(
            "//*[@id='continue-shopping-btn']/span/span"
    );

    private final By increaseQuantityButton = By.xpath(
            "//*[@id='catalog-page-container']/div/div[1]/div[3]/div/div[2]/div[1]/div/div[5]/div/span/div[1]/div/button[2]/img"
    );

    // Reused from SearchResultsPage's quantity display selector
    private final By quantityDisplay = By.xpath(
            "(//span[contains(@class,'_qty_')])[1]"
    );

    public ProductDetailsPage(WebDriver driver) {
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

    public void addToCart() {
        jsClick(addToCartButton);
    }

    public void clickContinueShopping() {
        jsClick(continueShoppingButton);
    }

    public void increaseQuantityMultipleTimes(int times) {
        // Assumes quantity is already 1 after addToCart(), so we click (times - 1) more
        for (int i = 2; i <= times; i++) {
            jsClick(increaseQuantityButton);
            waitForQuantityToBe(i);
        }
    }

    public int getCurrentQuantity() {
        try {
            return Integer.parseInt(findElement(quantityDisplay).getText().trim());
        } catch (Exception e) {
            return -1;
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
}