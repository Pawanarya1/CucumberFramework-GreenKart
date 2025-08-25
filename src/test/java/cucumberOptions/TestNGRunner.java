package cucumberOptions;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions (features = "src/test/resources/features", glue = {"stepDefinitions","hooks"},monochrome = true
				, plugin = {"pretty", "html:target/cucumber-report.html"
							,"json:target/cucumber.json"
							,"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
							,"rerun:target/failed_scenarios.txt"}
					
					
		)
public class TestNGRunner extends AbstractTestNGCucumberTests{

	
}
