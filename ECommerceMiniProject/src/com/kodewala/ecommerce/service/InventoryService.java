package com.kodewala.ecommerce.service;

import java.util.HashMap;
import java.util.Map;

import com.kodewala.ecommerce.model.Product;

public class InventoryService {
	
	private Map<Integer ,Product> inventory = new HashMap<Integer , Product>();
	
	public void addInventory(Product product) {
		
		int productId = product.getProductId();
		
		// Check whether the product ID already exists.
		if(inventory.containsKey(productId)) {
			System.out.println("Product already exists in inventory");
		}
		// Otherwise, insert the product.
		else {
			inventory.put(productId, product);
			System.out.println("Product added to Inventory Successfully");
		}
}
		public Product getProductById(int productId) {
			
			if(inventory.containsKey(productId)) {
			
				return inventory.get(productId);
				
			}
			else {
				return null;
			}
		}
		public void displayInventory() {
			
			if(inventory.isEmpty()) {
				System.out.println("Inventory is Empty ");
				return;
				
			}
		
		
		for (Product  product : inventory.values()) {
			
			System.out.println("Product ID:"+ product.getProductId());
			System.out.println("Product Name: "+ product.getProductName());
			System.out.println("Category: "+ product.getCategory());
			System.out.println("Price: "+ product.getPrice());
			System.out.println("Quantity: "+ product.getQuantity());
			System.out.println("Brand:"+ product.getBrand());
			
			System.out.println("......................");
		}
			
}
		public void updateStock(int productId , int quantity) {
			
			
			if(quantity <= 0) {
				System.out.println("Quantity must be greater than zero");
				return;
			}
			
			Product product = inventory.get(productId);
			
			if (product == null) {
				System.out.println("Product Not found in Inventory ");
				return;
				
			}
			
	     // Check whether sufficient stock is available

			if(product.getQuantity() < quantity) {
				System.out.println("Insufficient Stock");
				return;
				
		}
			//Deduct requested quantity
			product.setQuantity(product.getQuantity() - quantity);
			
			System.out.println("Stock updated sucessfully");
		}
		
}


