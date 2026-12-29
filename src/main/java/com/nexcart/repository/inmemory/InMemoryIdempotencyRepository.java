package com.nexcart.repository.inmemory;

import java.util.HashMap;
import java.util.Map;

import com.nexcart.model.Order;
import com.nexcart.repository.IdempotencyRepository;

public class InMemoryIdempotencyRepository implements IdempotencyRepository {
    
    private Map<String,Order> map;

    public InMemoryIdempotencyRepository(){
        map=new HashMap<>();
    }

    @Override
    public void save(String idempotencyKey, Order order){
        if(!map.containsKey(idempotencyKey)){
            map.put(idempotencyKey,order);
        }
    }

    @Override
    public Order findByKey(String idempotencyKey){
        return map.get(idempotencyKey);
    }

}
