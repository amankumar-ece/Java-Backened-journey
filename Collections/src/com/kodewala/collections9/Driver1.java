package com.kodewala.collections9;
/*
 * TreeSet : 
 */
import java.util.Set;
import java.util.TreeSet;

public class Driver1 {
	public static void main(String[] args) {
		
		Set<String> set  = new TreeSet<String>(); // 0(log N)
		
		set.add("Banglore");
		set.add("Chennai");
		// Zero --> same
		// -ve --> first one is smaller
		// +ve --> first one is large
		
		System.out.println(set);
	}

}
