package mainAct;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert; 
import elements.Checkout1;
import elements.Checkout2;
import elements.LoginK;

public class ActsMain 
{
	private WebDriver driver;
    private Checkout1 el;
    private LoginK lo;
    private Checkout2 checkk2;
    public ActsMain(WebDriver driver)
    {
    	this.driver=driver;
    	this.lo=new LoginK(driver);
    	this.el=new Checkout1(driver);
    	this.checkk2=new Checkout2(driver);
    }
    public void logg(String user,String pass) throws InterruptedException
    {
    	lo.username.clear();
    	lo.username.sendKeys(user);
    	Thread.sleep(2000);  
    	lo.pass.clear();
    	lo.pass.sendKeys(pass);
    	Thread.sleep(2000);
    	lo.log.click();
    	Thread.sleep(2000);
    }
    
    public void loggExcel(String user,String pass) throws InterruptedException
    {
    	lo.username.clear();
    	lo.username.sendKeys(user);
    	Thread.sleep(2000);  
    	lo.pass.clear();
    	lo.pass.sendKeys(pass);
    	Thread.sleep(2000);
    	lo.log.click();
    	Thread.sleep(2000);
    	if (!driver.getCurrentUrl().contains("inventory")) {
            System.out.println("Login successful ");
            driver.navigate().back(); // Go back to login page
        } else {
            System.out.println("Login failed"+ user + " " + pass);
        }
    }
    public void clearthefield()
    {
    	lo.username.clear();
    	lo.pass.clear();
    }
    public void clearpass()
    {
    	driver.findElement(By.id("password")).clear();
    }
    public void fill(String fn,String ln,String num) throws InterruptedException
    {
    	System.out.println("This is running ");
    	el.addtocart.click();
    	Thread.sleep(2000);
    	el.cart.click();
    	Thread.sleep(2000);
    	el.check.click();
    	Thread.sleep(2000);
    	el.firstname.sendKeys(fn);
    	Thread.sleep(2000);
    	el.lastname.sendKeys(ln);
    	Thread.sleep(2000);
    	el.zip.sendKeys(num);
    	Thread.sleep(2000);
    	el.cont.click();
    	Thread.sleep(2000);
    }
    public void check2() 
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("checkout-step-two.html"));
        // Title
        String title = checkk2.overviewTitle.getText().trim();
        Assert.assertEquals(title, "Checkout: Overview", "Title mismatch");
        // Labels
        Assert.assertEquals(checkk2.qtyLabel.getText().trim(), "QTY", "Quantity label mismatch");
        Assert.assertEquals(checkk2.descLabel.getText().trim(), "Description", "Description label mismatch");
        // Prices
        double linePrice = money(checkk2.itemPrice.getText());
        double itemTotal = money(checkk2.itemTotal.getText().replace("Item total:", ""));
        double taxAmount = money(checkk2.tax.getText().replace("Tax:", ""));
        double totalAmount = money(checkk2.total.getText().replace("Total:", ""));
        // ✅ Print values
        System.out.println("----- Checkout Summary -----");
        System.out.println("Item Price: $" + linePrice);
        System.out.println("Item Total: $" + itemTotal);
        System.out.println("Tax Amount: $" + taxAmount);
        System.out.println("Total Amount: $" + totalAmount);
        System.out.println("----------------------------");
        Assert.assertEquals(itemTotal, linePrice, 0.001, "Item total != line price");
        Assert.assertTrue(taxAmount >= 0.0, "Tax should be >= 0");
        Assert.assertEquals(totalAmount, itemTotal + taxAmount, 0.001, "Total calculation mismatch");
        // Navigate to product page
        checkk2.itemLink.click();
        wait.until(ExpectedConditions.urlContains("inventory-item.html"));
        String currentUrl = driver.getCurrentUrl();
        System.out.println("DEBUG: Navigated to URL = " + currentUrl);
        Assert.assertTrue(currentUrl.contains("inventory-item.html?id=4"), "Redirection to product page failed");
        WebElement productNameElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector("[data-test='inventory-item-name'], .inventory_details_name")));
        String productName = productNameElement.getText();
        System.out.println("Product Name: " + productName);
        Assert.assertTrue(productName.contains("Sauce Labs Backpack"), "Product name mismatch");
    }
    private double money(String text) {
        return Double.parseDouble(text.replaceAll("[^0-9.\\-]", "").trim());
    }
}
 