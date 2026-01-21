package Hooks;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;

public class Hook1 {
@Before
public void beforeMethod() {
	System.out.println("Before Scenario");
}
@BeforeStep
public void beforeStepMethod() {
	System.out.println("Before Step ");
}
@After
public void afterMethod() {
	System.out.println("After Scenario");
}
@AfterStep
public void afterStepMethod() {
	System.out.println("After Step");
}
@Before("@Smoke")
public void beforeSmokeMethod() {
	System.out.println("Before Smoke Scenario");
}
@After("@Smoke")
public void afterSmokeMethod() {
	System.out.println("After Smoke Scenario");
}
}
