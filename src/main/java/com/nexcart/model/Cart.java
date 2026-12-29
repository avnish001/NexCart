package com.nexcart.model;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class Cart{

    private String cartId;
    private List<CartItem> items;

    public Cart(String cartId){
        this.cartId=cartId;
        this.items=new ArrayList<>();
    }

    public String getCartId(){
        return cartId;
    }

    public List<CartItem> getItems(){
        return Collections.unmodifiableList(items);
    }

    public void addItem(CartItem item){
        for(CartItem cartItem:items){
            if(cartItem.getProductId().equals(item.getProductId())){
                cartItem.updateQuantity(cartItem.getQuantity()+item.getQuantity());
                return;
            }
        }

        items.add(item);
    }

    public void removeItem(String productId){
        Iterator<CartItem> iterator = items.iterator();

        while(iterator.hasNext()){
            CartItem item = iterator.next();
            if(item.getProductId().equals(productId)){
                iterator.remove();
                break;
            }
        }
    }

    public void updateQuantity(String productId, int quantity){
        for(CartItem item:items){
            if(item.getProductId().equals(productId)){
                item.updateQuantity(quantity);
                break;
            }
        }
    }
}