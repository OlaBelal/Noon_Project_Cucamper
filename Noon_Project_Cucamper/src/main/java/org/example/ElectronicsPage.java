package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ElectronicsPage extends BasePage {

    private final By brandFilterButton = By.xpath("//*[@id='catalog-page-container']/div[1]/div[2]/div[1]/div[4]/div/button/h3");


    private final By minPriceInput = By.xpath("//*[@id='catalog-page-container']/div[1]/div[2]/div[1]/div[4]/div/div/form/div[1]/input");


    private final By maxPriceInput = By.xpath("//*[@id='catalog-page-container']/div[1]/div[2]/div[1]/div[4]/div/div/form/div[2]/input");


    private final By sortButton = By.xpath("//*[@id='catalog-page-container']/div[1]/div[2]/div[2]/div[1]/div[2]/div/button/div/div[2]/span[2]");


    private final By sortByRating = By.xpath("//*[@id='overlay-portal']/div[2]/ul/li[5]/a");

    private final By validationMessage = By.xpath("//p[contains(@class,'error')]");

    public ElectronicsPage(WebDriver driver) {
        super(driver);
    }

    public void applyPriceFilter(String minPrice, String maxPrice) {

        findElement(brandFilterButton).click();

        WebElement minField = findElement(minPriceInput);
        minField.clear();

        if (minPrice != null && !minPrice.trim().isEmpty()) {
            minField.sendKeys(minPrice);
        }

        WebElement maxField = findElement(maxPriceInput);
        maxField.clear();

        if (maxPrice != null && !maxPrice.trim().isEmpty()) {
            maxField.sendKeys(maxPrice);
        }

        maxField.sendKeys(org.openqa.selenium.Keys.TAB);
    }
    public void sortByCustomerRating() {
        findElement(sortButton).click();
        findElement(sortByRating).click();
    }
    public String getValidationMessage() {
        return findElement(validationMessage).getText().trim();
    }

    public boolean invalidPriceNotApplied() {

        String min = findElement(minPriceInput).getAttribute("value");
        String max = findElement(maxPriceInput).getAttribute("value");

        return Integer.parseInt(min) <= Integer.parseInt(max);
    }
}