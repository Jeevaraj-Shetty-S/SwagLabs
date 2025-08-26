package elements;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class homepage {
	public homepage(WebDriver d) {
		this.d = d;
	}
	WebDriver d;
	
	public void clickonimage1()
	{
		d.findElement(By.xpath("//*[@id=\"item_4_img_link\"]/img")).click();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		try {
			Thread.sleep(2000);
		}
		catch(InterruptedException e) {}
	}
	
	public void clickonimage2()
	{
		d.findElement(By.xpath("//*[@id=\"item_0_img_link\"]/img")).click();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		try {
			Thread.sleep(2000);
		}
		catch(InterruptedException e) {}
	}
	
	public void clickonimage3()
	{
		d.findElement(By.xpath("//*[@id=\"item_1_img_link\"]/img")).click();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		try {
			Thread.sleep(2000);
		}
		catch(InterruptedException e) {}
	}
	
	public void clickonimage4()
	{
		d.findElement(By.xpath("//*[@id=\"item_5_img_link\"]/img")).click();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		try {
			Thread.sleep(2000);
		}
		catch(InterruptedException e) {}
	}
	
	public void clickonimage5()
	{
		d.findElement(By.xpath("//*[@id=\"item_2_img_link\"]/img")).click();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		try {
			Thread.sleep(2000);
		}
		catch(InterruptedException e) {}
	}
	
	public void clickonimage6()
	{
		d.findElement(By.xpath("//*[@id=\"item_3_img_link\"]/img")).click();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		try {
			Thread.sleep(2000);
		}
		catch(InterruptedException e) {}
	}
	
	public void backtoproduct()
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.findElement(By.id("back-to-products")).click();
	}
	public void clickonaddtocart() 
	{
		List<WebElement> addtocart = d.findElements(By.cssSelector("button[id^='add-to-cart']"));

		for (WebElement button : addtocart) {
            try {
                button.click();
                Thread.sleep(500); // Optional: short delay between clicks
            } catch (Exception e) {
                System.out.println("Error clicking button: " + e.getMessage());
            }
        }
	}
	public void clickonbacktoproduct()
	{
		d.findElement(By.id("button[id='back-to-products']")).click();
	}
	public void clickonremove() 
	{
		List<WebElement> addtocart = d.findElements(By.cssSelector("button[id^='remove']"));

		for (WebElement button : addtocart) {
            try {
                button.click();
                Thread.sleep(500); // Optional: short delay between clicks
            } catch (Exception e) {
                System.out.println("Error clicking button: " + e.getMessage());
            }
        }
	}
	public void clickoncartoption()
	{
		WebElement cart = d.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a"));
		cart.click();
	}
	public void selectAllDropdownOptions()
	{
		WebElement dropdown = d.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/div/span/select"));
		dropdown.click();
	}
	public void selectAllDropdownOptions2()
	{
		WebElement dropdown2 = d.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/div/span/select/option[2]"));
		dropdown2.click();
	}
	public void selectAllDropdownOptions1()
	{
		WebElement dropdown1 = d.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/div/span/select/option[1]"));
		dropdown1.click();
	}
	public void selectAllDropdownOptions3()
	{
		WebElement dropdown3 = d.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/div/span/select/option[3]"));
		dropdown3.click();
	}
	public void selectAllDropdownOptions4()
	{
		WebElement dropdown4 = d.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/div/span/select/option[4]"));
		dropdown4.click();
	}
}

