package elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
	WebDriver driver;
	
	@FindBy(id = "user-name")
    WebElement usernameField;
 
    @FindBy(id = "password")
    WebElement passwordField;
 
    @FindBy(id = "login-button")
    WebElement loginbutton;
	
	public void setUsername(String username) {
		usernameField.clear();
		usernameField.sendKeys(username);
	}
	public void setPassword(String password) {
		passwordField.clear();
		passwordField.sendKeys(password);
	}
	public void clickLogin() {
		loginbutton.submit();
	}
	public String geturl(WebDriver driver)
	{
		String url = driver.getCurrentUrl();
		return url;
	}
	public Login(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
}
