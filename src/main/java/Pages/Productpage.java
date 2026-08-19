package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Productpage {
	WebDriver driver;
	public Productpage(WebDriver driver)
	{
		this.driver = driver;
	}
	
	By productTitle = By.className("title");
	By firstProduct = By.xpath("(//div[@id=\"inventory_container\"]//div[1]//div[1]//div[1]//div)[1]");
	By addToCart = By.xpath("(//button[contains(text(), \"Add to cart\")])[1]");
	By cartIcon = By.className("shopping_cart_link");
	By removeFirstProduct = By.id("remove-sauce-labs-backpack");
	
	//Methods
	public String getProductTitle()
	{
		return driver.findElement(productTitle).getText();
	}
	
	public boolean displayedFirstProduct()
	{
		return driver.findElement(firstProduct).isDisplayed();
	}
	
	public String firstProductAddToCart()
	{
		driver.findElement(addToCart).click();
		return null;
	}
	
	public void removeFirstProductFromCart()
	{
		driver.findElement(removeFirstProduct).click();
	}
	public void clickCartIcon()
	{
		driver.findElement(cartIcon).click();
	}

}
