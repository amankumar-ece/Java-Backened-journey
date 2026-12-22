
package com.kodewala.ecommerce.service;

import com.kodewala.ecommerce.model.CartItem;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.model.Order;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.repository.OrderRepository;
import com.kodewala.ecommerce.exception.InsufficientStockException;
import java.util.List;
import java.util.Date;

public class OrderService {

    private OrderRepository orderRepository = new OrderRepository();

    private CustomerService customerService;
    private CartService cartService;
    private InventoryService inventoryService;

    public OrderService(CustomerService customerService,
                        CartService cartService,
                        InventoryService inventoryService) {

        this.customerService = customerService;
        this.cartService = cartService;
        this.inventoryService = inventoryService;
    }

    public void placeOrder(int customerId, int orderId)
            throws InsufficientStockException {
    	
        Customer customer = customerService.getCustomerById(customerId);

        if (customer == null) {
            System.out.println("Customer not found");
            return;
        }

        if (orderRepository.existsById(orderId)) {
            System.out.println("Order ID already exists");
            return;
        }

        List<CartItem> cartItems = cartService.getCartItems(customerId);

        if (cartItems.isEmpty()) {
            System.out.println("Cart is empty. Cannot place order");
            return;
        }

        // Validate inventory for all cart items
        for (CartItem item : cartItems) {

            int productId = item.getProduct().getProductId();
            int requestedQuantity = item.getQuantity();

            Product inventoryProduct =
                    inventoryService.getProductById(productId);

            if (inventoryProduct == null) {
                System.out.println("Product not found in inventory");
                return;
            }

            if (requestedQuantity > inventoryProduct.getQuantity()) {
                throw new InsufficientStockException(
                        "Insufficient stock for: "
                        + inventoryProduct.getProductName()
                );
            }
        }

        // Deduct inventory after successful validation
        for (CartItem item : cartItems) {

            int productId = item.getProduct().getProductId();
            int quantity = item.getQuantity();

            inventoryService.updateStock(productId, quantity);
        }

        System.out.println("Inventory stock deducted successfully");

        // Calculate total order amount
        double totalAmount = 0.0;

        for (CartItem item : cartItems) {
            totalAmount = totalAmount + item.getSubTotal();
        }

        System.out.println("Order Total Amount: " + totalAmount);

        // Create Order object
        Order order = new Order(
                orderId,
                customer,
                cartItems,
                new Date(),
                totalAmount,
                "PLACED"
        );

        // Save order using repository
        orderRepository.save(order);

        // Clear customer's cart after successful order
        cartService.clearCart(customerId);

        System.out.println("Order placed successfully");
    }

    // Find order using Order ID
    public Order getOrderById(int orderId) {
        return orderRepository.findById(orderId);
    }

    // Display order history for a customer
    public void viewOrderHistory(int customerId) {

        boolean orderFound = false;

        for (Order order : orderRepository.findAll()) {

            if (order.getCustomer().getCustomerId() == customerId) {

                System.out.println("Order ID: " + order.getOrderId());

                System.out.println("Customer Name: "
                        + order.getCustomer().getCustomerName());

                System.out.println("Order Date: " + order.getOrderDate());

                System.out.println("Total Amount: " + order.getTotalAmount());

                System.out.println("Order Status: " + order.getOrderStatus());

                System.out.println("--------------------------");

                orderFound = true;
            }
        }

        if (!orderFound) {
            System.out.println("No order history found");
      }
    }
}
