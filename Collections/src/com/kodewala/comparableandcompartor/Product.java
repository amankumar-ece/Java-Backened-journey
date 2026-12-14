package com.kodewala.comparableandcompartor;

import java.util.Set;
import java.util.TreeSet;

public class Product implements Comparable<Product>{
	
	int productId;
	String productName;
	int price;
	public Product(int productId, String productName, int price) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.price = price;
	}
	

	@Override
	public int compareTo(Product p) {
		
		int result  = Integer.compare(this.price, p.price);
		
		if (result == 0) {
			return Integer.compare(this.productId, p.productId);
		}
		return result;
	}
	
}

class Driver
{
	public static void main(String[] args) {
		
	
		Product p1 = new Product(101, "Laptop" ,55500);
		Product p2 = new Product(102, "Mouse" , 5000);
		Product p3 = new Product(103, "KeyBoard", 1500);
	
		Set<Product> products = new TreeSet<Product>();
		
		products.add(p1);
		products.add(p2);
		products.add(p3);
		
		for (Product p : products)
		{
			System.out.println(p);
		}
		
	}
}
