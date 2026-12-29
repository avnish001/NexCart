package com.nexcart.repository;

import com.nexcart.model.Cart;

public interface CartRepository {
    
    void save(Cart cart);

    Cart findById(String cartId);

    void delete(String cartId);
    
}
