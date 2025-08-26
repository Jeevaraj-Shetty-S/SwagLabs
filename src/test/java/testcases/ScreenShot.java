package testcases;

import java.io.IOException;
import org.testng.annotations.Test;
import common.Screenshot;
import elements.Login;
import otheroperations.Driverinitnexit;

public class ScreenShot extends Driverinitnexit {
	@Test
	public void testcase() throws IOException
	{
		Login l = new Login(d);
		l.setUsername("jeevaraj");
		l.setPassword("shetty");
		l.clickLogin();
		Screenshot.captureScreenshot(d);
	}
	
}
