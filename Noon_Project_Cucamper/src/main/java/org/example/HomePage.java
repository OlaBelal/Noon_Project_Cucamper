package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class HomePage extends BasePage {


    private final By electronicsMenu = By.xpath("//*[@id='default-header-desktop']/div[1]/div/div/div/div/div/div[2]/ul/li[1]/a/span");

    private final By electronicsSubItem = By.xpath("//*[@id='default-header-desktop']/div[1]/div/div/div/div/div/div[2]/ul/li[1]/div/div/div[3]/div/ul/li[2]/a/img");

    private final By searchInput = By.xpath("//*[@id=\"search-input\"]");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public ElectronicsPage goToElectronics() {

        Actions actions = new Actions(driver);
        actions.moveToElement(findElement(electronicsMenu)).perform();


        findElement(electronicsSubItem).click();

        return new ElectronicsPage(driver);
    }
    public SearchResultsPage searchFor(String keyword) {
        WebElement searchBox = findElement(searchInput);
        searchBox.clear();
        searchBox.sendKeys(keyword);
        searchBox.sendKeys(Keys.ENTER);
        return new SearchResultsPage(driver);
    }
}