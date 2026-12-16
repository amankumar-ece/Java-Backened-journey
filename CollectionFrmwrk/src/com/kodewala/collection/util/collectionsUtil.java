package com.kodewala.collection.util;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class collectionsUtil {
	public static void main(String[] args) {
		
		Map<String , String> products = new HashMap<String , String>(); // Thread safe
		
		products.put("Apple", "Iphone16");
		products.put("Samsung" , "s20");

		Map<String , String> newproducts = Collections.synchronizedMap(products);
		
		// newProducts thread safe (500 buckets) --> 5th bucket is being updated --> 499
		
		Map<String , String> concurrentProducts = new ConcurrentHashMap<String , String>(1000); //999
		
		concurrentProducts.put("BLR" , "Test"); // 10th index
	}
}
