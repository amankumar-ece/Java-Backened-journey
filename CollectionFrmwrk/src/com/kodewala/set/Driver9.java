package com.kodewala.set;

import java.util.TreeSet;

class Employee10 implements Comparable<Employee10>
{
	int salary;
	String name;
	public Employee10(int _salary, String _name) {
		super();
		this.salary = _salary;
		this.name = _name;
	}
	@Override
	public int compareTo(Employee10 e2)  // -ve OR Zero OR +ve
	{
		return (this.salary -e2.salary);
		
		
	}
	
}
public class Driver9 {
	
	public static void main(String[] args) {
		
		Employee10 p1 = new Employee10(12000, "rohit");
		Employee10 p2 = new Employee10(9000, "rohit");
		Employee10 p3 = new Employee10(13000 , "Shubham");
		Employee10 p4 = new Employee10(40000 , "Someone");
		
		// are these comparable ? No
		
		TreeSet<Employee10> ts = new TreeSet<Employee10>(); // Will do sorting based on Salary
		
		ts.add(p1);
		ts.add(p2);
		ts.add(p3);
		ts.add(p4);
		
		System.out.println(ts);
		for(Employee10 e : ts)
		{
			System.out.println(e.name + " and " + e.salary);
		}
	}

}
