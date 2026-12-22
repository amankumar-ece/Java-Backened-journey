package com.kodewala.ecommerce.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kodewala.ecommerce.model.Product;

public class ProductService {
	
    private Map<Integer, Product> products = new HashMap<Integer, Product>();

	
	public List<Product> searchProductByName(String productName) {
		
		ArrayList<Product> matchingProducts = new ArrayList<Product>();
		
		for(Product p : products.values()) {
			
			if(p.getProductName().equalsIgnoreCase(productName)) {
				
				matchingProducts.add(p);
			}
		}
		return matchingProducts;
	}

 //   private Map<Integer, Product> products = new HashMap<Integer, Product>();
    
    // Search products based on the category provided by the User
    
   public  List<Product> searchProductByCategory(String category){
	   
	   // Create an ArrayList to store products matching the given category
	   List<Product>matchingProducts = new ArrayList<Product>();
	   
	   // Iterate through all Product objects stored in the HashMap
	   for(Product p : products.values()) {
		   
		   // Compare the product Category with the user-provided Category
	       // equalsIgnoreCase() ignores uppercase and lowercase differences

		   if(p.getCategory().equalsIgnoreCase(category)) {
			   
			  matchingProducts.add(p);
			  
		   }
		 }
	   return matchingProducts;
	   
   }
    
   public List<Product> searchProductByBrand(String brand) {
	   
	   List<Product> matchingProducts = new ArrayList<Product>();
	   
	   for(Product p : products.values()) {
		   
		   if(p.getBrand().equalsIgnoreCase(brand)) {
			   matchingProducts.add(p);
			   
		   }
	   }
	   return matchingProducts;
   }

    
    public void addProduct(Product product) {

        int id = product.getProductId();

        if (products.containsKey(id)) 
        {
        	
            System.out.println("Product ID already exists");
            
        } else 
        {
            products.put(id, product);
            
            System.out.println("Product added successfully");
        }
        
        
    }
    
    public Product getProductById(int productId) {

        if (products.containsKey(productId)) {
            return products.get(productId);
        } 
        else 
        {
            return null;
        }
    }
    
    public void getAllProducts() {

        for (Product product : products.values()) {

            System.out.println("Product ID: " + product.getProductId());
            System.out.println("Product Name: " + product.getProductName());
            System.out.println("Category: " + product.getCategory());
            System.out.println("Price: " + product.getPrice());
            System.out.println("Quantity: " + product.getQuantity());
            System.out.println("Brand: " + product.getBrand());

            System.out.println(".............................");
        }
    }
    public void updateProduct(int productId, double newPrice) {

        if (products.containsKey(productId)) {

            Product product = products.get(productId);

            product.setPrice(newPrice);

            System.out.println("Product price updated successfully");

        } else {
            System.out.println("Product not found");
        }
    }
    public void deleteProduct(int productId) {

        if(products.containsKey(productId)) {
        	
        // Product product = products.get(productId);
        	
        	products.remove(productId);
        	
        	System.out.println(" Product removed Sucessfully");
        }
        else
        {
        	System.out.println("Product Not Found");
        }

    }
    
       
} 
    
