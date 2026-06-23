package StepDefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageFactory.LoginPageFactory;
import pageFactory.SearchProductPageFactory;

public class SearchProduct 
{
	WebDriver driver;
	SearchProductPageFactory search;
	
	@Given("Navigate to Automation page")
	public void navigate_to_automation_page() 
	{
		driver = new ChromeDriver();
		search = new SearchProductPageFactory(driver);
		search.opensearchpage();
	}

	@Then("Verify that home page is visible successfully")
	public void verify_that_home_page_is_visible_successfully() 
	{
	   String ActualText = search.Productsearchpage();
	   System.out.println(ActualText);
	   Assert.assertEquals(ActualText, "Search Product");
	}

	@When("Click on Products button")
	public void click_on_products_button() 
	{
	   search.clickthesearchbuton();
	}

	@Then("Verify user is navigated to ALL PRODUCTS page successfully")
	public void verify_user_is_navigated_to_all_products_page_successfully() 
	{
	  String ActualText1 = search.verifydisplaysearchItem();
	  System.out.println(ActualText1);
	  Assert.assertEquals(ActualText1, "Men Tshirt");
	  
	}


}
