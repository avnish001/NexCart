package com.nexcart.model;

import com.nexcart.enums.PaymentStatus;
import com.nexcart.exception.InvalidPaymentStateException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentTest {

    @Test
    void paymentShouldMoveFromInitiatedToSuccess(){

        Payment payment = new Payment("p1","o1",1000);

        payment.updateStatus(PaymentStatus.SUCCESS);

        assertEquals(PaymentStatus.SUCCESS, payment.getStatus());
    }

    @Test
    void paymentShouldNotMoveBackFromSuccess(){

        Payment payment = new Payment("p1","o1",1000);

        payment.updateStatus(PaymentStatus.SUCCESS);

        assertThrows(
            InvalidPaymentStateException.class,
            () -> payment.updateStatus(PaymentStatus.INITIATED)
        );
    }

    @Test
    void paymentShouldRejectNegativeAmount(){

        assertThrows(
            IllegalArgumentException.class,
            () -> new Payment("p1","o1",-100)
        );
    }
}