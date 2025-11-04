package com.hrm;

import org.openqa.selenium.remote.RemoteWebDriver;

public class testBase {

	public static RemoteWebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		
		
		lounchUrl("\"https://opensource-demo.orangehrmlive.com/web/index.php/auth/login\");");
		Thread.sleep(2000);
		
		enterText("\"xpath\", \"//input[@name=\\\"username\\\"]\", \"Admin\");");
		Thread.sleep(2000);
		
		enterText("t(\"xpath\", \"//input[@type=\\\"password\\\"]\", \"admin123\");");
		Thread.sleep(2000);
		
		clickElement("\"xpath\", \"//button[@type=\\\"submit\\\"]");
		Thread.sleep(2000);
		
		getText("xpath\", \"//h6[text()='Dashboard']");
		Thread.sleep(2000);
	
	    closeBrowser();
	}
	


	private static void closeBrowser() {

		driver.quit();
	}



	private static void getText(String string) {
		// TODO Auto-generated method stub
		
	}


	private static void clickElement(String string) {
		// TODO Auto-generated method stub
		
	}


	private static void enterText(String string) {
		// TODO Auto-generated method stub
		
	}


	private static void lounchUrl(String string) {
		// TODO Auto-generated method stub
		
	}
	


	}


