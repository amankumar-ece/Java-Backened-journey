package com.kodewala.collections11;
/*
 *  Tree(Sorting) + Set(Uniqueness) =  TreeSet
 */
import java.util.Set;
import java.util.TreeSet;

public class Driver {
	public static void main(String[] args) {
		
		
		
		Product p1 = new Product("Iphone18" , "Electronic");
		Product p2 = new Product("Iphone18" , "Electronic");
		Product p3 = new Product("samsung" , "Electronic");
		Product p4 = new Product("Iphone18" , "Electronic");
		Product p5 = new Product("lg" , "Electronic");
		Product p6 = new Product("Zylo" , "Electronic");
		
		Set<Product> products = new TreeSet<Product>(); // TreeSet Will compare the Objects
		products.add(p1);
		products.add(p2);
		products.add(p3);
		products.add(p4);
		products.add(p5);
		products.add(p6);
		
	// 	System.out.println(products); // Print the products OR ?
		
		for(Product p : products) {
			
			System.out.println(p.productName + " "+ p.productType);
		}
	}

}
