package com.nexcart.model;

import java.util.ArrayList;
import java.util.List;

import com.nexcart.enums.OrderStatus;

public class Order{
    
    private String orderId;
    private String userId;
    private List<CartItem> items;
    private int totalAmount;
    private OrderStatus status;

    public Order(String orderId, String userId, List<CartItem> items, int totalAmount){
        this.orderId=orderId;
        this.userId=userId;
        this.items=new ArrayList<>(items);;
        this.totalAmount=totalAmount;
        this.status=OrderStatus.CREATED;
    }

    public String getOrderId(){
        return orderId;
    }

    public String getUserId(){
        return userId;
    }

    public List<CartItem> getItems(){
        return items;
    }

    public int getTotalAmount(){
        return totalAmount;
    }

    public OrderStatus getStatus(){
        return status;
    }

    public void updateStatus(OrderStatus status){
        this.status=status;
    }
}