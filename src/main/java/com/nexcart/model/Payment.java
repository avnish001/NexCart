package com.nexcart.model;

import com.nexcart.enums.PaymentStatus;
import com.nexcart.exception.InvalidPaymentStateException;

public class Payment {
    private String paymentId;
    private String orderId;
    private int amount;
    private PaymentStatus status;
    
    public Payment(String paymentId, String orderId, int amount){
        if(amount < 0){
            throw new IllegalArgumentException("Payment amount cannot be negative");
        }

        this.paymentId=paymentId;
        this.orderId=orderId;
        this.amount=amount;
        status=PaymentStatus.INITIATED;
    }

    public String getPaymentId(){
        return paymentId;
    }

    public String getOrderId(){
        return orderId;
    }

    public int getAmount(){
        return amount;
    }

    public PaymentStatus getStatus(){
        return status;
    }

    public void updateStatus(PaymentStatus newStatus){

        if(this.status == PaymentStatus.SUCCESS || this.status == PaymentStatus.FAILED){
            throw new InvalidPaymentStateException("Payment is already completed");
        }
        this.status = newStatus;
    }
}
