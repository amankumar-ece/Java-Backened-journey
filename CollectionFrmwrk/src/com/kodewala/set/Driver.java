package com.kodewala.set;

import java.util.HashSet;
import java.util.Set;

public class Driver {
	public static void main(String[] args) {
		
		Set<String> cities = new HashSet<String>(16);
		
		cities.add("Banglore");
		cities.add("Jaipur");
		cities.add("Mysore");
		cities.add("Hyderabad");
		cities.add("Chennai");
		
		
		System.out.println("Banglore".hashCode());
		System.out.println("Banglore".hashCode());;

		int hash = "Mysore".hashCode();
		hash = hash ^ (hash >>> 16); // hash spreading
		int bucketIndex = (16 -1) & hash;
		System.out.println("Banglore stored at "+ bucketIndex);
		
		System.out.println(cities);
	
	}

}
