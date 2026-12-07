package com.kodewala.set;

import java.util.HashSet;

/*
 * Treeify(TFE) Feature: This got Introduced in java 8
 *  
 * In java 8 Is there Any changes done to Hashmap or HashSet?
 
    Yes,They have Introduced Treeify feature , 
    If collision is more than 8 Times At Particular Index Existing dataStructure 
    Which is linked list Will be converted to Balanced Tree.
    
    condition: The minimum capacity of collection Would be 64.
    
    
    Why they done this?
    To improve the Search Performance.
 */
public class Driver5 {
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
		
	}

}
