package pageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchProductPageFactory 
{
	
	WebDriver driver;
	public SearchProductPageFactory(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(id = "//a[contains(text(),'Products')]")
	private WebElement productButton;
	@FindBy(id = "search_product")
	private WebElement search_product;
	@FindBy(id = "submit_search")
	private WebElement submit_search;
	@FindBy(id = "//div[@class='productinfo text-center']//p[contains(text(),'Men Tshirt')]")
	private WebElement Tshirt;
	
	public void opensearchpage()
	{
		driver.get("http://automationexercise.com");
	}
	public String Productsearchpage()
	{
		return search_product.getText();
	}
	public void searchtheproduct()
	{
		search_product.sendKeys("Mens Tshirt");
	}
	public void clickthesearchbuton()
	{
		submit_search.click();
	}
	public String verifydisplaysearchItem()
	{
		return Tshirt.getText();
	}
	
	
	

}
