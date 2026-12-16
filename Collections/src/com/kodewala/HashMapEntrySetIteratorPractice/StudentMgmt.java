package com.kodewala.HashMapEntrySetIteratorPractice;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class StudentMgmt {

	public static void main(String[] args) {
		
		Map<String ,Integer> marks = new HashMap<String , Integer>();
		
		marks.put("Aman", 85);
		marks.put("Akash", 76);
		marks.put("Rahul", 92);
		marks.put("Abhi", 89);
		
	//	convert the map to set of Entry
		
		Set<Entry<String, Integer>> set = marks.entrySet();
		
		Iterator<Entry<String ,Integer>> itr = set.iterator();
		while(itr.hasNext())
		{
			Entry<String ,Integer> entry = itr.next();
			System.out.println(entry.getKey() + " : " + entry.getValue());
		}
		
	}
}
