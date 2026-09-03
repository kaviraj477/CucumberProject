package testRunnerFeatureGrouping;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features=".\\src\\test\\java\\featureGrouping\\File1.feature",  // path to feature file
glue ={"featureGrouping"},    // specifies the package name
dryRun= false,   // dryrun runs only the gherkin code not the actual execution (opening websites) , if it is given as true, (false- makes the command inactive)
monochrome = true, //Cleans up the console output by removing unreadable ANSI color codes and formatting symbols
                    //ANSI - American National Standards Institute
plugin = {"html:target/report.html", "json:target/report.json"}, // plugin -- used to generate report
tags= "not @Scenario2") // tags -- 'not' makes the cucumber to run all the scenarios except scenario2





public class TestRunner {
	

}
