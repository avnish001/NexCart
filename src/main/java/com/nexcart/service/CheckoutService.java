package com.nexcart.service;

import com.nexcart.model.Cart;
import com.nexcart.model.Order;
import com.nexcart.model.Payment;
import com.nexcart.repository.OrderRepository;

public class CheckoutService {

    private OrderRepository orderRepository;
    private PricingCalculator pricingCalculator;
    private PaymentService paymentService;

    public CheckoutService(OrderRepository orderRepository,PricingCalculator pricingCalculator,PaymentService paymentService){
        this.orderRepository=orderRepository;
        this.pricingCalculator=pricingCalculator;
        this.paymentService=paymentService;
    }

    public Order checkout(String orderId,String paymentId,String userId,Cart cart){
        int total=pricingCalculator.calculateTotal(cart);               //calculate Total Amount

        Order order=new Order(orderId,userId,cart.getItems(),total);    //Create Order
        orderRepository.save(order);                                    //Save the Order

        Payment payment=new Payment(paymentId, orderId, total);         //Create a Payment
        paymentService.processPayment(payment);                         //Process the Payment

        return order;                                                   //return the created Order
    }

    public Order getOrder(String orderId){
        return orderRepository.findById(orderId);
    }
    
}
