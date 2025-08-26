package common;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class BrowserFactory {
	
	public WebDriver driver;
	public int option;
	public BrowserFactory(char option)
	{
		this.option = option;
	}
	public WebDriver setup()
	{
		if(option == '2')
		{
			System.setProperty("webdriver.edge.driver", "C:\\Users\\jeevaraj.shettys\\eclipse-workspace\\SwagLabs\\driver\\msedgedriver.exe");
			driver = new EdgeDriver();
			driver.get("https://www.saucedemo.com");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			return driver;
		}
		else
		{
			System.setProperty("webdriver.chrome.driver", "C:\\Users\\jeevaraj.shettys\\eclipse-workspace\\SwagLabs\\driver\\chromedriver.exe");
			driver = new ChromeDriver();
			driver.get("https://www.saucedemo.com");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			return driver;
		}
	
	}
}
