package com.kodewala.set;

import java.util.HashSet;
import java.util.Iterator;

public class Driver10 {
	public static void main(String[] args) {
		
		HashSet<String> set = new HashSet<String>();
		
		// Adding the Elements
		set.add("BLR");
		set.add("Chennai");
		set.add("Delhi");
		set.add("Ahmedabad");
		set.add("Hyderabad");
		set.add("Amritsar");
		
	// Task - Get the city name(s) which starts with 'A'
	
	// How do you read/ iterate the collection / set
		
		for(String element : set)
		{
			if(element.startsWith("A"))
			{
				System.out.println(element);
			}
		}
		
		// using iterator
		
		Iterator<String> itr = set.iterator();
		
		while(itr.hasNext()) //check if next element is there or Not
		{
			String element = itr.next();
			if(element.startsWith("A"))
			{
				System.out.println("Cities start with A are : " + element);
				
			}
		}
	}
}
