package com.nexcart.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CartTest {

    @Test
    void duplicateProductShouldMergeQuantity() {

        Cart cart = new Cart("cart1");

        CartItem item1 = new CartItem("p1", "Phone", 1000, 2);
        cart.addItem(item1);

        CartItem item2 = new CartItem("p1", "Phone", 1000, 3);
        cart.addItem(item2);

        assertEquals(1, cart.getItems().size());

        assertEquals(5, cart.getItems().get(0).getQuantity());
    }

}
