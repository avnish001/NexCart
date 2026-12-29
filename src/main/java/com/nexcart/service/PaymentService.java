package com.nexcart.service;

import com.nexcart.enums.PaymentStatus;
import com.nexcart.model.Payment;
import com.nexcart.repository.PaymentRepository;

public class PaymentService {

    private PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository){
        this.paymentRepository=paymentRepository;
    }

    public Payment processPayment(Payment payment){
        payment.updateStatus(PaymentStatus.SUCCESS);  
        paymentRepository.save(payment);   
        return payment;  
    }

    public Payment getPayment(String paymentId){
        return paymentRepository.findById(paymentId);
    }
    
}
