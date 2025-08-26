package testcases;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import common.Browser;
import common.LoginExcelReader;
import mainAct.ActsMain;

public class LoginTestCase{
	
	WebDriver driver;
	ActsMain act;
	@Test(priority = 1)
	public void sett()
	{
		driver=Browser.startBrow();
		act=new ActsMain(driver);
	}
	@Test(priority = 2)
	public void loggs() throws Exception
	{
		 String filePath = "src/test/resources/excelsheets/login_test_cases.xlsx";
		 List<String[]> credentials = LoginExcelReader.getLoginData(filePath);
		 for (String[] cred : credentials) 
		 {
	         String username= cred[0].trim();
	         String password = cred[1].trim();
	         System.out.println(username);
	         act.loggExcel(username,password);
	         driver.get("https://www.saucedemo.com/");
		 }
	}
	
}
