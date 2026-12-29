package com.nexcart.repository;

import com.nexcart.model.Payment;

public interface PaymentRepository {

    void save(Payment payment);

    Payment findById(String paymentId);

    void delete(String paymentId);
    
}
