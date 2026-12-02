package com.kodewala.collections6;

import java.util.HashSet;
import java.util.Set;

public class Driver {
	public static void main(String[] args) {
		
		Set<String> set = new HashSet<String>();
		
		set.add("BLR");
		set.add("Delhi");
		set.add("Mumbai");
		set.add("Hyderabad");
		set.add("Ahmedabad");
		
		System.out.println(set);
	}

}
