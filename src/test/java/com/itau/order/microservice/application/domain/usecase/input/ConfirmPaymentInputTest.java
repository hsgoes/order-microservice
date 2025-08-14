package com.itau.order.microservice.application.domain.usecase.input;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConfirmPaymentInputTest {

    @Test
    void shouldCreateConfirmPaymentInputWithValidValues() {
        String orderId = "12345";
        String status = "APPROVED";

        ConfirmPaymentInput input = new ConfirmPaymentInput(orderId, status);

        assertEquals(orderId, input.getOrderId());
        assertEquals(status, input.getStatus());
    }
}