
package com.kodewala.ecommerce.service;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

import com.kodewala.ecommerce.model.CartItem;
import com.kodewala.ecommerce.model.Product;

public class CartService {

    private Map<Integer, Map<Integer, CartItem>> carts =
            new HashMap<Integer, Map<Integer, CartItem>>();

    private InventoryService inventoryService;

    // Constructor
    public CartService(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    // Add product to cart
    public void addToCart(int customerId, Product product, int quantity) {

        int productId = product.getProductId();

        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero");
            return;
        }

        // Retrieve product from inventory
        Product inventoryProduct = inventoryService.getProductById(productId);

        if (inventoryProduct == null) {
            System.out.println("Product not available in inventory");
            return;
        }

        // Retrieve customer's cart
        Map<Integer, CartItem> customerCart = carts.get(customerId);

        if (customerCart == null) {
            customerCart = new HashMap<Integer, CartItem>();
            carts.put(customerId, customerCart);
        }

        // Check whether product already exists in cart
        if (customerCart.containsKey(productId)) {

            CartItem existingItem = customerCart.get(productId);

            int totalQuantity = existingItem.getQuantity() + quantity;

            if (totalQuantity > inventoryProduct.getQuantity()) {
                System.out.println("Insufficient stock available");
                return;
            }

            existingItem.setQuantity(totalQuantity);

        } else {

            if (quantity > inventoryProduct.getQuantity()) {
                System.out.println("Insufficient stock available");
                return;
            }

            CartItem newItem = new CartItem(inventoryProduct, quantity);
            customerCart.put(productId, newItem);
        }

        System.out.println("Product added to cart successfully");
    }

    // Display customer's cart
    public void viewCart(int customerId) {

        Map<Integer, CartItem> customerCart = carts.get(customerId);

        if (customerCart == null || customerCart.isEmpty()) {
            System.out.println("Cart is Empty");
            return;
        }

        for (CartItem item : customerCart.values()) {
            System.out.println("Product Name: " + item.getProduct().getProductName());
            System.out.println("Quantity: " + item.getQuantity());
            System.out.println("Price: " + item.getProduct().getPrice());
            System.out.println("SubTotal: " + item.getSubTotal());
            System.out.println(".....................");
        }
    }

    // Calculate total cart amount
    public double calculateCartTotal(int customerId) {

        Map<Integer, CartItem> customerCart = carts.get(customerId);

        if (customerCart == null || customerCart.isEmpty()) {
            return 0.0;
        }

        double total = 0.0;

        for (CartItem item : customerCart.values()) {
            total = total + item.getSubTotal();
        }

        return total;
    }

    // Remove product from cart
    public void removeFromCart(int customerId, int productId) {

        Map<Integer, CartItem> customerCart = carts.get(customerId);

        if (customerCart == null || customerCart.isEmpty()) {
            System.out.println("Cart is Empty");
            return;
        }

        if (customerCart.containsKey(productId)) {
            customerCart.remove(productId);
            System.out.println("Product removed from cart successfully");
        } else {
            System.out.println("Product Not Found in cart");
        }
    }
 // Retrieve cart items for order processing
    public List<CartItem> getCartItems(int customerId) {

        List<CartItem> items = new ArrayList<CartItem>();

        Map<Integer, CartItem> customerCart = carts.get(customerId);

        if (customerCart == null || customerCart.isEmpty()) {
            return items;
        }

        for (CartItem item : customerCart.values()) {

            CartItem cartItem = new CartItem(
                    item.getProduct(),
                    item.getQuantity()
            );

            items.add(cartItem);
        }

        return items;
    }
 // Clear customer's cart after successful order
    
    public void clearCart(int customerId) {

        carts.remove(customerId);

        System.out.println("Cart cleared successfully");
    }
}
