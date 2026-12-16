package com.kodewala.cme;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver1 {
	public static void main(String[] args) {
		
		List<String> products = new ArrayList<String>();
	// 	List<String> products = new CopyOnwriteArrayList<String>();  FAIL Safe ()

		products.add("Apple");
		products.add("#samsung");
		products.add("LG");
		products.add("something");
		
		Iterator<String> itr = products.iterator();
		
		while(itr.hasNext())
		{
			String element = (String) itr.next();
			if(element.startsWith("#"))
			{
				itr.remove();
				System.out.println(" removing the junk element");
			}
			
			System.out.println(products);
		}
	}
}
