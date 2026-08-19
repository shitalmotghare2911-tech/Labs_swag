package Testcases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseClass;
import Pages.CartPage;
import Pages.LoginPage;
import Pages.Productpage;

public class cartTest extends BaseClass
{
	@Test
	public void verifyCartPage()
	{
		LoginPage loginpage = new LoginPage(driver);
		loginpage.login("standard_user", "secret_sauce");
		Productpage productpage = new Productpage(driver);
		productpage.firstProductAddToCart();
		productpage.clickCartIcon();
		
		CartPage cartpage = new CartPage(driver);
		
		Assert.assertEquals(cartpage.getCartTitle(), "Your Cart",
                "Cart page is not displayed");	
	}
	@Test
	public void verifyProductInCart()
	{
		LoginPage loginpage = new LoginPage(driver);
		loginpage.login("standard_user", "secret_sauce");
		Productpage productpage = new Productpage(driver);
		productpage.firstProductAddToCart();
		productpage.clickCartIcon();
		CartPage cartpage = new CartPage(driver);
		
		Assert.assertEquals(cartpage.getProductName(), "Sauce Labs Backpack", "Cart page is not displayed");
	}

	
	

}
