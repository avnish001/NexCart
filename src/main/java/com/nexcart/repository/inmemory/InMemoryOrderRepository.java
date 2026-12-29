package com.nexcart.repository.inmemory;

import com.nexcart.model.Order;
import com.nexcart.repository.OrderRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class InMemoryOrderRepository implements OrderRepository{

    private List<Order> orders;

    public InMemoryOrderRepository(){
        this.orders=new ArrayList<>();;
    }

        public List<Order> getOrders(){
        return orders;
    }

    @Override
    public void save(Order order){
        orders.add(order);
    }

    @Override
    public Order findById(String orderId){
        for(Order order:orders){
            if(order.getOrderId().equals(orderId))
                return order;
        }

        return null;
    }

    @Override
    public void delete(String orderId){
        Iterator<Order> iterator=orders.iterator();

        while(iterator.hasNext()){
            Order order=iterator.next();
            if(order.getOrderId().equals(orderId)){
                iterator.remove();
                break;
            }
        }
    }
    
}
