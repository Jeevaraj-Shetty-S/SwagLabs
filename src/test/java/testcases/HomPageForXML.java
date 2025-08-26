package testcases;

import org.testng.annotations.Test;
import elements.Login;
import otheroperations.CheckEveryProduct;
import otheroperations.Driverinitnexit;

public class HomPageForXML extends Driverinitnexit{
	
	@Test
	public void productaddtocart()
	{	
		Login l = new Login(d);
		l.setUsername("standard_user");
		l.setPassword("secret_sauce");
		l.clickLogin();
		
		CheckEveryProduct cep = new CheckEveryProduct(d);
		
		cep.ClickOnProducts();
		cep.ClickOnAllAddtoProduct();
		cep.ClickOnSortingOptions();
		cep.ClickOnCartOption();
		cep.ClcikOnRemoveAllProduct();
	}

	
}
