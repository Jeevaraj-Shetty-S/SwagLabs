package elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Checkout2 
{
		@FindBy(xpath = "//*[@class='title']")
		public WebElement overviewTitle;
		@FindBy(xpath = "//*[@data-test='cart-quantity-label']")
		public WebElement qtyLabel;
		@FindBy(xpath = "//*[@data-test='cart-desc-label']")
		public WebElement descLabel;
		@FindBy(xpath = "//*[@data-test='inventory-item']")
		public WebElement cartRow;
		@FindBy(xpath = "//*[contains(@class, 'inventory_item_price')]")
		public WebElement itemPrice;
		@FindBy(xpath = "//*[contains(@class, 'summary_subtotal_label')]")
		public WebElement itemTotal;
		@FindBy(xpath = "//*[contains(@class, 'summary_tax_label')]")
		public WebElement tax;
		@FindBy(xpath = "//*[contains(@class, 'summary_total_label')]")
		public WebElement total;
		@FindBy(xpath = "//*[@id=\"item_4_title_link\"]")
		public WebElement itemLink;
		public Checkout2(WebDriver driver) {
		    PageFactory.initElements(driver, this);
		}
	}
