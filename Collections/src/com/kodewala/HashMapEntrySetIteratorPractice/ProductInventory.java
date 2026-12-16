package com.kodewala.HashMapEntrySetIteratorPractice;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class ProductInventory {
	public static void main(String[] args) {
		
		Map<String , Integer > products = new HashMap<String , Integer>();
		
		products.put("Laptop" , 5);
		products.put("Mouse",  75);
		products.put("Keyboard", 8);
		products.put("Monitor", 60);
		products.put("Headphones" , 25);
		
		// Convert the Map into Set using entrySet()
		
		Set<Entry<String , Integer>> set = products.entrySet();
		
		Iterator<Entry<String ,Integer>> itr = set.iterator();
		
		while(itr.hasNext())
		{
			Entry<String ,Integer> entry = itr.next();
			if(entry.getValue()<10)
			{
				System.out.println("Products with low Stock: " + entry.getKey() + " : " + entry.getValue());
			}
			
			if(entry.getValue() > 50) {
				System.out.println("Products with High Stock: " +entry.getKey() + " : " + entry.getValue());
			}
		}
	}

}
