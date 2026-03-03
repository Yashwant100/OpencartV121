package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC_001AccountRegistrationTest extends BaseClass{
	
	@Test(groups={"Regression","Master"})
	public void verify_account_registration() {
		try {
		logger.info("***** Starting Test Case *******");
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		logger.info("Clicking on Myaccount Link");
		hp.clickRegister();
		logger.info(" Clicking on register Link ");
		
		AccountRegistrationPage regPage = new AccountRegistrationPage(driver);
		
		logger.info("Providing User details....");
		regPage.setFirstName(randomString().toUpperCase());
		regPage.setLastName(randomString().toUpperCase());
		regPage.setEmail(randomString()+"@gmail.com"); // Randomly generated Email
		regPage.setTelephone(randomNumber()); // Random generated telephone
		
		String password = alphaNumeric(); // Random generated password
		regPage.setPassword(password);
		regPage.setConfirmPassword(password);
		
		regPage.setPrivacyPolicy();
		regPage.clickContinue();
		
		logger.info("Validating details....");
		String msg = regPage.getConfirmationMsg();
		Assert.assertEquals(msg, "Your Account Has Been Created!");
		
		logger.info("Test passed");
	} catch (Exception e) {
		logger.error("Test failed: " + e.getMessage());
		Assert.fail("Test failed: " + e.getMessage());
	} finally {
		logger.info("***** Finished TC001_AccountRegistrationTest *****");
	}
}
	

}
