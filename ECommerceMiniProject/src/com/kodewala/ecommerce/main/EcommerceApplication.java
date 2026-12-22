
package com.kodewala.ecommerce.main;

import java.util.List;
import java.util.Scanner;

import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.model.Product;

import com.kodewala.ecommerce.service.CustomerService;
import com.kodewala.ecommerce.service.ProductService;
import com.kodewala.ecommerce.service.InventoryService;
import com.kodewala.ecommerce.service.CartService;
import com.kodewala.ecommerce.service.OrderService;

import com.kodewala.ecommerce.exception.InsufficientStockException;

public class EcommerceApplication {
	

	public static void main(String[] args) {

		System.out.println("Welcome to E-Commerce Management System");
		
		// ---------------- Service Initialization ----------------

		CustomerService customerService = new CustomerService();
		ProductService productService = new ProductService();
		InventoryService inventoryService = new InventoryService();

		CartService cartService = new CartService(inventoryService);

		OrderService orderService = new OrderService(customerService, cartService, inventoryService);

		Scanner scanner = new Scanner(System.in);

		// ---------------- Sample Customer Data ----------------

		Customer customer1 = new Customer(101, "Aman", "aman@gmail.com", "9876543210", "Bangalore");

		Customer customer2 = new Customer(102, "Rahul", "rahul@gmail.com", "9123456780", "Bhubaneswar");

		customerService.registerCustomer(customer1);
		customerService.registerCustomer(customer2);

		// ---------------- Sample Product Data ----------------

		Product product1 = new Product(101, "Laptop", "Electronics", 55000.0, 10, "HP");

		Product product2 = new Product(102, "Mobile", "Electronics", 25000.0, 15, "Samsung");

		Product product3 = new Product(103, "Battery", "Electronics", 30000.0, 5, "Luminous");

		productService.addProduct(product1);
		productService.addProduct(product2);
		productService.addProduct(product3);

		inventoryService.addInventory(product1);
		inventoryService.addInventory(product2);
		inventoryService.addInventory(product3);

		// ---------------- Main Menu ----------------

		int choice;

		while (true) {

			System.out.println("\n===== E-COMMERCE SYSTEM =====");
			System.out.println("1. Admin");
			System.out.println("2. Customer");
			System.out.println("3. Exit");

			System.out.print("Enter your choice: ");

			choice = scanner.nextInt();

			switch (choice) {

			// ---------------- Admin Menu ----------------

			case 1:

				int adminChoice;

				while (true) {

					System.out.println("\n===== ADMIN MENU =====");
					System.out.println("1. Add Product");
					System.out.println("2. View All Products");
					System.out.println("3. Update Product Price");
					System.out.println("4. Delete Product");
					System.out.println("5. View Inventory");
					System.out.println("6. Back to Main Menu");

					System.out.print("Enter your choice: ");

					adminChoice = scanner.nextInt();

					switch (adminChoice) {

					case 1:

						System.out.print("Enter Product ID: ");
						int productId = scanner.nextInt();

						scanner.nextLine();

						System.out.print("Enter Product Name: ");
						String productName = scanner.nextLine();

						System.out.print("Enter Category: ");
						String category = scanner.nextLine();

						System.out.print("Enter Price: ");
						double price = scanner.nextDouble();

						if (price <= 0) {
							System.out.println("Invalid Price. Price must be greater than zero.");
							break;
						}

						System.out.print("Enter Quantity: ");
						int quantity = scanner.nextInt();

						if (quantity <= 0) {
							System.out.println("Invalid Quantity. Quantity must be greater than zero.");
							break;
						}

						scanner.nextLine();

						System.out.print("Enter Brand: ");
						String brand = scanner.nextLine();

						Product product = new Product(productId, productName, category, price, quantity, brand);

						productService.addProduct(product);
						inventoryService.addInventory(product);

						break;

					case 2:

						productService.getAllProducts();

						break;

					case 3:

						System.out.print("Enter Product ID: ");
						int updateId = scanner.nextInt();

						System.out.print("Enter New Price: ");
						double newPrice = scanner.nextDouble();

						productService.updateProduct(updateId, newPrice);

						break;

					case 4:

						System.out.print("Enter Product ID: ");
						int deleteId = scanner.nextInt();

						productService.deleteProduct(deleteId);

						break;

					case 5:

						inventoryService.displayInventory();

						break;

					case 6:

						System.out.println("Returning to Main Menu");
						break;

					default:

						System.out.println("Invalid Admin Choice");

					}

					if (adminChoice == 6) {
						break;
					}
				}

				break;
				// ---------------- Customer Menu ----------------

			case 2:

			    System.out.print("Enter your Customer ID: ");
			    int customerId = scanner.nextInt();

			    Customer customer = customerService.getCustomerById(customerId);

			    if (customer == null) {
			        System.out.println("Customer not found.");
			        break;
			    }

			    System.out.println("Welcome, " + customer.getCustomerName());

			    int customerChoice;

			    while (true) {

			        System.out.println("\n===== CUSTOMER MENU =====");
			        System.out.println("1. View All Products");
			        System.out.println("2. Search Product");
			        System.out.println("3. Add Product to Cart");
			        System.out.println("4. View Cart");
			        System.out.println("5. Remove Product from Cart");
			        System.out.println("6. Place Order");
			        System.out.println("7. View Order History");
			        System.out.println("8. Back to Main Menu");

			        System.out.print("Enter your choice: ");
			        customerChoice = scanner.nextInt();

			        switch (customerChoice) {

			        case 1:
			            productService.getAllProducts();
			            break;

			        case 2:
			            // Search subMenu goes here
			        	
			        	System.out.println("======SEARCH PRODUCT=======");
			        	System.out.println("1. Search by Product ID");
			        	System.out.println("2. Search by Category");
			        	System.out.println("3. Search by Brand");
			        	System.out.println("4. Search by Product Name");
			        	System.out.println("5. Back to customer menu ");
			        	
			        	System.out.print("Enter your choice: ");
			        	int searchChoice = scanner.nextInt();
			        	
			        	
			        	switch (searchChoice) {
			        	
			        	case 1: 
			        		// Search By Product ID
			        		
			        		System.out.println("Enter Product ID: ");
			        		int searchId = scanner.nextInt();
			        		
			        		Product searchedProduct = productService.getProductById(searchId);
			        		
			        		if(searchedProduct == null) {
			        			System.out.println("Product not found ");
			        			
			        		}
			        		else {
			        			System.out.println("Product ID:"+ searchedProduct.getProductId());
			        			System.out.println("Product Name:"+ searchedProduct.getProductName());
			        			System.out.println("Category: "+ searchedProduct.getCategory());
			        			System.out.println("Price:"+ searchedProduct.getPrice());
			        			
			        		}
			        		break;
			        		
			        	case 2:
			        		// Search by Category
			        		System.out.println("Enter Product Category: ");
			        		scanner.nextLine();
			        		String searchCategory = scanner.nextLine();
			        		
			        		List<Product> matchingProducts = productService.searchProductByCategory(searchCategory);
			        		
			        		if (matchingProducts.isEmpty()) {
			        			System.out.println("No Products found in this category."); 
			        		}
			        		else
			        		{
			        			System.out.println("Products found!");
			        			for(Product p : matchingProducts) {
			        				System.out.println("ProductId: "+ p.getProductId());
			        				System.out.println("Product Name: " + p.getProductName());
			        				System.out.println("Category: " + p.getCategory());
			        				System.out.println("Price: "+ p.getPrice());
			        				System.out.println("Brand: "+ p.getBrand());
			        				System.out.println("----------------------");
			        			}
			        		}
			        		break;
			        		
			        		
			        	case 3:
			        		
			        		System.out.println("Enter product Brand");
			        		scanner.nextLine();
			        		
			        		String searchBrand = scanner.nextLine();
			        		
			        		List<Product> brandProducts = productService.searchProductByBrand(searchBrand);
			        		
			        		if(brandProducts.isEmpty()) {
			        			System.out.println("No Products Found for This Brand.");
			        		}
			        		else {
			        			System.out.println("Products Found!");
			        			
			        			for (Product p : brandProducts) {
			        				System.out.println("Product ID:"+ p.getProductId());
			        				System.out.println("Product Name:"+ p.getProductName());
			        				System.out.println("Category:"+p.getCategory());
			        				System.out.println("Price:"+ p.getPrice());
			        				System.out.println("Brand:"+ p.getBrand());
			        				System.out.println(".....................");
			        			}
			        		}
			        	
			        		break;
			        		
			        	default :
			        		System.out.println("Invalid Search Choice.");
			        	
			        	}
			        	break;
			    

			        case 4:
			        	System.out.println("Enter Product Name");
			        	scanner.nextLine();
			        	
			        	String searchName = scanner.nextLine();
			        	
			        	List<Product> productName = productService.searchProductByName(searchName);
			        	
			        	if(productName.isEmpty()) {
			        		
			        		System.out.println("Product name Not Found");
			        	}
			        	else{
			        		System.out.println("Product Name Found!");
			        		
			        		for(Product n : productName) {
			        			System.out.println("Product ID:"+ n.getProductId());
			        			System.out.println("Product Name:"+ n.getProductName());
			        			System.out.println("Category:"+ n.getCategory());
			        			System.out.println("price:"+n.getPrice());
			        			System.out.println("Brand:"+ n.getBrand());
			        			System.out.println("......................");
			        			
			        		}
			        	}
			            
			            break;

			        case 5:
			        	System.out.println("Returning to Customer Menu");
			            break;

			        case 6:
			            // Place order
			            break;

			        case 7:
			            // View order history
			            break;

			        case 8:
			            System.out.println("Returning to Main Menu");
			            break;

			        default:
			            System.out.println("Invalid Customer Choice.");
			    } 

			        if (customerChoice == 8) {
			            break;
			        }
			    }

			    break;

			// ---------------- Exit ----------------

			
		
			case 3:

				System.out.println("Thank you for using our application");

				scanner.close();

				return;

			default:

				System.out.println("Invalid choice. Try again.");

			}
		}
	}
}
