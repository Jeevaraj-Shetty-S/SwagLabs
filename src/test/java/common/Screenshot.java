package common;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;

public class Screenshot {
	public static void captureScreenshot(WebDriver driver) throws IOException 
	{
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String folderpath = "C:\\Users\\jeevaraj.shettys\\TestingProject\\SwagLabs\\Snaps";
		String filename = "first.png";
		System.out.println("This is done");
		File dest = new File(folderpath+filename);
		FileUtils.copyFile(src, dest);
		driver.quit();
    }
}
