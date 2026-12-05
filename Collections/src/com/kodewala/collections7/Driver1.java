package com.kodewala.collections7;

import java.util.HashSet;
import java.util.Set;

public class Driver1 {
	public static void main(String[] args) {
		
		Employee e1 = new Employee("Aman");
		Employee e2 = new Employee("Aman");
		
		System.out.println(e1.equals(e2)); // False Because reference address different
		System.out.println(e1.hashCode() + " " + e2.hashCode());
		
		Set<Employee> set = new HashSet<Employee>();
		
	}

}
class Employee
{
	String name;

	public Employee(String name) {
		super();
		this.name = name;
	}
	
	@Override
	public boolean equals(Object e2) {
		
		System.out.println("Employee.equals.......");
		Employee emp2 = (Employee) e2; // Object obj = new Employee();
		boolean result = emp2.name.equals(this.name);
		return result;
	}
	@Override
	public int hashCode()
	{
		
		int hash = this.name.hashCode();
		return hash;
		
		
	}
	
		
}
