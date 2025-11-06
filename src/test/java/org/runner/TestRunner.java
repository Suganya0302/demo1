package org.runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features",
    glue = "org.stepdefinitions",
    plugin = {"pretty", "html:target/cucumberReport.html"},
    monochrome = true
    )


public class TestRunner {
	
}

