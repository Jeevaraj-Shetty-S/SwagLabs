package common;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Browser {
	    public static WebDriver startBrow() {
	        System.setProperty("webdriver.edge.driver", "C:\\Users\\jeevaraj.shettys\\eclipse-workspace\\SwagLabs\\driver\\msedgedriver.exe");
	        WebDriver driver = new EdgeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); // ✅ Set implicit wait here
	        driver.get("https://www.saucedemo.com");
	        return driver;
	    }
	}
