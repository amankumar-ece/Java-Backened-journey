package com.kodewala.ecommerce.service;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import com.kodewala.ecommerce.model.Customer;

public class CustomerService {

	private Map<Integer, Customer> customers =   new HashMap<Integer, Customer>();

	private Set<String> customerEmails = new HashSet<String>();
	
	public void registerCustomer(Customer customer) {

	    int id = customer.getCustomerId();
	    String email = customer.getEmail();

	    if (customers.containsKey(id)) {
	    	
	        System.out.println("Customer ID already exists");
	    }
	    else if(customerEmails.contains(email))
	    {
	    	System.out.println("Email Already Registered");
	    }
	    else {
	    
	    customers.put(id, customer);
	    customerEmails.add(email);
	    
	    System.out.println("Customer registered successfully");
	    
	    
	}
   }
	public Customer getCustomerById(int customerId) {
		if (customers.containsKey(customerId)) 
		{
		    return customers.get(customerId);
		} else 
		{
		    return null;
		}

	}
	public void getAllCustomers() {
		for (Customer customer : customers.values()) {
			System.out.println("Customer ID: " + customer.getCustomerId());
			System.out.println("Customer Name: " + customer.getCustomerName());
			System.out.println("Email: " + customer.getEmail());
			System.out.println("Phone Number: " + customer.getPhoneNumber());
			System.out.println("Address: " + customer.getAddress());
			
			System.out.println("........................");
		}
	}
	public void updateCustomerPhone(int customerId, String newPhoneNumber) {
		if (customers.containsKey(customerId)) {

		    Customer customer = customers.get(customerId);

		    customer.setPhoneNumber(newPhoneNumber);

		    System.out.println("Customer phone number updated successfully");

		} else {

		    System.out.println("Customer not found");
		}
	}
}
