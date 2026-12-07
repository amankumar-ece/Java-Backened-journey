package com.kodewala.collections.contract;

import java.util.HashSet;
import java.util.Set;

/*
 * 
 */
class Customer {
		
		int customerId;
		String customerName;
		String email;
		String phoneNumber;
		public Customer(int customerId, String customerName, String email, String phoneNumber) {
			super();
			this.customerId = customerId;
			this.customerName = customerName;
			this.email = email;
			this.phoneNumber = phoneNumber;
		}
		
@Override	
			public boolean equals(Object obj)
			{
	if (this == obj)
		return true;
	
	if(obj ==  null || getClass() != obj.getClass())
		return false;;
	
	Customer c = (Customer) obj;
	
	return this.customerId == c.customerId;

}
@Override
public int hashCode() {
	
	return Integer.hashCode(customerId);
  }

}
class Ecommerce {
	 public static void main(String[] args) {
		
		Customer c1 = new Customer(101, "Aman" ,"aman@gmail.com" , "9545");
		
		Customer c2 = new Customer(101, "Rahul" , "rahul@gmail.com" , "8754");
		
		Customer c3 = new Customer(102, "Raj" , "raj@gmail.com" , "45212");
		
		Set<Customer> customers = new HashSet<>();
		
		customers.add(c1);
		customers.add(c2);
		customers.add(c3);
		
		System.out.println(customers.size());
		
		System.out.println(c1.equals(c2));
		
		System.out.println(c1.hashCode());
		System.out.println(c2.hashCode());
	}
}

