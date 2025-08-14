package com.itau.order.microservice.application.domain.usecase.input;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CancelOrderInputTest {

    @Test
    void shouldCreateCancelSubscriptionInputWithValidValues() {
        String orderId = "12345";
        String status = "CANCELED";

        CancelOrderInput input = new CancelOrderInput(orderId, status);

        assertEquals(orderId, input.getOrderId());
        assertEquals(status, input.getStatus());
    }
}