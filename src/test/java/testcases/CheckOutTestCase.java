package testcases;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import mainAct.ActsMain;
import common.Browser;
import common.ExcelReaderCheckOut;
 
public class CheckOutTestCase
{
	WebDriver driver;
	ActsMain act;
	@Test(priority = 1)
	public void sett()
	{
		driver=Browser.startBrow();
		act=new ActsMain(driver);
	}
@Test(priority = 2)
public void loggs() throws InterruptedException
{
	  act.logg("standard_user","secret_sauce");
}
@Test(priority = 3)
public void checkout() throws Exception {
	 String filePath = "src\\test\\resources\\excelsheets\\project1.xlsx";
	 List<String[]> credentials = ExcelReaderCheckOut.getLoginData(filePath);
	 for (String[] cred : credentials) {
         String firstname = cred[0];
         String lastname = cred[1];
         String zip= cred[2];
         System.out.println(firstname);
         System.out.println(lastname);
         System.out.println(zip);
         act.fill(firstname,lastname,zip);
	 }
}
@Test(priority=4)
public void checkout2()
{
	act.check2();
}
 
	@Test(priority = 5)
	public void afterset() throws InterruptedException
	{
		driver.quit();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
 
	}
}
 
 