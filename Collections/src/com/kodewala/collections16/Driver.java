package com.kodewala.collections16;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Driver {
	public static void main(String[] args) {
		
		Map<String , Integer> productPriceMap = new HashMap<String ,Integer>();
		
		productPriceMap.put("Iphone18" ,  (18000));
		productPriceMap.put("Samsung s22" , (18000));
		productPriceMap.put("Iphone20" , (18000));
		productPriceMap.put("Iphone16" , (18000));

		// reading   get(productKey) --> customer thread(TC1)
		// Writing---> reseller --> put(productKey , new Price)
		
		Map<String ,Integer> productPriceMapSync = Collections.synchronizedMap(productPriceMap);
		
		productPriceMapSync.put("Iphone18" ,(19000)); // updating price
		productPriceMapSync.put("Iphone18" ,(19000)); // hold till price is update and once updated

	}
}
