package com.nexcart.repository;

import com.nexcart.model.Order;

public interface IdempotencyRepository {

    public void save(String idempotencyKey, Order order);

    public Order findByKey(String IdempotencyKey);
    
}
