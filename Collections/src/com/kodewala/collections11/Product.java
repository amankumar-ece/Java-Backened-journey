package com.kodewala.collections11;

public class Product implements Comparable<Product>
{
// product's Object are not comparable
	
	String productName;
	String productType;
	public Product(String productName, String productType) {
		super();
		this.productName = productName;
		this.productType = productType;
	}
	
	@Override
	public int compareTo(Product p) {
		
		System.out.println("Comparing(new) : "+ this.productName + " ,against(Existing)" + p.productName);
		System.out.println("result is : "+ this.productName.compareTo(p.productName ));
		return this.productName.compareTo(p.productName);
	}
}
