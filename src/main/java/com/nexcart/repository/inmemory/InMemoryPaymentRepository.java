package com.nexcart.repository.inmemory;

import com.nexcart.model.Payment;
import com.nexcart.repository.PaymentRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class InMemoryPaymentRepository implements PaymentRepository{

    private List<Payment> payments;

    public InMemoryPaymentRepository(){
        this.payments=new ArrayList<>();;
    }

    @Override
    public void save(Payment payment){
        payments.add(payment);
    }

    @Override
    public Payment findById(String paymentId){
        for(Payment payment:payments){
            if(payment.getPaymentId().equals(paymentId))
                return payment;
        }

        return null;
    }

    @Override
    public void delete(String paymentId){
        Iterator<Payment> iterator=payments.iterator();

        while(iterator.hasNext()){
            Payment payment=iterator.next();
            if(payment.getPaymentId().equals(paymentId)){
                iterator.remove();
                break;
            }
        }
    }
    
}
