package com.test_cases;

import java.rmi.Remote;

import org.testng.annotations.Test;

public class login_class {

	   @Test()
	   public static void loginPage(Object userName, Object passWord, Object loginButton, String DashBoard) throws InterruptedException {
		   
		   openBrowser("chrome");
		    maxWindow();
		    lounchUrl("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login\\");
		    Thread.sleep(2000);	
		    
		    enterText(userName,"Admin");
		    Thread.sleep(2000);	
		    
		    enterText(passWord,"admin123");
		    Thread.sleep(2000);	
		    
		    clickOnElement(loginButton);
		    Thread.sleep(2000);	
		    
		    getText(DashBoard);
		    Thread.sleep(2000);
		    closeBrowser();
	}

	   private static void closeBrowser() {
		// TODO Auto-generated method stub
		
	}

	   private static void getText(String string) {
		// TODO Auto-generated method stub
		
	}

	   private static void clickOnElement(Object loginButton) {
		// TODO Auto-generated method stub
		
	}

	   private static void enterText(Object userName, String string) {
		// TODO Auto-generated method stub
		
	}

	   private static void lounchUrl(String string) {
		// TODO Auto-generated method stub
		
	}

	   private static void maxWindow() {
		// TODO Auto-generated method stub
		
	}

	   private static void openBrowser(String string) {
		// TODO Auto-generated method stub
		
	   }

}
