package org.qa.opencart.base;

import java.util.Properties;

import org.qa.opencart.factory.PlaywrightFactory;
import org.qa.opencart.pages.HomePage;
import org.qa.opencart.pages.LoginPage;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import com.beust.jcommander.Parameter;
import com.microsoft.playwright.Page;

public class TestBase {
	
	PlaywrightFactory pf;
	Page page;
	protected HomePage homepage;
	protected LoginPage loginpage;
	protected Properties pr;
	
	@Parameters({"browser"})
	@BeforeTest
	public void setup(String browserName) {
		pf= new PlaywrightFactory();
		pr= pf.initProp();
		if(browserName !=null) {
			pr.setProperty("browser", browserName);
		}
		
		page=pf.initBrowser(pr);
		homepage= new HomePage(page);	
		
	}
	
	@AfterTest
	public void tearDown() {
		page.context().browser().close();
	}

}
