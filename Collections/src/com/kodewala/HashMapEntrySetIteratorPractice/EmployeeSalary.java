package com.kodewala.HashMapEntrySetIteratorPractice;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class EmployeeSalary {
	public static void main(String[] args) {
		
	Map<Integer ,Double> salary = new HashMap<Integer ,Double>();
	
	salary.put(101, 45000.0);
	salary.put(103, 55000.0);
	salary.put(105, 40000.0);
	salary.put(107, 20000.0);
	
	// convert the Map into a Set Using entrySet()
	Set<Entry<Integer , Double>> set = salary.entrySet();
	
	Iterator<Entry<Integer ,Double>> itr = set.iterator();
	while(itr.hasNext())
	{
		
		Entry<Integer , Double> entry = itr.next();
		
		if(entry.getValue() > 30000)
		{
			System.out.println("Employee ID :" + entry.getKey() + " Salary : " + entry.getValue());
	
		}
	}
  }
}