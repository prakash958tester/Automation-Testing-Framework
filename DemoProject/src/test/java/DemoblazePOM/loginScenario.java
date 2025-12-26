package DemoblazePOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginScenario extends testBase
{
	
	public loginScenario()
	{
	
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[text()='Log in']")
	public static WebElement logclick;
	@FindBy(id="loginusername")
	public static WebElement un;
	@FindBy(id="loginpassword")
	public static WebElement pwd;
	@FindBy(xpath="//button[text()='Log in']")
	public static WebElement click;
	
	public void clicklog()
	{
		logclick.click();
	}
	
	public void validLogin(String uname,String pword)
	{
		un.sendKeys(uname);
		pwd.sendKeys(pword);
	}
	
	public void invalidLogin(String uname,String pword)
	{
		un.sendKeys(uname);
		pwd.sendKeys(pword);
	}
	
	public void EmptyLogincheck()
	{
		un.sendKeys(" ");
		pwd.sendKeys(" ");
	}
	public void finallogin()
	{
		click.click();
	}
	
}
