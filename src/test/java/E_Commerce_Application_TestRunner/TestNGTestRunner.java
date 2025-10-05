package E_Commerce_Application_TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src//test//java//E_Commerce_Application_FeatureFiles", glue = "E_Commerce_Application_StepDefenitions", monochrome = true, tags = "@ErrorValidation", plugin = {
		"html:target/cucumber-reports/cucumber-report.html" })
public class TestNGTestRunner extends AbstractTestNGCucumberTests {

}
