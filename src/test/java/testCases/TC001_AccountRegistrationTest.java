package testCases;


import org.testng.Assert;

import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;

public class TC001_AccountRegistrationTest extends BaseClass{
	
	
	
		@Test(groups= {"Regression","Master"})
		public void verify_account_registration()
		{
			logger.info("***** Starting TC001_AccountRegistrationTest  ****");
			logger.debug("This is a debug log message");
			try
			{
			HomePage hp=new HomePage(driver);
			hp.clickMyAccount();
			logger.info("Clicked on MyAccount Link.. ");
			
			hp.clickRegister();
			logger.info("Clicked on Register Link.. ");
			
			AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
			
			logger.info("Providing customer details...");
			regpage.setFirstName(randomeString().toUpperCase());
			regpage.setLastName(randomeString().toUpperCase());
			regpage.setEmail(randomeString()+"@gmail.com");// randomly generated the email
			regpage.setTelephone(randomeNumber());
				
			String password=randomAlphaNumeric();
				
			regpage.setPassword(password);
			regpage.setConfirmPassword(password);
			
			regpage.setPrivacyPolicy();
			regpage.clickContinue();
			
			logger.info("Validating expected message..");
			
			String confmsg = regpage.getConfirmationMsg();
			Assert.assertEquals(confmsg, "Your Account Has Been Created!", "Confirmation message mismatch");

			logger.info("Test passed");
			} 
			catch (Exception e)
			{
				logger.error("Test failed: " + e.getMessage());
				Assert.fail("Test failed: " + e.getMessage());
			} 
			finally 
			{
			logger.info("***** Finished TC001_AccountRegistrationTest *****");
			}
		
	}
//	public String randomeString() {
//		String gn=RandomStringUtils.randomAlphabetic(5);
//		return gn;
//	}
//	public String randomeNumber() {
//		String gn=RandomStringUtils.randomNumeric(10);
//		return gn;
//	}
//	public String randomAlphaNumeric() {
//		String gn=RandomStringUtils.randomAlphabetic(5);
//		String gn1=RandomStringUtils.randomNumeric(10);
//		return (gn+"@"+gn1);
//	}
}
