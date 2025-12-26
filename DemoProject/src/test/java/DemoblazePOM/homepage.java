package DemoblazePOM;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class homepage extends testBase
{
	public homepage()
	{
		
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="nameofuser")
	public static WebElement home;
	@FindBy(xpath="//a[@class='list-group-item']")
	public static List<WebElement> filter;
	@FindBy(xpath="//a[text()='Nokia lumia 1520']")
	public static WebElement phone;
	@FindBy(xpath="//a[text()='Add to cart']")
	public static WebElement addcart;
	
	public void verifyhome()
	{
		   try {
	            Alert alert = ww.until(ExpectedConditions.alertIsPresent());
	            System.out.println("Alert message: " + alert.getText());
	            alert.accept();
	            return; 
	        } catch (Exception e) {
	            
	        }
	        WebElement user =
	                ww.until(ExpectedConditions.visibilityOf(home));

	        if (user.getText().toLowerCase().contains("welcome")) {
	            System.out.println("Homepage Login Successful");
	        } else {
	            System.out.println("Homepage Login Failed");
	        }
	}
	
	public void filterProduct(String product)
	{
		for(WebElement fil: filter)
		{
			if(fil.getText().equalsIgnoreCase(product))
					{
				fil.click();
					}
		}
	}
	public void selectProduct()
	{
		phone.click();
		WebElement addcart1= ww.until(ExpectedConditions.elementToBeClickable(addcart));
		addcart1.click();
		Alert alert = ww.until(ExpectedConditions.alertIsPresent());
		alert.accept();
	}
	
}
