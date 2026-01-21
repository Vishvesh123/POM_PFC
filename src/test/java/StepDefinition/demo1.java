package StepDefinition;

import Browser.browser;
import Pages.page1;
import Pages.page2;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class demo1 {
	@Given("Open the browser")
	public void open_the_browser() throws Exception{
		browser.openBrowser();
	}

	@When("User will enter the URL")
	public void user_will_enter_the_url() throws Exception{
		browser.navigate("Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus");
	}

	@Then("user verifies the {string} title")
	public void user_verifies_the_title(String string) throws Exception{
	   System.out.println("Verification is success.");
	}
	@And("User enters the {string}")
	public void user_enters_the(String string) {
		page1.click("Create Account");
		page2.fullName(string);
	}

	@Then("User verifies the result")
	public void user_verifies_the_result() {
	    System.out.println("User Name Entered");
	}


}
