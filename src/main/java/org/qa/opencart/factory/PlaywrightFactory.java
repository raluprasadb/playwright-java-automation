package org.qa.opencart.factory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PlaywrightFactory {
		
	Playwright playwright;
	Browser browser;
	BrowserContext browserContext;
	Page page;
	Properties pr;
	
	private static ThreadLocal<Browser> tlBrowser= new ThreadLocal<>();
	private static ThreadLocal<BrowserContext> tlBrowserCtx= new ThreadLocal<>();
	private static ThreadLocal<Page> tlpage= new ThreadLocal<>();
	private static ThreadLocal<Playwright> tlPlaywright= new ThreadLocal<>();
	
	public static Browser getBrowser() {
		return tlBrowser.get();
	}
	public static BrowserContext getBrowserContext() {
		return tlBrowserCtx.get();
	}
	
	public static Page getPage() {
		return tlpage.get();
	}
	
	public static Playwright getPlaywright() {
		return tlPlaywright.get();
	}
	
	
	
	public Page initBrowser(Properties pr) {
		String browserName=pr.getProperty("browser").trim();
		System.out.println("browser name:"+browserName);
		tlPlaywright.set(Playwright.create());
		
		switch (browserName.toLowerCase()) {
		case "chromium":
			// browser= playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));	
			tlBrowser.set(getPlaywright().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)));
			break;
		
		case "chrome":
			// browser= playwright.chromium().launch(new LaunchOptions().setChannel("chrome").setHeadless(false));	
			tlBrowser.set(getPlaywright().chromium().launch(new LaunchOptions().setChannel("chrome").setHeadless(false)));
			break;
			
		case "safari":
			// browser= playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false));
			tlBrowser.set(getPlaywright().webkit().launch(new BrowserType.LaunchOptions().setHeadless(false)));
			break;

		default:
			System.out.println("please pass the right browser name..");
			break;
		} 
		
		tlBrowserCtx.set(getBrowser().newContext());
		tlpage.set(getBrowserContext().newPage());
		getPage().navigate(pr.getProperty("url"));
		
		/*
		 * browserContext=browser.newContext(); page= browserContext.newPage();
		 * page.navigate(pr.getProperty("url"));
		 */
		
		return getPage();
		
		
	}
	public Properties initProp(){
	    pr=new Properties();
		try {
			FileInputStream ip= new FileInputStream("./src/test/testresources/config/config.properties");
			pr.load(ip);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return pr;
	}

}
