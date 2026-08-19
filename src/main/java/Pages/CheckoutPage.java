package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage 
{
	WebDriver driver;
	public CheckoutPage(WebDriver driver)
	{
		this.driver = driver;
	}
	
	By checkoutTitle = By.className("class=\"title\"");
	By firstName = By.id("first-name");
	By lastName = By.id("last-name");
	By postalCode = By.id("postal-code");
	By continueButton = By.id("continue");
	By cancelButton = By.id("cancel");
	
	public String getCheckoutTitle()
	{
		return driver.findElement(checkoutTitle).getText();	
	}
	public void enterFirstName()
	{
		driver.findElement(firstName).sendKeys("Shital");
	}
	public void enterLastName()
	{
		driver.findElement(lastName).sendKeys("Motghare");
	}
	public void enterPostalCode()
	{
		driver.findElement(postalCode).sendKeys("123456");
	}
	public void clickContinueButton()
	{
		driver.findElement(continueButton).click();
	}
	public void clickCancelButton()
	{
		driver.findElement(cancelButton).click();
	}
}
