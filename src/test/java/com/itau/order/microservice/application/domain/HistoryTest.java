package com.itau.order.microservice.application.domain;

import com.itau.order.microservice.application.enums.OrderState;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HistoryTest {

    @Test
    void shouldCreateHistoryWithAllArgsAndAccessGetters() {
        OrderState state = OrderState.APPROVED;
        LocalDateTime timestamp = LocalDateTime.now();

        History history = new History(state, timestamp);

        assertEquals(state, history.getState());
        assertEquals(timestamp, history.getTimestamp());
    }

    @Test
    void shouldCreateHistoryUsingBuilder() {
        OrderState state = OrderState.PENDING;
        LocalDateTime timestamp = LocalDateTime.now();

        History history = History.builder()
                .state(state)
                .timestamp(timestamp)
                .build();

        assertEquals(state, history.getState());
        assertEquals(timestamp, history.getTimestamp());
    }

    @Test
    void shouldCreateHistoryUsingStaticCreateMethod() {
        OrderState state = OrderState.CANCELED;
        LocalDateTime timestamp = LocalDateTime.now();

        History history = History.create(state, timestamp);

        assertEquals(state, history.getState());
        assertEquals(timestamp, history.getTimestamp());
    }

    @Test
    void shouldCreateHistoryUsingStaticFromMethod() {
        OrderState state = OrderState.REJECTED;
        LocalDateTime timestamp = LocalDateTime.now();

        History history = History.from(state, timestamp);

        assertEquals(state, history.getState());
        assertEquals(timestamp, history.getTimestamp());
    }
}
