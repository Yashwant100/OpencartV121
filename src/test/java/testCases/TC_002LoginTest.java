package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC_002LoginTest extends BaseClass {
	@Test(groups={"Sanity","Master"})
	public void verify_Login() {
		logger.info("************* Staring TC_002LoginTest ***********");
		try {
		// HomePage
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		// LoginPage
		LoginPage lp = new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.clickLogin();
		
		// MyAccountPAge
		MyAccountPage macc = new MyAccountPage(driver);
		boolean targetPage = macc.isMyAccountPageExist();
		Assert.assertEquals(targetPage,true,"Login Failed");
		}catch(Exception e) {
			Assert.fail();
		}
		logger.info("************* Finished TC_002LoginTest ***********");
	}

}
