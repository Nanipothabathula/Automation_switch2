package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "C:\\Users\\nanip\\Desktop\\Core Java\\Automation_Switch2\\src\\test\\resources\\Features",
		glue = "StepDefinitions",
		dryRun = false
		
		)

public class cucumberTestRunner extends AbstractTestNGCucumberTests {

}
