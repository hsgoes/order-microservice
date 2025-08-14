package com.itau.order.microservice.application.domain.usecase.input;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class CancelOrderInput {
    private String orderId;
    private String status;
}