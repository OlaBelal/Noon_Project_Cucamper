package tests.Search_Validation_with_Invalid_Input;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/tests/Search_Validation_with_Invalid_Input/InvalidSearchTest.feature",
        glue = {"tests.Search_Validation_with_Invalid_Input", "tests.Common", "tests.hooks"},
        plugin = {"pretty", "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"}
)
public class InvalidSearchTestRunner extends AbstractTestNGCucumberTests {
}