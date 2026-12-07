package com.kodewala.set;

import java.util.HashSet;
import java.util.Iterator;

public class Driver6 {
	public static void main(String[] args) {
		

		HashSet<String> set = new HashSet<String>();
		
		//Adding the Elements 
		
		set.add("BLR");
		set.add("DL");
		set.add("Chennai");
		set.add("Ahmedabad");
		set.add("Hyd");
		set.add("Amritsar");
		
		// Task - Get the city name which starts with 'A'
		
		// How do we read / iterate the collection /Set
		
		for (String element : set) 
		{
			if(element.startsWith("A")) // processing logic
			{
				System.out.println(element);
			}
		}
		
		// using iterator
		Iterator<String> itr = set.iterator();
		
		while(itr.hasNext()) // check if the Element is there or Not
		{
			String element = itr.next(); // read the Element
			if(element.startsWith("A")) // processing logic
			{
				System.out.println("cities starts with A are : " + element);
			}
		}
	}

}
