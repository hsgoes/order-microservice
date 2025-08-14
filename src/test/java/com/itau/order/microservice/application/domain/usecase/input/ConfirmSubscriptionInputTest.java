package com.itau.order.microservice.application.domain.usecase.input;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConfirmSubscriptionInputTest {

    @Test
    void shouldCreateConfirmSubscriptionInputWithValidValues() {
        String orderId = "12345";
        String status = "APPROVED";

        ConfirmSubscriptionInput input = new ConfirmSubscriptionInput(orderId, status);

        assertEquals(orderId, input.getOrderId());
        assertEquals(status, input.getStatus());
    }
}