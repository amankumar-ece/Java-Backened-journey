package com.kodewala.collections7;

import java.util.HashSet;
import java.util.Set;

class ProductDuplicate {
		
		int productId;
		String productName;
		
		public ProductDuplicate(int productId, String productName) {
			super();
			this.productId = productId;
			this.productName = productName;
			
			System.out.println("Constructor Called....");
		}
}
class Driver2
{
	public static void main(String[] args) {
		
		ProductDuplicate p1 = new ProductDuplicate(101, "Laptop");
		ProductDuplicate p2 = new ProductDuplicate(101, "Dell Laptop");
		ProductDuplicate p3 = new ProductDuplicate(102, "Mobile");
		ProductDuplicate p4 = new ProductDuplicate(103, "Keyboard");
		ProductDuplicate p5 = new ProductDuplicate(102, "Samsung");
		
		Set<ProductDuplicate> products = new HashSet<ProductDuplicate>();
		
	}
}
	



	


