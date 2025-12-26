package DemoblazePOM;

import org.openqa.selenium.WebDriver;

public class runnerClass 
{
	static WebDriver driver;
	 public static void main(String[] args)
	 {
		 testBase.browserSetup();
		 testBase.max();
		 testBase.geturl("https://demoblaze.com/");
		 loginScenario lo = new loginScenario();
		 homepage hp = new homepage();
		 cartPage cp = new cartPage();
		 lo.clicklog();
		 lo.invalidLogin("jtest12", "jtest12");
		 lo.finallogin();
		 hp.verifyhome();
		 testBase.screenShot("Invalidlogin");
		/* lo.validLogin("Jptest121", "Jptest121");
		 lo.finallogin();
		 testBase.screenShot("Login");
		 hp.verifyhome();
		 hp.filterProduct("Phone");
		 hp.selectProduct();
		 cp.confirmProduct();
		 cp.paymentPage();
		 cp.orderConfirm();
		 testBase.teardown();*/
		 
	 }

}
