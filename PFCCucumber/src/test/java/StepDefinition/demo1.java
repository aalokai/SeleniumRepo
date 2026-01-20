package StepDefinition;

import Browser.browser;
import Pages.Page1;
import Pages.Page2;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class demo1 {
	@Given("Open the browser")
	public void open_the_browser() throws Exception {
		browser.openBrowser();
	}

	@When("User enters the URL")
	public void user_enters_the_url() throws Exception {
		browser.navigate("Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus");
	}

	@Then("User verifies the {string} title")
	public void user_verifies_the_title(String string) {
		
	}
	
	@Then("Click Create Account")
	public void click_create_account() throws Exception {
		Page1.click("Create Account");
	}
	

	@When("Enter username'Apple'")
	public void enter_username_apple() {
		Page2.fullName("AalokTiwari");
	}

	@When("Enter username'Banana'")
	public void enter_username_banana() {
		Page2.fullName("AalokTiwari");
	}

	@When("Enter username'Appple123454321'")
	public void enter_username_appple123454321() {
		
	}

	@Then("User verifies the result")
	public void user_verifies_the_result() {
		
	}

	@When("Enter username'Banana123454321'")
	public void enter_username_banana123454321() {
		
	}



}


//copy here step definition after generating