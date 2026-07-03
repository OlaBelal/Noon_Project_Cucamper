package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CheckoutPage extends BasePage {

    private final By checkoutTotalPrice = By.xpath("//*[contains(@class,'totalPrice') or contains(@class,'orderTotal')]");

    private final By checkoutShippingDiscount = By.xpath("//*[contains(text(),'Free') or contains(text(),'شحن') or contains(text(),'خصم')]");

    private final WebDriverWait wait;

    private static final Pattern PRICE_PATTERN = Pattern.compile("[0-9]+(\\.[0-9]+)?");

    private final double cartSnapshotTotal;
    private final double cartSnapshotSubtotal;
    private final String cartSnapshotDiscountText;

    public CheckoutPage(WebDriver driver, double cartTotal, double cartSubtotal, String cartDiscountText) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.cartSnapshotTotal = cartTotal;
        this.cartSnapshotSubtotal = cartSubtotal;
        this.cartSnapshotDiscountText = cartDiscountText;
    }

    public double getCartSnapshotTotal() {
        return cartSnapshotTotal;
    }

    public double getCartSnapshotSubtotal() {
        return cartSnapshotSubtotal;
    }

    public String getCartSnapshotDiscountText() {
        return cartSnapshotDiscountText;
    }

    public double getCheckoutTotalPrice() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutTotalPrice));
            String text = findElement(checkoutTotalPrice).getText();
            return extractLastPriceFromText(text);
        } catch (Exception e) {
            return 0.0;
        }
    }

    public String getCheckoutShippingDiscountText() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutShippingDiscount));
            return findElement(checkoutShippingDiscount).getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isCheckoutTotalMatchingCart(double toleranceEGP) {
        double checkoutTotal = getCheckoutTotalPrice();
        if (checkoutTotal == 0.0 || cartSnapshotTotal == 0.0) {
            return false;
        }
        return Math.abs(checkoutTotal - cartSnapshotTotal) <= toleranceEGP;
    }

    public boolean isFreeShippingDiscountCorrect() {
        String text = getCheckoutShippingDiscountText().toLowerCase();
        return text.contains("free") || text.contains("20") || text.contains("مجان");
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
}