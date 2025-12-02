package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class HomePage extends BasePage {
	
	public WebDriver driver;
//Constructor	
public HomePage(WebDriver driver) {
	super(driver);
}
//Locators
@FindBy(xpath="//a[@title='My Account']")
WebElement btnMyAccount;

@FindBy(xpath="//a[normalize-space()='Register']")
WebElement btnMyRegistration;

@FindBy(xpath="//a[normalize-space()='Login']") 
WebElement btnlogin;


//Actions
public void clickMyAccount()
{
	btnMyAccount.click();
}
public void clickMyRegistration()
{
	btnMyRegistration.click();
}
public void clickLogin()
{
	btnlogin.click();
}
	

}
