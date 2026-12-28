package com.nexcart.model;

import com.nexcart.enums.PaymentStatus;

public class Payment {
    private String paymentId;
    private String orderId;
    private int amount;
    private PaymentStatus status;
    
    public Payment(String paymentId, String orderId, int amount){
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

    public int amount(){
        return amount;
    }

    public PaymentStatus getPaymentStatus(){
        return status;
    }

    public void updateStatus(PaymentStatus status){
        this.status=status;
    }
}
