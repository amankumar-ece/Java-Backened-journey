package com.kodewala.ecommerce.repository;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.kodewala.ecommerce.model.Order;

public class OrderRepository {

    private Map<Integer, Order> orders =  new HashMap<Integer, Order>();

    public void save(Order order) {

    	int orderId = order.getOrderId();

    	orders.put(orderId, order);
    }
    public Order findById(int orderId) {
        return orders.get(orderId);
    }
    public Collection<Order> findAll() {
        return orders.values();
    }
    public boolean existsById(int orderId) {
        return orders.containsKey(orderId);
    } 
}
