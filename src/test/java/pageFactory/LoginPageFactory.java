package pageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageFactory 
{

	WebDriver driver;
	
	public LoginPageFactory(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="email")
	private WebElement Username;
	
	@FindBy(name="password")
	private WebElement Email;
	@FindBy(xpath = "//a[contains(text(),'Signup / Login')]")
	private WebElement signupbutton;
	@FindBy (xpath = "//h2[text()='New User Signup!']")
	private WebElement signuptext;
	private WebElement gender;
	@FindBy(id = "password")
	private WebElement pwd;
	@FindBy(id = "days")
	private WebElement 	DayDropDown;
	@FindBy(id = "months")
	private WebElement 	MonthDropDown;
	@FindBy(id = "years")
	private WebElement 	YearsDropDown;
	@FindBy(id = "optin")
	private WebElement 	checkBox;
	

	
	public void OpenLoginpage()
	{
		driver.get("https://automationexercise.com/#google_vignette");
	
	}
	public void enterUsername(String username)
	{
		Username.sendKeys(username);
	}
	public void enterpassword(String password)
	{
		Email.sendKeys(password);
	}
	public void login(String username, String pwdTxt)
	{
		enterUsername(username);
		enterpassword(pwdTxt);
	}
	public void clickonsignup()
	{
		signupbutton.click();
	}
	public String signuppagetext()
	{
		return signuptext.getText();
	}
	 
	

}
