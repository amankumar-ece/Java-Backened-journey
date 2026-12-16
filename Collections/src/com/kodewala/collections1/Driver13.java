package com.kodewala.collections1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver13 {
	public static void main(String[] args) {
		
		List<String> products = new ArrayList<String>();
		
		products.add("Iphone 18");
		products.add("Iphone19");
		products.add("Iphone17");
		products.add("Iphone10");
		
		// for loop
		
		for(int index = 0; index < products.size(); index++)
		{
			System.out.println(products.get(index));
		}
		
		// for each loop
		
		for(String product : products)
		{
			System.out.println( product);
		}
		
		// using Iterator 
		
		Iterator<String> itr = products.iterator();
		while(itr.hasNext()) // check if next element is available Or Not. ---> forward Direction
		{
			String product = itr.next(); // getting the Element
			System.out.println(product);
		}
	}

}
