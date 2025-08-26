package elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Checkout1 
{
	    @FindBy(id="first-name")
	    public WebElement firstname;
	    @FindBy(id="last-name")
	    public WebElement lastname;
	    @FindBy(id="postal-code")
	    public WebElement zip;
	    @FindBy(id="continue")
	    public WebElement cont;
	    @FindBy(id="checkout")
	    public WebElement check;
	    @FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a")
	    public WebElement cart;
	    @FindBy(xpath="//*[@id=\"add-to-cart-sauce-labs-backpack\"]")
	    public WebElement addtocart;
	    public Checkout1(WebDriver driver)
	    {
	    	PageFactory.initElements(driver, this);
	    }
	}

