package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {
	
	@Test(groups= {"Regression","Master"})
	public void verify_account_registration()
	{
		//logger.info("*** Starting TC001_AccountRegistrationTest ***");
		try {
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		//logger.info("*** Clicked on  MyAccount link ***");
		hp.clickRegister();
		logger.info("*** Clicked on  Register link ***");
		
		AccountRegistrationPage register = new AccountRegistrationPage(driver);
		logger.info("Providing Customer Details");
		register.setFirstName(randomString());
		register.setLastName(randomString());
		register.setEmail(randomString() +"@gmail.com");
		register.setTelephone(randomNumber());
		String alphaNumaricValue = randomAlphaNumaric();
		register.setPassword(alphaNumaricValue);
		register.setConfirmPassword(alphaNumaricValue);
		register.setPrivacyPolicy();
		register.clickContinue();
		logger.info("Validating Customer Details");
		String confirmationmsg = register.getConfirmationMsg();
		if(confirmationmsg.equals("Your Account Has Been Created!"))
		{
			Assert.assertTrue(true);
		}
		else 
		{
			logger.error("Test Failed..");
			logger.debug("Debug Logs..");
			Assert.assertTrue(false);
		}
		}catch(Exception e)
		{

			Assert.fail();
		}
		logger.info("*** Test Case Finished ***");
	}
	
}
