package com.cucumberstepdefinations;

import java.awt.List;
import java.util.Map;

import com.google.common.collect.Multiset.Entry;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;


public class Parameters {
	
	@Given("I have {String} apples")
	public void acceptApple(String qty) {
		System.out.println("I have" +qty+ "apples");
		
	}
	@Given("I have following fruits:")
	public void acceptListOffFruits(DataTable fruits) {
		System.out.println("I have following fruits:");
		 
		Map<String,List>data=fruits.asMap(String.class,List.class);
		for(Map.Entry<String, List>entry:data.entrySet()) {
			System.out.println(entry.getKey()+":"+entry.getValue());
			
			}
	}
	 
	
      
	

}
