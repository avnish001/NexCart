package com.nexcart.repository.inmemory;

import com.nexcart.model.Cart;
import com.nexcart.repository.CartRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class InMemoryCartRepository implements CartRepository{

    private List<Cart> carts;

    public InMemoryCartRepository(){
        this.carts=new ArrayList<>();;
    }

    @Override
    public void save(Cart cart){
        carts.add(cart);
    }

    @Override
    public Cart findById(String cartId){
        for(Cart cart:carts){
            if(cart.getCartId().equals(cartId))
                return cart;
        }

        return null;
    }

    @Override
    public void delete(String cartId){
        Iterator<Cart> iterator=carts.iterator();

        while(iterator.hasNext()){
            Cart cart=iterator.next();
            if(cart.getCartId().equals(cartId)){
                iterator.remove();
                break;
            }
        }
    }
    
}
