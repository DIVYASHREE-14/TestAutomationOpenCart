package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
	
	public WebDriver driver;

	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
//Locators
	

@FindBy(xpath="//input[@id='input-password']")
WebElement txtpassword;
@FindBy(xpath="//input[@id='input-email']") 
WebElement txteMailAddress;
@FindBy(xpath="//input[@value='Login']") 
WebElement btnlogin;	
	
//Actions
public void setEmail(String value)
{
	txteMailAddress.sendKeys(value);
}
public void setPassword(String value)
{
	txtpassword.sendKeys(value);
}
public void clickLogin()
{
	btnlogin.click();
}
	

}
