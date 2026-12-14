package com.kodewala.map;
import java.util.Map.Entry;
import java.util.TreeMap;
/*
 * Task : Write a program and add employee Objects(Key) to TreeMap.
 * 
 */
import java.util.TreeSet;

public class Employee  implements Comparable<Employee>{
	int empId;
	String name;
	public Employee(int _empId, String _name) {
		super();
		this.empId = _empId;
		this.name = _name;
	}
	
	@Override
	public int compareTo(Employee e2)
	{
		return Integer.compare(this.empId, e2.empId);
	}
	@Override
	public String toString()
	{
		return empId + " " + name;
	}
}
