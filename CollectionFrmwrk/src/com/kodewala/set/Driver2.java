package com.kodewala.set;
/*
 * Equals Method in Depth 
 * 
 * Maintaining the contract between equal and hash 
 */

class Employee
{
	String firstName;
	String lastName;
	public Employee(String firstName, String lastName) 
	{
		super();
		this.firstName = firstName;
		this.lastName = lastName;
	}

	@Override
	public boolean equals(Object obj2)
	{
		Employee e2 = (Employee) obj2; // here downcast 
		return this.firstName.equals( e2.firstName) 
				
				 & this.lastName.equals(e2.lastName);
	}
	
	@Override
	public int hashCode()
	{
		return this.firstName.hashCode()+ this.lastName.hashCode();
	}
	
	
}
public class Driver2 {
	public static void main(String[] args) {
		
		Employee p1 = new Employee("ajay" , "kumar1");
		Employee p2 = new Employee("ajay" , "kumar");
		
		System.out.println(p1.equals(p2)); // true
		System.out.println(p1.hashCode() + " "+ p2.hashCode());
	}
}
