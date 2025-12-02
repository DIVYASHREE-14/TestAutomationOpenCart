package testCases;

import java.io.File;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{
	
	@Test(groups = {"regression","master"})
	public void verifyAccountRegistrationPage() throws InterruptedException
	{
	
		
		logger.info("*********Starting of Test Case****************");
		HomePage hp=new HomePage(driver);
		logger.info("*********Click On Account****************");
		hp.clickMyAccount();
		logger.info("*********Click on Registration****************");
		hp.clickMyRegistration();
		
		
		RegistrationPage rp=new RegistrationPage(driver);
		logger.info("*********Enter Customer Details****************");
		rp.firstName(randomString());
		rp.lastName(randomString());
		rp.eMail(randomString()+"@gamil.com");
		rp.telephone(randomNumber());
		String password=randomAlpaNumeric();
		rp.password(password);
		rp.confirmpassword(password);
		rp.checkPolicyAgree();
		rp.clickContinue();
		String confimMsg=rp.getConfirmationsg();
		logger.info("*********Validation of text****************");
		//Assert.assertEquals(confimMsg,"Your Account Has Been Created!");
		Thread.sleep(2000);
		if(confimMsg.equals("Your Account Has Been Created!"))
		{
			Assert.assertTrue(true);
		}
		else
		{
			logger.error("Test Fail..........!");
			logger.debug("Test Fail..........!");
			Assert.assertTrue(false);
			
		}
		logger.info("*********Finish of Test Case****************");
    }
	

	
	

}
