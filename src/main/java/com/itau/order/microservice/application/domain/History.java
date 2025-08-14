package com.itau.order.microservice.application.domain;

import com.itau.order.microservice.application.enums.OrderState;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
@Builder
public class History {
    private OrderState state;
    private LocalDateTime timestamp;

    public static History create(OrderState state, LocalDateTime timestamp) {
        return new History(state, timestamp);
    }

    public static History from(OrderState state, LocalDateTime timestamp) {
        return new History(state, timestamp);
    }
}
