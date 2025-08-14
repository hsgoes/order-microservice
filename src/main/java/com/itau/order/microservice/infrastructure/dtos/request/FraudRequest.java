package com.itau.order.microservice.infrastructure.dtos.request;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class FraudRequest {
    private String orderId;
    private String customerId;
}
