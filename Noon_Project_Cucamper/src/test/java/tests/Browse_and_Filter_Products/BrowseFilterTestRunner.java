package tests.Browse_and_Filter_Products;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/tests/Browse_and_Filter_Products/BrowseFilterTest.feature",
        glue = {"tests.Browse_and_Filter_Products" ,"tests.Common", "tests.hooks"},
        plugin = {"pretty", "html:report/cucumber-reports.html",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"}
)
public class BrowseFilterTestRunner extends AbstractTestNGCucumberTests {
}