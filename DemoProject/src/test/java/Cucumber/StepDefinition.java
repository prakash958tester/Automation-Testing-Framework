package Cucumber;

import DemoblazePOM.homepage;
import DemoblazePOM.loginScenario;
import DemoblazePOM.testBase;
import io.cucumber.java.en.*;
public class StepDefinition extends testBase
{
	loginScenario lo;
	homepage hp;
	
	@Given("User tries to lauch the browser")
	public void user_tries_to_lauch_the_browser() 
	{
		  browserSetup();    
	        max();
	        geturl("https://demoblaze.com/");
	        lo = new loginScenario();   
	        hp = new homepage();
	}
	@When("User tries to open the URL")
	public void user_tries_to_open_the_url() 
	{
		testBase.geturl("https://demoblaze.com/");
	}
	@Then("User tries to Maximize the browser")
	public void user_tries_to_maximize_the_browser() 
	{
		testBase.max();
	}
	@And("User clicks the login button")
	public void user_clicks_the_login_button() 
	{
	   lo.clicklog();
	}
	@Then("User enter the username")
	public void user_enter_the_username() 
	{
	lo.un.sendKeys("Jptest121");
	}
	@And("User enter the password")
	public void user_enter_the_password() 
	{
	
	lo.pwd.sendKeys("Jptest121");
	}
	@Then("User user clicks the login")
	public void user_user_clicks_the_login() 
	{
	    lo.finallogin();
	}
	@And("verify user entered into the homepage")
	public void verify_user_entered_into_the_homepage() 
	{
	    hp.verifyhome();
	}
	@Then("Take the screenshot")
	public void take_the_screenshot() 
	{
		testBase.screenShot("ValidLogin");
	}
	@Then("Close the browser")
	public void close_the_browser() 
	{
		testBase.teardown();
	}
	@Then("User enter the invalidusername")
	public void user_enter_the_invalidusername() 
	{
		lo.un.sendKeys("Jptest12");
	}
	@And("User enter the invalidpassword")
	public void user_enter_the_invalidpassword() 
	{
		lo.pwd.sendKeys("Jptest12");
	}
	
	@Then("verify user should not entered into the homepage")
	public void verify_user_should_not_entered_into_the_homepage() 
	{
	   hp.verifyhome();
	}
	@Then("Take the screenshot1")
	public void take_the_screenshot1() 
	{
		testBase.screenShot("Invalidlogin");
	}
	    


}
