package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Base.BaseClass;

public class CartPage extends BaseClass
{
	
	WebDriver driver;
	public void CartPage(WebDriver driver)
	{
		this.driver= driver;
	}
	
	By cartTitle = By.xpath("//span[@class=\"title\"]");
	By productName = By.xpath("(//div[@class=\"inventory_item_name\"])[1]");
	By productPrice = By.xpath("(//div[@class=\"inventory_item_price\"])[1]");
	By removeButton = By.id("id=\"remove-sauce-labs-bike-light\"");
	By checkoutButton = By.id("checkout");
	By continueShopping = By.id("continue-shopping");
	
	public String getCartTitle()
	{
		return driver.findElement(cartTitle).getText();
	}
	
	public String getProductName()
	{
		return driver.findElement(productName).getText();	
	}
	
	public String getProductPrice()
	{
		return driver.findElement(productPrice).getText();
	}
	public void clickremoveButton()
	{
		driver.findElement(removeButton).click();
	}
	public void clickcheckoutButton()
	{
		driver.findElement(checkoutButton).click();
	}
	public void clickContinueShopping()
	{
		driver.findElement(continueShopping).click();
	}
	
	
	

}
