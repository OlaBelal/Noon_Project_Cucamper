package tests.Add_Multiple_Products_to_Cart;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/tests/Add_Multiple_Products_to_Cart/AddToCartTest.feature",
        glue = {"tests.Add_Multiple_Products_to_Cart", "tests.Common", "tests.hooks"},
        plugin = {"pretty", "html:report/cucumber-reports.html",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"}
)
public class AddToCartTestRunner extends AbstractTestNGCucumberTests {
}