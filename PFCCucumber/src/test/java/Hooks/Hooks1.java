package Hooks;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;

public class Hooks1 {
	@Before
	public void beforeMethod() {
		System.out.println("Before Scenario");
	}
	
	@BeforeStep
	public void beforeEverySteps() {
		System.out.println("Before Every Step");
	}
	
	@AfterStep
	public void afterEverySteps() {
		System.out.println("After Every Step");
	}
	
	@After
	public void afterMethod() {
		System.out.println("After Scenario");
	}
	
}