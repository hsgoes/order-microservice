package com.itau.order.microservice.application.domain.usecase.input;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CancelPaymentInputTest {

    @Test
    void shouldCreateCancelPaymentInputWithValidValues() {
        String orderId = "12345";
        String status = "CANCELED";

        CancelPaymentInput input = new CancelPaymentInput(orderId, status);

        assertEquals(orderId, input.getOrderId());
        assertEquals(status, input.getStatus());
    }
}