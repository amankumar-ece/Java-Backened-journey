package com.kodewala.hashset;
/*
 * why hashSet is Unordered?
 
  Because it is using hashing mechanism and 
  using hash code it is trying to identify the bucket number.
  
 * 
 */
import java.util.HashSet;
import java.util.Set;
/*
 * When two objects are in same hash code.... 
 */
class Employee
{
	String name;
	
	
	public Employee(String name) {
		super();
		this.name = name;
	}


	@Override
	public int hashCode()
	{
		return 1234554;
	}
	
}

public class Driver {
	
	public static void main(String[] args) {
		
		Set<Employee> emps = new HashSet<Employee>(16);
		
		Employee employee1 = new Employee("Aman");
		Employee employee2 = new Employee("Sonu");
		
		System.out.println(employee1.hashCode() + " and " + employee2.hashCode());
		
		emps.add(employee1);
		emps.add(employee2);
		
		int hash = employee1.hashCode();
		hash = hash ^ (hash >>> 16);
		int bucketIndex =(16 - 1) & hash;
		System.out.println("Employee stored at " + bucketIndex);
		

	}

}
