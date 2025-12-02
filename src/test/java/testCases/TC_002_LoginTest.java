package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC_002_LoginTest extends BaseClass {
	
	
	@Test(groups = {"sanity","master"})
	public void verifyLogin()
	{
		logger.info("*********Starting of Test Case****************");
		
		try {
		logger.info("*********Home Page****************");
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		logger.info("*********Login Page****************");
		LoginPage lp=new LoginPage(driver);
		lp.setEmail("CXeuM@gamil.com");
		lp.setPassword("ZToge@6084341878");
		lp.clickLogin();
		
		logger.info("*********My Account Page****************");
		MyAccountPage mp= new MyAccountPage(driver);
		boolean targetMsg=mp.getMyAccountMsg();
		
		logger.info("*********Validation of Account page****************");
		if(targetMsg==true)
		{
			logger.info("*********Test Passed.................!****************");
			Assert.assertTrue(true);
			
		}
		else
		{
			logger.info("*********Test Failed.................!****************");
			Assert.assertTrue(false);
		}
		
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		
		logger.info("*********Finish of Test Case****************");
		
	}

}
