package TestRunner;

import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

@CucumberOptions(
		features="src//test//resources//Features", 
glue = {"StepDefinition","Hooks"},monochrome=true,
plugin= {"pretty","html:target/htmlreports.html"})

public class TestRunner extends AbstractTestNGCucumberTests{

}
