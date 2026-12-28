package com.nexcart.model;

public class CartItem{
    private String productId; 
    private String productName;
    private int price;
    private int quantity;

    public CartItem(String productId, String productName, int price, int quantity){
        this.productId=productId;
        this.productName=productName;
        this.price=price;
        this.quantity=quantity;
    }

    public String getProductId(){
        return productId;
    }

    public String getProductName(){
        return productName;
    }

    public int getPrice(){
        return price;
    }

    public int getQuantity(){
        return quantity;
    }

    public void increaseQuantity(){
        quantity++;
    }

    public void decreaseQuantity(){
        if(quantity>1)
            quantity--;
    }

    public void updateQuantity(int quantity){
        if(quantity>=1)
            this.quantity=quantity;
    }

    public int getTotalPrice(){
        return price*quantity;
    }
}