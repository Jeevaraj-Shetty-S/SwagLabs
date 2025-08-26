package otheroperations;

import org.openqa.selenium.WebDriver;
import elements.homepage;

public class CheckEveryProduct {
	WebDriver d;
	homepage hp;
	public CheckEveryProduct(WebDriver d)
	{
		this.d = d;
		hp = new homepage(d);
	}
	public void returntoproductpage()
	{
		d.get("https://www.saucedemo.com/inventory.html");
	}
	public void ClickOnProducts()
	{	
		try {
			Thread.sleep(2000);
		}
		catch(InterruptedException e) {}
		
		hp.clickonimage1();
		hp.backtoproduct();
		
		try {
			Thread.sleep(2000);
		}
		catch(InterruptedException e) {}
		
		hp.clickonimage2();
		hp.backtoproduct();
		
		try {
			Thread.sleep(2000);
		}
		catch(InterruptedException e) {}
		
		hp.clickonimage3();
		hp.backtoproduct();
		
		try {
			Thread.sleep(2000);
		}
		catch(InterruptedException e) {}
		
		hp.clickonimage4();
		hp.backtoproduct();
		
		try {
			Thread.sleep(2000);
		}
		catch(InterruptedException e) {}
		
		hp.clickonimage5();
		hp.backtoproduct();
		
		try {
			Thread.sleep(2000);
		}
		catch(InterruptedException e) {}
		
		hp.clickonimage6();
		hp.backtoproduct();
	}
	public void ClickOnAllAddtoProduct()
	{
		hp.clickonaddtocart();
	}
	public void ClcikOnRemoveAllProduct()
	{
		hp.clickonremove();
	}
	public void ClickOnCartOption()
	{
		hp.clickoncartoption();
	}
	public void ClickOnSortingOptions()
	{
		hp.selectAllDropdownOptions();
		try {
			Thread.sleep(2000);
		}
		catch(InterruptedException e) {}
		
		hp.selectAllDropdownOptions1();
		try {
			Thread.sleep(2000);
		}
		catch(InterruptedException e) {}
		hp.selectAllDropdownOptions();
		try {
			Thread.sleep(2000);
		}
		catch(InterruptedException e) {}
		hp.selectAllDropdownOptions2();
		try {
			Thread.sleep(2000);
		}
		catch(InterruptedException e) {}
		hp.selectAllDropdownOptions();
		try {
			Thread.sleep(2000);
		}
		catch(InterruptedException e) {}
		hp.selectAllDropdownOptions3();
		try {
			Thread.sleep(2000);
		}
		catch(InterruptedException e) {}
		hp.selectAllDropdownOptions();
		try {
			Thread.sleep(2000);
		}
		catch(InterruptedException e) {}
		hp.selectAllDropdownOptions4();
		try {
			Thread.sleep(2000);
		}
		catch(InterruptedException e) {}
	}
	
}
