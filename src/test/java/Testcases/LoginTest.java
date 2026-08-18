package Testcases;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Base.BaseClass;
import Pages.LoginPage;

public class LoginTest extends BaseClass
{
	@Test
	public void validLogin()
	{
		LoginPage loginpage = new LoginPage(driver);
		loginpage.login("standard_user", "secret_sauce");	
	}
	@Test
	public void invalidusername()
	{
		LoginPage loginpage = new LoginPage(driver);
		loginpage.login("user", "secret_sauce");	
		
		String actualMsg = loginpage.getErrorMessage();
		Assert.assertEquals(actualMsg, "Epic sadface: Username and password do not match any user in this service");
	}
	@Test
	public void emptyusernameandpassword()
	{
		LoginPage loginpage = new LoginPage(driver);
		loginpage.clickLogin();
		
		String msg = loginpage.getErrorMessage();
		Assert.assertEquals(msg, "Epic sadface: Username is required");
	}
	@Test
	public void emptyusername()
	{
		LoginPage loginpage = new LoginPage(driver);
		loginpage.EnterPass("secret_sauce");
		loginpage.clickLogin();
		
		String msg = loginpage.getErrorMessage();
		Assert.assertEquals(msg, "Epic sadface: Username is required");
	}
	@Test
	public void emptypassword()
	{
		LoginPage loginpage = new LoginPage(driver);
		loginpage.EnterUser("standard_user");
		loginpage.clickLogin();
		
		String msg = loginpage.getErrorMessage();
		Assert.assertEquals(msg, "Epic sadface: Password is required");
	}
	@Test
	public void lockedoutuser()
	{
		LoginPage loginpage = new LoginPage(driver);
		loginpage.login("locked_out_user", "secret_sauce");
		
		String msg = loginpage.getErrorMessage();
		Assert.assertEquals(msg, "Epic sadface: Sorry, this user has been locked out.");
	}
	
	@DataProvider(name = "loginData")
	public Object[][] lofinData()
	{
		return new Object[][]
       {
		{"standard_user", "secret_sauce", ""},
		{"user", "secret_sauce", "Epic sadface: Username and password do not match any user in this service" },
		{"", "", "Epic sadface: Username is required"}
	
		};
	}
}
