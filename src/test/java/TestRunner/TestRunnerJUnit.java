package TestRunner;


import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.testng.CucumberOptions;
@RunWith(Cucumber.class)
@CucumberOptions(
		features="src//test//resources//Features", 
glue = {"StepDefinition","Hooks"},monochrome=true,
plugin= {"junit:target/JUnit/htmlreports.xml"})

public class TestRunnerJUnit {

}

