package tests.AddToCartTest;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/tests/AddToCartTest",
        glue = {"tests.AddToCartTest", "tests.Common", "tests.hooks"},
        plugin = {"pretty", "html:report/cucumber-reports.html",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"}
)
public class AddToCartTestRunner extends AbstractTestNGCucumberTests {
}