package com.kodewala.HashMapEntrySetIteratorPractice;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class MobileContact {
	public static void main(String[] args) {
		
		Map<String , Integer> contact = new HashMap<String , Integer>();
		contact.put("Aman", 5546545);
		contact.put("Rahul", 844551515);
		contact.put("Abhisek", 2845154);
		
		// Convert the Map into Set using entrySet
		Set<Entry<String ,Integer>> set  = contact.entrySet();
		
		Iterator<Entry<String ,Integer>> itr = set.iterator();
		
		boolean found = false;
		while(itr.hasNext())
		{
			Entry <String , Integer> entry = itr.next();
			if(entry.getKey().equals("Rahul"))
			{
				 found  = true;
				System.out.println("Contact Found");
				System.out.println( "Name: " + entry.getKey());
				System.out.println("Phone: " + entry.getValue());
			}
		}
		if(!found) {
			System.out.println("Contact not found");
		}
	}
}