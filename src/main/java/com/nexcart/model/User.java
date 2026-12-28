package com.nexcart.model;

import java.util.List;
import java.util.ArrayList;

public class User {
    private String userId;
    private String name;
    private String email;
    private String mobileNumber;
    private String address;
    private Cart cart;
    private List<Order> orders;

    public User(String userId, String name, String email, String cartId){
        this.userId=userId;
        this.name=name;
        this.email=email;
        this.cart=new Cart(cartId);                                           //using dependency injection
        this.orders=new ArrayList<>();
    }

    public String getUserId(){
        return userId;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name=name;
    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        this.email=email;
    }

    public String getMobileNumber(){
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber){
        this.mobileNumber=mobileNumber;
    }

    public String getAddress(){
        return address;
    }

    public void setAddress(String address){
        this.address=address;
    }

    public Cart getCart(){
        return cart;
    }

    public List<Order> getOrders(){
        return orders;
    }

    public void addOrder(Order order){
        orders.add(order);
    }
}
