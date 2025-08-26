package testcases;

import org.testng.annotations.Test;
import elements.Login;
import otheroperations.CheckEveryProduct;
import otheroperations.Driverinitnexit;

public class HomePageTestCase extends Driverinitnexit{
	CheckEveryProduct cep;
	@Test
	public void productaddtocart()
	{	
		Login l = new Login(d);
		l.setUsername("standard_user");
		l.setPassword("secret_sauce");
		l.clickLogin();
		
		cep = new CheckEveryProduct(d);
	}
	@Test(priority = 1)
	public void test1()
	{
		cep.ClickOnProducts();
		System.out.println("Test case 1 Passed ");
	}
	@Test(priority = 2)
	public void test2()
	{
		cep.ClickOnAllAddtoProduct();
		System.out.println("Test case 2 Passed ");
	}
	@Test(priority = 3)
	public void test3()
	{
		cep.ClickOnSortingOptions();
		System.out.println("Test case 3 Passed ");
	}
	@Test(priority = 4)
	public void test4()
	{
		cep.ClickOnCartOption();
		System.out.println("Test case 4 Passed ");
	}
	@Test(priority = 5)
	public void test5()
	{
		cep.returntoproductpage();
		cep.ClcikOnRemoveAllProduct();
		System.out.println("Test case 5 Passed ");
	}
	@Test(priority = 6)
	public void test6()
	{
		cep.returntoproductpage();
		cep.ClickOnProducts();
		cep.ClickOnAllAddtoProduct();
		System.out.println("Test case 6 Passed ");
	}
	@Test(priority = 7)
	public void test7()
	{
		cep.returntoproductpage();
		cep.ClickOnProducts();
		cep.ClickOnSortingOptions();
		System.out.println("Test case 7 Passed ");
	}
	@Test(priority = 8)
	public void test8()
	{
		cep.returntoproductpage();
		cep.ClickOnProducts();
		cep.ClickOnCartOption();
		System.out.println("Test case 8 Passed ");
	}
	@Test(priority = 9)
	public void test9()
	{
		cep.returntoproductpage();
		cep.ClickOnProducts();
		cep.ClcikOnRemoveAllProduct();
		System.out.println("Test case 9 Passed ");
	}
	@Test(priority = 10)
	public void test10()
	{
		cep.returntoproductpage();
		cep.ClickOnProducts();
		cep.ClickOnAllAddtoProduct();
		cep.ClickOnSortingOptions();
		System.out.println("Test case 10 Passed ");
	}
	@Test(priority = 11)
	public void test11()
	{
		cep.returntoproductpage();
		cep.ClickOnProducts();
		cep.ClickOnAllAddtoProduct();
		cep.ClickOnCartOption();
		System.out.println("Test case 11 Passed ");
	}
	@Test(priority = 12)
	public void test12()
	{
		cep.returntoproductpage();
		cep.ClickOnProducts();
		cep.ClickOnAllAddtoProduct();
		cep.ClcikOnRemoveAllProduct();
		System.out.println("Test case 12 Passed ");
	}
	@Test(priority = 13)
	public void test13()
	{
		cep.returntoproductpage();
		cep.ClickOnProducts();
		cep.ClickOnSortingOptions();
		cep.ClickOnCartOption();
		System.out.println("Test case 13 Passed ");
	}
	@Test(priority = 14)
	public void test14()
	{
		cep.returntoproductpage();
		cep.ClickOnProducts();
		cep.ClickOnSortingOptions();
		cep.ClcikOnRemoveAllProduct();
		System.out.println("Test case 14 Passed ");
	}
	@Test(priority = 15)
	public void test15()
	{
		cep.returntoproductpage();
		cep.ClickOnAllAddtoProduct();
		cep.ClickOnProducts();
		cep.ClcikOnRemoveAllProduct();
		System.out.println("Test case 15 Passed ");
	}
	@Test(priority = 16)
	public void test16()
	{
		cep.returntoproductpage();
		cep.ClickOnAllAddtoProduct();
		cep.ClickOnProducts();
		cep.ClickOnAllAddtoProduct();
		cep.ClickOnSortingOptions();
		System.out.println("Test case 16 Passed ");
	}
	@Test(priority = 17)
	public void test17()
	{
		cep.returntoproductpage();
		cep.ClickOnSortingOptions();
		cep.ClickOnAllAddtoProduct();
		cep.ClickOnProducts();
		cep.ClickOnAllAddtoProduct();
		System.out.println("Test case 17 Passed ");
	}
	
	
}
