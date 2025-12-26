package DemoblazePOM;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class cartPage extends testBase
{
	public cartPage()
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[text()='Cart']")
	public static WebElement carpage;
	@FindBy(xpath="//button[text()='Place Order']")
	public static WebElement placeorder;
	@FindBy(xpath="//tbody[@id='tbodyid']//td[2]")
	public static WebElement confirmprod;
	@FindBy(id="name")
	public static WebElement name1;
	@FindBy(id="country")
	public static WebElement country;
	@FindBy(id="city")
	public static WebElement city;
	@FindBy(id="card")
	public static WebElement card;
	@FindBy(id="month")
	public static WebElement month;
	@FindBy(id="year")
	public static WebElement year;
	@FindBy(xpath="//button[text()='Purchase']")
	public static WebElement purchase;
	@FindBy(xpath="//div[contains(@class,'sweet-alert')]")
	public static WebElement prodverify;
	
	public void confirmProduct()
	{
		carpage.click();
		WebElement confirmprod1= ww.until(ExpectedConditions.elementToBeClickable(confirmprod));
		if(confirmprod1.getText().equalsIgnoreCase("Nokia lumia 1520"))
		{
			System.out.println("Order correctly added into a cart");
			placeorder.click();
		}
	}
	public void paymentPage()
	{
		name1.sendKeys("JP Test");
		country.sendKeys("India");
		city.sendKeys("Chennai");
		card.sendKeys("235689235689");
		month.sendKeys("12");
		year.sendKeys("2026");
		purchase.click();
	}
	public void orderConfirm()
	{
		if(prodverify.getText().contains("Thank you"))
		{
			System.out.println("Order Placed Successfully");
		}
	}

}
