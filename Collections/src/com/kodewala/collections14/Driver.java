package com.kodewala.collections14;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Driver {
	public static void main(String[] args) {
		
		Set<String> products =new HashSet<String>();
		
		products.add("Iphone9");
		products.add("Iphone9");
		products.add("Iphone9");

		// iterate - Iterator
		
		Iterator<String> itr = products.iterator();
		
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
	}

}
