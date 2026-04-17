package org.qa.opencart.pages;

import com.microsoft.playwright.Page;

public class HomePage {
    private Page page;
	
	private String search="input[name='search']";
	private String searchIcon="div#search button";
	private String searchPageHeader="div#content h1";
	private String login="a:text('Login')";
	private String myAccountlnk="a[title='My Account']";
	
	public HomePage(Page page) {
		this.page= page;
	}
	
	public String getHomePageTitle() {
		String title=page.title();
		return title;
	}
	
	public String getHomePageURL() {
		String url=page.url();
		return url;
	}
	
	public String doSearch(String productName) {
		page.fill(search, productName);
		page.click(searchIcon);		
		String header=page.textContent(searchPageHeader);
		
		return header;
	}
	public LoginPage navigateTologin() {
		page.click(myAccountlnk);
		page.click(login);
		return new LoginPage(page);
		
	}

	
}
