package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"stepDefinition", "hooks"},
    plugin = {"pretty", "html:target/cucumber-reports.html"},
    monochrome = true,
    tags = "@parabank"
)
public class TestRunner extends AbstractTestNGCucumberTests {
}
