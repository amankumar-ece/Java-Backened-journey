package com.kodewala.set;
/*
 * Load Factor : 0.75 --> 75%
 * current capacity(16)
 * 
 * Threshold: 16 * 75/100--> 12th  --> 
 *             Once we add 13th Element Capacity will be Doubled
 *             i.e(32)
 *  This is known to be Re-Hashing 
 *  
 */
import java.util.HashSet;

public class Driver4 {
	public static void main(String[] args) {
		
		HashSet<String> set = new HashSet<String>();
		
		set.add("B8LR1");
		set.add("BLR2");
		set.add("BLR3");
		set.add("BLR4");
		set.add("BLR5");
		set.add("BLR6");
		set.add("BLR7");
		set.add("BLR8");
		set.add("BLR9");
		set.add("BLR10");
		set.add("BLR11");
		set.add("BLR12");
		
		System.out.println(set);
		
		set.add("BLR13");
		
		System.out.println(set);
		
	}

}
