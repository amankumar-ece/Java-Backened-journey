package com.kodewala.map;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Driver1 {
	public static void main(String[] args) {
		
		Map<String , String > map =  new HashMap<String , String>();
		
		map.put("Apple" , "Iphone");
		map.put("Samsung" , "S27 Ultra");
		map.put("Nokia", "e32");
		map.put("mi", "Redmi");
		map.put("one plus" , "15R");
		
		Set<Entry<String ,String>> entrySet = map.entrySet();
		
		Iterator<Entry<String , String >> iterator = entrySet.iterator();
		
		while(iterator.hasNext())
		{
			Entry<String , String> entry = iterator.next();
			if(entry.getKey().startsWith("S"))
			{
				System.out.println(entry.getKey() + " and " + entry.getValue());
			}
		}
		
		
	}

}
