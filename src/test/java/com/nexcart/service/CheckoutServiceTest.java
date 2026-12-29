package com.nexcart.service;

import com.nexcart.model.Cart;
import com.nexcart.model.Order;
import com.nexcart.repository.inmemory.InMemoryIdempotencyRepository;
import com.nexcart.repository.inmemory.InMemoryOrderRepository;
import com.nexcart.repository.inmemory.InMemoryPaymentRepository;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CheckoutServiceTest {
    
    @Test
    void duplicateCheckoutShouldReturnExistingOrder(){

        InMemoryOrderRepository orderRepository = new InMemoryOrderRepository();
        InMemoryPaymentRepository paymentRepository = new InMemoryPaymentRepository();
        InMemoryIdempotencyRepository idempotencyRepository = new InMemoryIdempotencyRepository();

        PricingCalculator pricingCalculator = new PricingCalculator();
        PaymentService paymentService = new PaymentService(paymentRepository);
        CheckoutService checkoutService = new CheckoutService(orderRepository,pricingCalculator,paymentService,idempotencyRepository);

        Cart cart = new Cart("cart1");

        Order firstOrder = checkoutService.checkout("key123","order1","payment1","user1",cart);

        Order secondOrder = checkoutService.checkout("key123","order2","payment2","user1",cart);


        assertEquals(firstOrder.getOrderId(), secondOrder.getOrderId());

        assertEquals(1, orderRepository.getOrders().size());
    }

}
