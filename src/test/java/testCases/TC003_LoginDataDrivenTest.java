package testCases;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDataDrivenTest extends BaseClass {
	
	@Test(dataProvider="loginData",dataProviderClass=DataProviders.class,groups= {"dataDriven","master"})
	public void verifyLoginDDT(String email,String pwd,String exp)
	{
        logger.info("*********Starting of Test Case****************");
		
		
		logger.info("*********Home Page****************");
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		logger.info("*********Login Page****************");
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(email);
		lp.setPassword(pwd);

		lp.clickLogin();
		
		logger.info("*********My Account Page****************");
		MyAccountPage mp= new MyAccountPage(driver);
		boolean targetMsg=mp.getMyAccountMsg();
		
		/*Valid Data===========> succesfull Login===>TestPassed====>Logout
	    Valid Data===========> unsuccesfull Login===>TestFailed
	    InValid Data===========> succesfull Login===>TestFailed====>Logout
	    InValid Data===========> Unsuccesfull Login===>TestPassed
		*/
		
		logger.info("*********Validation of Account page****************");
        if(exp.equalsIgnoreCase("Valid"))//Valid Data
        {
        	if(targetMsg==true)//Succesfull Login
        	{
        		Assert.assertTrue(true);//TestPassed
        		mp.clickLogout();//logout
        	}
        	else//unsucessfullLogin
        	{
        		Assert.assertTrue(false);//TestFailed
            }
        }
        if(exp.equalsIgnoreCase("invalid"))//InValid Data
        {
        	if(targetMsg==true)//Succesfull Login
        	{
        		mp.clickLogout();//logout
        		Assert.assertTrue(false);//TestFailed
        		
        	}
        	else//UnSucessfull
        	{
        		Assert.assertTrue(true);//TestPassed
        	}
        }
		
		
		
		logger.info("*********Finish of Test Case****************");
	}

}
