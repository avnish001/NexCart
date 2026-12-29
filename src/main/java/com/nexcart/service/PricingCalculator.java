package com.nexcart.service;

import com.nexcart.model.Cart;
import com.nexcart.model.CartItem;

public class PricingCalculator {

    public int calculateTotal(Cart cart){
        int total=0;
        for(CartItem item:cart.getItems()){
            total+=item.getTotalPrice();
        }
        return total;
    }
    
}
