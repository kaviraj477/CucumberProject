package testRunnerFeatureGrouping;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features=".\\src\\test\\java\\hooksPack\\hooksfeature.feature",
glue ={"hooksPack"},
dryRun= false,
monochrome = true,
plugin = {"html:target/report.html", "json:target/report.json"},
tags= "not @Scenario2")





public class TestRunner {
	

}
