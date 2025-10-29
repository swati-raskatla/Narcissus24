package com.test_cases;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;

public class base_test {

	
	static RemoteWebDriver driver;
	
	public static void openBrowser(String browserName) {
		
		if (browserName.equalsIgnoreCase("chrome")) {
			driver =new ChromeDriver();
		
		}else if(browserName.equalsIgnoreCase("Firefox")) {
			driver=new FirefoxDriver();
			
		}else if(browserName.equalsIgnoreCase("safari")) {
			driver=new SafariDriver();
			
		}else
		
		throw new Error("Invalid Type"+browserName);
		
	}
	
	public static void lounchUrl(String url) {
		driver.get(url);
		
	}
	public static void enterText(String locatorType,String locatorPath,String Text) {
	     getElement(locatorType,locatorPath);
	}

	private static Object getElement(String locatorType, String locatorPath) {
		return null;
		// TODO Auto-generated method stub
	
	
	}
}
