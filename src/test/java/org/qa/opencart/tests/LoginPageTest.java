package org.qa.opencart.tests;

import org.qa.opencart.base.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.opencart.constants.AppConstants;

public class LoginPageTest extends TestBase{
	
	@Test(priority = 0)
	public void lginPageNavigationTest() {
		loginpage=homepage.navigateTologin();
		String actTitle=loginpage.getLoginPageTitle();
		System.out.println("actTitle:"+actTitle);
		Assert.assertEquals(actTitle, AppConstants.Login_page_title);
	}
	@Test(priority = 1)
	public void checkForgotPwdlink() {
		Assert.assertTrue(loginpage.isForgotPwdLinkExist());
	}
	
	@Test(priority = 2)
	public void appLoginTest() {
		Assert.assertTrue(loginpage.doLogin(pr.getProperty("usernameemail"), pr.getProperty("userpassword")));
	}
	
	
	

}
