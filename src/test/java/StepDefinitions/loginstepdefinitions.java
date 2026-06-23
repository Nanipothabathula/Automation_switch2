package StepDefinitions;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import gericUtilities.FileUtility;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageFactory.LoginPageFactory;

public class loginstepdefinitions 
{
	WebDriver driver;
	LoginPageFactory login;
	FileUtility file;
	@Given("Navigate to Automationexercise page")
	public void navigate_to_automationexercise_page()
	{
		driver = new ChromeDriver();
		login = new LoginPageFactory(driver);
		login.OpenLoginpage();
		
	}

	@When("Click on SignUp\\/Login button")
	public void click_on_sign_up_login_button() 
	{
		login.clickonsignup();
	    
	}

	@Then("New User Signup section should be displayed")
	public void new_user_signup_section_should_be_displayed() 
	{
	   String actualText = login.signuppagetext();
	   System.out.println(actualText);
	   Assert.assertEquals(actualText,"New User Signup!");
	}
	@When("Enter Username and Password")
	public void enter_username_and_password() throws Exception
	{
		file = new FileUtility();
		String username = file.readDataFromExcelSheet("Sheet1", 1, 0);
		String pwd = file.readDataFromExcelSheet("Sheet1", 1, 1);
	    login.enterUsername(username);
	    login.enterpassword(pwd);
	}

	@When("Click on Signup button")
	public void click_on_signup_button() 
	{
	    
	}

	@Then("Verify that ENTER ACCOUNT INFORMATION is visible or not")
	public void verify_that_enter_account_information_is_visible_or_not() {
	   
	}

	@Then("Fill the Title, Name, Email, Password, Date of birth Details")
	public void fill_the_title_name_email_password_date_of_birth_details() {
	
	}

	@Then("select the checkBox Sign up for our newsletter!")
	public void select_the_check_box_sign_up_for_our_newsletter() {
	    
	}

	@Then("select the check Box Receive special offers from our partners!")
	public void select_the_check_box_receive_special_offers_from_our_partners() {
	   
	}

	@Then("Fill the Detals  First name, Last name, Company, Address, Address2, Country, State, City, Zipcode, Mobile Number")
	public void fill_the_detals_first_name_last_name_company_address_address2_country_state_city_zipcode_mobile_number() {
	    
	}

	@When("Click Create Account button")
	public void click_create_account_button() {
	   
	}

	@Then("Verify that ACCOUNT CREATED! is visible")
	public void verify_that_account_created_is_visible() {
	
	}

	@When("Click Continue button")
	public void click_continue_button() {
	  
	}

	@Then("Verify that Logged in as username is visible")
	public void verify_that_logged_in_as_username_is_visible() {

	}

	@When("Click Delete Account button")
	public void click_delete_account_button() {
	    
	}

	@When("Verify that ACCOUNT DELETED! is visible and click Continue button")
	public void verify_that_account_deleted_is_visible_and_click_continue_button() {

	}



}
