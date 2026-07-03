package tests.Guest_Checkout_Flow;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/tests/Guest_Checkout_Flow/CheckOutTest.feature",
        glue = {"tests.Guest_Checkout_Flow", "tests.Common", "tests.hooks"},
        plugin = {"pretty", "html:report/cucumber-reports.html",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"}
)
public class CheckoutTestRunner extends AbstractTestNGCucumberTests {
}