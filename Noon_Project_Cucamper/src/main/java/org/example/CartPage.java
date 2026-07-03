package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CartPage extends BasePage {

    private final By cartItemCount = By.xpath("//*[@id='default-header-desktop']/header/div[2]/a[3]/div/span[1]");

    private final By cartItemsContainer = By.xpath("/html/body/div[2]/div/div/div[2]/div[1]/div/div[1]/div/div[2]");

    private final By cartRows = By.xpath("/html/body/div[2]/div/div/div[2]/div[1]/div/div[1]/div/div[2]/div");

    private final By totalPrice = By.xpath("/html/body/div[2]/div/div/div[2]/div[2]/div/div[1]/div[1]/div/div/div/div[2]/div[1]/div[2]/div[2]/span");

    private final By shippingDiscount = By.xpath("/html/body/div[2]/div/div/div[2]/div[2]/div/div[1]/div[1]/div/div/div/div[2]/div[3]/div[2]/medium/b");

    private final By checkoutButton = By.xpath("/html/body/div[2]/div/div/div[2]/div[2]/div/div[1]/div[2]/button");

    private final WebDriverWait wait;

    private static final Pattern PRICE_PATTERN = Pattern.compile("[0-9]+(\\.[0-9]+)?");

    public CartPage(WebDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public int getCartItemCount() {
        try {
            String countText = findElement(cartItemCount).getText().trim();
            return Integer.parseInt(countText);
        } catch (Exception e) {
            return 0;
        }
    }

    public List<WebElement> getCartRows() {
        wait.until(ExpectedConditions.presenceOfElementLocated(cartItemsContainer));
        return driver.findElements(cartRows);
    }

    public List<String> getCartItemNames() {
        List<String> names = new ArrayList<>();
        for (WebElement row : getCartRows()) {
            String text = row.getText().trim();
            if (!text.isEmpty()) {
                names.add(text);
            }
        }
        return names;
    }

    public List<Double> getItemPrices() {
        List<Double> prices = new ArrayList<>();
        for (WebElement row : getCartRows()) {
            double price = extractLastPriceFromText(row.getText());
            if (price > 0) {
                prices.add(price);
            }
        }
        return prices;
    }

    public double getExpectedSubtotal() {
        double sum = 0.0;
        for (double p : getItemPrices()) {
            sum += p;
        }
        return sum;
    }

    public double getTotalPrice() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(totalPrice));
            String text = findElement(totalPrice).getText();
            return extractLastPriceFromText(text);
        } catch (Exception e) {
            return 0.0;
        }
    }

    public boolean isTotalPriceConsistent(double toleranceEGP) {
        double subtotal = getExpectedSubtotal();
        double displayedTotal = getTotalPrice();
        if (subtotal == 0.0 || displayedTotal == 0.0) {
            return false;
        }
        return displayedTotal <= subtotal + toleranceEGP;
    }

    public String getShippingDiscountText() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(shippingDiscount));
            return findElement(shippingDiscount).getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    public CheckoutPage clickCheckout() {
        double snapshotTotal = getTotalPrice();
        double snapshotSubtotal = getExpectedSubtotal();
        String snapshotDiscountText = getShippingDiscountText();

        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton));
        findElement(checkoutButton).click();

        return new CheckoutPage(driver, snapshotTotal, snapshotSubtotal, snapshotDiscountText);
    }

    private double extractLastPriceFromText(String rawText) {
        if (rawText == null || rawText.isEmpty()) {
            return 0.0;
        }
        String cleaned = rawText.replace(",", "");
        Matcher m = PRICE_PATTERN.matcher(cleaned);
        double last = 0.0;
        while (m.find()) {
            try {
                last = Double.parseDouble(m.group());
            } catch (NumberFormatException ignored) {
            }
        }
        return last;
    }
    public int getQuantityForFirstProduct() {
        List<WebElement> rows = getCartRows();
        if (rows.isEmpty()) {
            return 0;
        }

        WebElement firstRow = rows.get(0);

        try {

            WebElement qtyInput = firstRow.findElement(
                    By.xpath(".//input[@type='number' or @type='text']")
            );
            String value = qtyInput.getAttribute("value");
            if (value != null && !value.trim().isEmpty()) {
                return Integer.parseInt(value.trim());
            }
        } catch (Exception ignored) {

        }

        try {

            WebElement qtySpan = firstRow.findElement(
                    By.xpath(".//span[contains(@class,'qty') or contains(@class,'quantity')]")
            );
            return Integer.parseInt(qtySpan.getText().trim());
        } catch (Exception e) {
            return 0;
        }
    }
}