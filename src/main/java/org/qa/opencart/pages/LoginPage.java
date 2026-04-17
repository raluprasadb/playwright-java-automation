package org.qa.opencart.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.junit.UsePlaywright;
import com.microsoft.playwright.options.AriaRole;
@UsePlaywright
public class LoginPage {
	private Page page;
	private String emailId = "input[id=input-email]";
	private String password = "input[id=input-password]";
	private String loginBtn = "input[value=Login]";
	private String forgotPwdLnk = "//div[@class='form-group']//a[normalize-space()='Forgotten Password']";
	private String logOut="//a[@class='list-group-item' and text()='Logout']";
	private Locator logoutLocaor;
	public LoginPage(Page page) {
		this.page = page;
		this.logoutLocaor=page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Logout"));
	}

	public String getLoginPageTitle() {

		return page.title();
	}

	public boolean isForgotPwdLinkExist() {

		return page.isVisible(forgotPwdLnk);
	}
	
	public boolean doLogin(String userid,String Upassword) {
		page.fill(emailId, userid);
		page.fill(password, Upassword);
		page.click(loginBtn);
		System.out.println("User is loged in yet to verify..");
		if(page.locator(logOut).isVisible()) {
			System.out.println("User is loged in successfully...");
			return true;
		}
		return false;
		
		
	}

}
