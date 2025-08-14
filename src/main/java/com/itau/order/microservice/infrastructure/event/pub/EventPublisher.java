package com.itau.order.microservice.infrastructure.event.pub;

public interface EventPublisher<T> {
    void send(T message);
}
