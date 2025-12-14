package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

public class TestRunner {

    @CucumberOptions(
            features = "src/test/resources/features/OurFirstFeatureFile.feature",
            glue = {"stepDefinition","hooks"},
            plugin = {
                    "pretty",
                    "html:target/cucumber-report/cucumber.html",
                    "json:target/cucumber-report/cucumber.json"
            },
            monochrome = true,
            publish = true
    )
    public class Runner extends AbstractTestNGCucumberTests{

    }
}
