package com.kodewala.collections7;
/*
 * Load Factor :
 * 
 * Threshold :
 */
import java.util.HashSet;
import java.util.Set;

public class Driver {
	public static void main(String[] args) {
	
		// default : 16
		// LF : default .75 --> 75%
		// TH : 12
		// Once you add more than 75% of an elements(TH > 12) --> Doubled --> 32
		Set<String> set = new HashSet<String>();
		
		set.add("BLR1");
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
		set.add("BLR12"); // 12th Element
		System.out.println(set);
		set.add("BLR13"); // 13TH Element
		
	}

}
