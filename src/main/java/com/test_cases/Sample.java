package com.test_cases;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Sample {
	public static void main(String[] args) throws IOException {

		String baseDir=System.getProperty("user.dir");
		
        System.out.println(baseDir);
		FileInputStream fis=new FileInputStream(baseDir+"\\src\\main\\resources\\locator.properties");
	
		Properties prop=new Properties();
        prop.load(fis);
       String value= prop.getProperty("lounchUrl");
       System.out.println(value);
	}


}
