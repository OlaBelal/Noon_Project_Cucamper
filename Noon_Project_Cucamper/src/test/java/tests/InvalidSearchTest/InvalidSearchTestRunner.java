package tests.InvalidSearchTest;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/tests/InvalidSearchTest/InvalidSearchTest.feature",
        glue = {"tests.InvalidSearchTest", "tests.Common", "tests.hooks"},
        plugin = {"pretty", "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"}
)
public class InvalidSearchTestRunner extends AbstractTestNGCucumberTests {
}