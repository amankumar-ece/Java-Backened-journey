package com.kodewala.collections12;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Driver {
	
	public static void main(String[] args) {
		
		Set<String> set = new HashSet<String>();
		set.add("xyz"); // Hashmap --> Key= xyz , value ? --> dummy value
		System.out.println();
		// Storing key(Key will be Unique) and Value(Can be duplicate)
		Map<String , String > map = new HashMap<String ,String>();  // default cap --> 16
		
		map.put("KA" , "BLR");
		map.put("TN", "CH");
		map.put("TS", "HYD");
		map.put("AP" , "VPT");
		map.put("GJ", "Gandhinagar");
		map.put("PB", "CG");
		map.put("HR", "CG");
		System.out.println(map.get("KA"));
	}

}
