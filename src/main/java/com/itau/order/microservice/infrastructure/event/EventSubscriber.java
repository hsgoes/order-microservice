package com.itau.order.microservice.infrastructure.event;

public interface EventSubscriber<T> {
    void receive(T message);
}
