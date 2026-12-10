package com.kodewala.collections11;

public class Product1 implements Comparable<Product1>{

	String productName;
	String productType;
	
	public Product1(String productName, String productType) {
		super();
		this.productName = productName;
		this.productType = productType;
	}

	@Override
	public int compareTo(Product1 o) {
		
		return this.productName.compareTo(o.productName);
	}

}
