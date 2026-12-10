package com.kodewala.collections11;

import java.util.Set;
import java.util.TreeSet;

public class Driver1 {

	public static void main(String[] args) {
		
		Product1 p1 = new Product1("SAMSUNG" , "MOBILE");
		Product1 p2 = new Product1("APPLE" , "MOBILE");
		Product1 p3 = new Product1("DELL" , "LAPTOP");
		Product1 p4 = new Product1("SAMSUNG" , "MOBILE");
		Product1 p5 = new Product1("HP" , "LAPTOP");
		Product1 p6 = new Product1("LENOVO" , "LAPTOP");

		Set<Product1> products = new TreeSet<Product1>();
		products.add(p1);
		products.add(p2);
		products.add(p3);
		products.add(p5);
		products.add(p6);
		
	for(Product1 p : products)
	{
		System.out.println(p.productName + " " + p.productType);
	}
		System.out.println("Total products: " +products.size());
	}

}
