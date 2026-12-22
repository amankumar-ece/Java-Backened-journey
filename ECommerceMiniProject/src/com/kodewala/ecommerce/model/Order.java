
package com.kodewala.ecommerce.model;

import java.util.Date;
import java.util.List;

public class Order {

    private final int orderId;
    private Customer customer;
    private List<CartItem> items;
    private Date orderDate;
    private double totalAmount;
    private String orderStatus;

    public Order(int orderId, Customer customer,
                 List<CartItem> items, Date orderDate,
                 double totalAmount, String orderStatus) {

        this.orderId = orderId;
        this.customer = customer;
        this.items = items;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
        this.orderStatus = orderStatus;
    }

    public int getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<CartItem> getItems() {
        return items;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }
}

