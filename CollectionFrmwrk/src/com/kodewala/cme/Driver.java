package com.kodewala.cme;
/*
 * ConcurrentModificationException : if your collection is not allowing you to modify the structure
 *                                   , modify means adding or removing the Element while Iteration 
 *                                   and throwing concurrent modification Exception, Those Collection 
 *                                   are called Fail fast.
 *                
 * 
 */
import java.util.ArrayList;
import java.util.List;

public class Driver {

	public static void main(String[] args) {

		List<String > products = new ArrayList<String>();
		
		products.add("Apple");
		products.add("#Samsung");
		products.add("LG");
		products.add("Something");
		
		for (String product : products) // Loop though OR Iterating the list
		{
			if(product.startsWith("#"))
			{
				products.remove(product);  // Removing the element OR modifying the list
			}
		}
	}

}
