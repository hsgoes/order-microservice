package com.itau.order.microservice.application.domain.usecase.input;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CancelSubscriptionInputTest {

    @Test
    void shouldCreateCancelSubscriptionInputWithValidValues() {
        String orderId = "12345";
        String status = "CANCELED";

        CancelSubscriptionInput input = new CancelSubscriptionInput(orderId, status);

        assertEquals(orderId, input.getOrderId());
        assertEquals(status, input.getStatus());
    }
}