package elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
public class LoginK {
	@FindBy(id="user-name")
    public WebElement username;
    @FindBy(id="password")
    public WebElement pass;
    @FindBy(id="login-button")
    public WebElement log;
    public LoginK(WebDriver driver)
    {
    	PageFactory.initElements(driver, this);
    }
}
