package otheroperations;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import common.BrowserFactory;

public class Driverinitnexit {
	public WebDriver d;
	@BeforeSuite
	public void init()
	{
		BrowserFactory b = new BrowserFactory('2');
		d= b.setup();
	}
	
	@AfterSuite(alwaysRun = true)
	public void stop()
	{
		if(d != null)
		{
			d.quit();
			d=null;
			System.out.println("Done ");
		}
	}
}
