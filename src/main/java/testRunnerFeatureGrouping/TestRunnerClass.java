package testRunnerFeatureGrouping;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features=".\\src\\main\\java\\hooksPack\\hooksfeature.feature",
glue ={"hooksPack"},
dryRun= false,
monochrome = true,
plugin = {"html:target/report.html", "json:target/reportTwo.json"},
tags= "not @Scenario1")





public class TestRunnerClass {
	

}
