package Testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseClass;
import Pages.LoginPage;
import Pages.Productpage;

public class ProductTest extends BaseClass
{
	@Test
	public void verifyProductPage() throws InterruptedException
	{
    //login
	LoginPage loginpage =new LoginPage(driver);
	loginpage.login("standard_user", "secret_sauce");
	//Product page
	Productpage productpage = new Productpage(driver);
	String title = productpage.getProductTitle();
	Assert.assertEquals( title, "Products", "Products page is not displayed");	
	Thread.sleep(5000);
	}
	
	@Test
	public void verifyFirstProductDisplyed() throws InterruptedException
	{
		LoginPage loginpage  = new LoginPage(driver);
		loginpage.login("standard_user", "secret_sauce");
		
		Productpage productpage = new Productpage(driver);
		Assert.assertTrue(productpage.displayedFirstProduct(), "First product is not displayed");
		Thread.sleep(5000);
	}
	@Test
	public void addProductToCart() throws InterruptedException
	{
		LoginPage loginpage  = new LoginPage(driver);
		loginpage.login("standard_user", "secret_sauce");
		
		Productpage productpage = new Productpage(driver);
		productpage.firstProductAddToCart();
		Thread.sleep(5000);	
	}
	@Test
	public void removeProductFromCart() throws InterruptedException
	{
		LoginPage loginpage  = new LoginPage(driver);
		loginpage.login("standard_user", "secret_sauce");
		
		Productpage productpage = new Productpage(driver);
		productpage.firstProductAddToCart();
		productpage.removeFirstProductFromCart();
		Thread.sleep(5000);
	}
}
