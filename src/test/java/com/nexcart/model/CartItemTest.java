package com.nexcart.model;

import org.junit.jupiter.api.Test;

import com.nexcart.exception.InvalidQuantityException;

import static org.junit.jupiter.api.Assertions.*;

public class CartItemTest {

    @Test
    void decreaseQuantityShouldReduceQuantity() {

        CartItem item = new CartItem("1", "Phone", 1000, 3);

        item.decreaseQuantity();

        assertEquals(2, item.getQuantity());
    }

    @Test
    void decreaseQuantityShouldThrowExceptionWhenQuantityIsOne() {

        CartItem item = new CartItem("1", "Phone", 1000, 1);

        assertThrows(
            InvalidQuantityException.class,
            () -> item.decreaseQuantity()
        );
    }

    @Test
    void updateQuantityShouldThrowExceptionForInvalidQuantity(){

        CartItem item = new CartItem("1", "Phone", 1000, 2);

        assertThrows(
            InvalidQuantityException.class, 
            () -> item.updateQuantity(0)
        );
    }

    @Test
    void constructorShouldRejectInvalidQuantity(){

        assertThrows(
            InvalidQuantityException.class,
            () -> new CartItem("1","Phone",1000,0)
        );
    }

    

}