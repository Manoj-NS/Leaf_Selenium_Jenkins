package leaf_test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import leaf_base.BaseClass;
import leaf_pages.HomePage;
import leaf_pages.LoginPage;
import leaf_pages.WelcomePage;
import leaf_utilities.DataProviders;

public class LoginPageTest extends BaseClass{
	
	LoginPage lp;
	WelcomePage wp;
	HomePage hp;
	
	@BeforeMethod
	public void pageSetup() {
		lp=new LoginPage(driver);
		wp=new WelcomePage(driver);
		hp=new HomePage(driver);
	}
	
	@Test(dataProvider="loginData", dataProviderClass=DataProviders.class)
	public void verifyLogin(String username, String password) {
				
		lp.loginDetails(username, password);
		
		Assert.assertTrue(wp.logoutButton(), "Logout button not displayed");
		Assert.assertTrue(wp.crmsfaLink(), "CRMSFA link not displayed");
		
		wp.clickLink();
		
		String expectedTitle="My Home | opentaps CRM";
		Assert.assertEquals(hp.getHomePageTitle().trim(), expectedTitle, "Invalid Title");
		
		
		
	}

}
