package pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage {
	
	public WebDriver driver;
	//Constructor
	public RegistrationPage(WebDriver driver)
	{
		super(driver);
	}
//Locators
@FindBy(xpath="//input[@id='input-firstname']")  
WebElement txt_firstName;
@FindBy(xpath="//input[@id='input-lastname']") 
WebElement txt_lastName;
@FindBy(xpath="//input[@id='input-email']") 
WebElement txt_eMail;
@FindBy(xpath="//input[@id='input-telephone']") 
WebElement txt_telephone;
@FindBy(xpath="//input[@id='input-password']") 
WebElement txt_password;
@FindBy(xpath="//input[@id='input-confirm']") 
WebElement txt_passwordConfirm;
@FindBy(xpath="//input[@name='agree']")  
WebElement chc_policyagree;
@FindBy(xpath="//input[@value='Continue']") 
WebElement btn_continue;
@FindBy(xpath="//div[@id='content']//h1") 
WebElement confirmMsg;


//Actions
public void firstName(String fName)
{
	txt_firstName.sendKeys(fName);
}
public void lastName(String lName)
{
	txt_lastName.sendKeys(lName);
}
public void eMail(String email)
{
	txt_eMail.sendKeys(email);
}
public void telephone(String tphone)
{
	txt_telephone.sendKeys(tphone);
}
public void password(String pwd)
{
	txt_password.sendKeys(pwd);
}
public void confirmpassword(String cpwd)
{
	txt_passwordConfirm.sendKeys(cpwd);
}
public void checkPolicyAgree()
{
	chc_policyagree.click();
}
public void clickContinue()
{
	btn_continue.click();
	
//	//sol2
//	btn_continue.submit();
//	
//	//sol3
//	Actions act = new Actions(driver);
//	act.moveToElement(btn_continue).click().perform();
//	
//	//sol4
//	btn_continue.sendKeys(Keys.RETURN);
//	
//	//sol5
//	JavascriptExecutor js=(JavascriptExecutor)driver;
//	js.executeScript("arguments[0].click();",btn_continue);
//	
//	//sol6
//	//ExplicitWait
}

public String getConfirmationsg()
{
	try	{
		return (confirmMsg.getText());
	}
	catch(Exception e)
	{
		return(e.getMessage());
	}
}





}
