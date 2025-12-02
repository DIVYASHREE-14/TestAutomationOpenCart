package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {
  
	public WebDriver driver;
	
	public MyAccountPage(WebDriver driver)
	{
		super(driver);
	}
	
//Locators
	
@FindBy(xpath="//h2[normalize-space()='My Account']") 
WebElement MsgmyAccount;	

@FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']") 
WebElement btnlogout;


//Actions

public boolean getMyAccountMsg()
{
	try
	{
	return(MsgmyAccount.isDisplayed());
	}
	catch(Exception e)
	{
		return false;
	}
}

public void clickLogout()
{
	btnlogout.click();
}
	
}
