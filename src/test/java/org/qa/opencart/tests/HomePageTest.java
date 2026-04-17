package org.qa.opencart.tests;

import org.qa.opencart.base.TestBase;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.opencart.constants.AppConstants; 

public class HomePageTest extends TestBase {
		
	@Test
	public void homePageTitleTest() {
		String actTitle=homepage.getHomePageTitle();
		Assert.assertEquals(actTitle, AppConstants.Home_page_title);
	}
	
	@Test
	public void homePageURL() {
		String actURL=homepage.getHomePageURL();
		Assert.assertEquals(actURL, pr.getProperty("url"));
	}
	
	@DataProvider
	public Object[][] getData(){
		
		return new Object[][] {
			{"Macbook"},{"iMac"},{"Samsung"}
		};
		
	}
	
	@Test(dataProvider = "getData")
	public void searchResult(String product) {
		String actHeader=homepage.doSearch(product);
		Assert.assertEquals(actHeader, "Search - "+product);
		
	}
	
	
	

}
