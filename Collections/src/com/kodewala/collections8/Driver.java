package com.kodewala.collections8;

import java.util.HashSet;

public class Driver {

	public static void main(String[] args) {
		
		String name1 = "Vaidik";
		String name2 = "Vaidik";
		
		System.out.println(name1.equals(name2));
		
		Customer  c1 = new Customer("Vaidik" , "Namdev" , "vn@kw.com");
		Customer  c2 = new Customer("Aman" , "Das" , "amn@k.com");
		Customer  c3 = new Customer("Shubham" , "sharma" , "ss@kw.com");
		Customer  c4 = new Customer("Vaidik" , "Namdev" , "vn@kw.com");
	
		/*Customer  c5 = new Customer("Sonu" , "kumar" , "Rahul@k.com");
		Customer  c6 = new Customer("minu" , "singh" , "minu@k.com");
		Customer  c7 = new Customer("Abhi" , "kumar" , "Abhi@k.com");
		Customer  c8 = new Customer("vaidik" , "namdev" , "vaidik@k.com");
		Customer  c9 = new Customer("shubham" , "raj" , "shubham@k.com");
		*/
		System.out.println(c1.equals(c4) + " "+ c1.hashCode() + " "+ c4.hashCode());
		
		
	    // Store Customers
		HashSet<Customer> customers = new HashSet<Customer>(64);
		customers.add(c1);
		customers.add(c2);
		customers.add(c3);
		customers.add(c4);
		/*
		customers.add(c5);
		customers.add(c6);
		customers.add(c7);
		customers.add(c8);
		customers.add(c9);
		*/
		
		System.out.println(customers.size());
		
	}	
}
