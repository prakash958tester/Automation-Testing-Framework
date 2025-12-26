package DemoblazePOM;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.UnexpectedAlertBehaviour;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.WebDriverWait;

public class testBase 
{
public static WebDriver driver;
public static WebDriverWait ww;

public static void browserSetup()
{
	ChromeOptions co  = new ChromeOptions();
	co.addArguments("--guest");
	 driver = new ChromeDriver(co);
	 ww = new WebDriverWait(driver, Duration.ofSeconds(10));
}

public static void max()
{
	driver.manage().window().maximize();	
}

public static void geturl(String url)
{
	driver.get(url);
}

public static void teardown()
{
	driver.quit();
}
public static void screenShot(String name)
{
	try 
	{
	TakesScreenshot ts = (TakesScreenshot) driver;
	File cap = ts.getScreenshotAs(OutputType.FILE);
	File dest = new File("./SS/"+name+".png");
	FileHandler.copy(cap, dest);
	}
	catch(Exception e)
	{
		System.out.println(e);
	}
}
}
