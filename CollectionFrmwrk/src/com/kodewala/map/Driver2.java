package com.kodewala.map;
/*
 * 
 * Task : Write a program and add employee Objects(Key) to TreeMap.
 * 
 */

 
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Driver2 {

	public static void main(String[] args) {

		Employee e1 = new Employee(45126 , "Aman");
		 Employee e2 = new Employee(5218, "Akash");
		 Employee e3 = new Employee(78455, "Abhi");
		 Employee e4 = new Employee(85121, "Rohit");
		 
		 TreeMap<Employee , String> tm = new TreeMap<>();
		 
		 tm.put(e1, "Aman");
		 tm.put(e2, "Abhi");
		 tm.put(e3, "Abhisek");
		 tm.put(e4, "Akash");
		 
		 for(Map.Entry<Employee, String> entry : tm.entrySet())
		 {
		 System.out.println(entry.getKey() + " and " + entry.getValue());
	  }
   }

}
