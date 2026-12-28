package com.nexcart.repository;

import com.nexcart.model.Order;

public interface OrderRepository {
    
    void save(Order order);

    Order findById(String orderId);

    void delete(String orderId);
}
