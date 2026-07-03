package tests.hooks;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.testng.asserts.SoftAssert;
import tests.BaseTest.BaseTest;
import tests.Reuse.ConfigHandler;
import tests.Reuse.ExcelFileManger;
import tests.Reuse.JsonFileManger;
import tests.Reuse.ScreenShots;
import tests.driver.WebDriverFactory;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class HooksHandler extends BaseTest {

    private final Logger log = LogManager.getLogger(HooksHandler.class);

    @Before
    public void setUp() {
        configHandler = new ConfigHandler("src/main/resources/config.properties");
        jsonFileManger = new JsonFileManger("src/main/resources/data.json");
        excelFileManger = new ExcelFileManger(
                "src/main/resources/testdata.xlsx",
                "Sheet1"
        );

        driver = WebDriverFactory.getDriver(configHandler.getValue("browser"));

        softAssert = new SoftAssert();
    }

    @AfterStep
    public void checkFail(Scenario scenario) throws IOException {
        if (scenario.isFailed()) {
            File srcShoot = ScreenShots.takeScreenShot(driver, "screenshots/" + scenario.getName() + ".png");
            Allure.addAttachment("Screenshots", new FileInputStream(srcShoot));
        }
    }

    @After
    public void tearDown() {
        System.out.println("Before quit : " + driver);

        WebDriverFactory.quitDriver();

        driver = null;
        homePage = null;
        electronicsPage = null;
        searchResultsPage = null;
        cartPage = null;
        checkoutPage = null;
        productDetailsPage = null;

        System.out.println("After quit : " + driver);

        log.info("Driver closed");
    }
}
