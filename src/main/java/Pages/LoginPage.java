package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage 
{
	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		this.driver = driver;
	}
	
	private By Username = By.id("user-name");
	private By Password = By.id("password");
	private By Loginbtn = By.id("login-button");
	
	
	public void EnterUser(String user)
	{
		driver.findElement(Username).sendKeys(user);
	}
	public void EnterPass(String pass)
	{
		driver.findElement(Password).sendKeys(pass);
	}
	public void clickLogin()
	{
		driver.findElement(Loginbtn).click();
	}
	
	public void login(String user, String pass)
	{
		EnterUser(user);
		EnterPass(pass);
		clickLogin();	
	}
	
	private By errormsg = By.cssSelector("[data-test='error']");
	public String getErrorMessage()
	{
	    return driver.findElement(errormsg).getAttribute("textContent").trim();
	}
	
	
	
}
