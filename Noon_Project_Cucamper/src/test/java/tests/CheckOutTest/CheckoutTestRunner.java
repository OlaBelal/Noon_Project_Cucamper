package tests.CheckOutTest;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/tests/CheckoutTest",
        glue = {"tests.CheckOutTest", "tests.Common", "tests.hooks"},
        plugin = {"pretty", "html:report/cucumber-reports.html",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"}
)
public class CheckoutTestRunner extends AbstractTestNGCucumberTests {
}