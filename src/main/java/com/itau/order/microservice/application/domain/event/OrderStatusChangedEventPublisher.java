package com.itau.order.microservice.application.domain.event;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class OrderStatusChangedEventPublisher {
    private final ApplicationEventPublisher applicationEventPublisher;

    public OrderStatusChangedEventPublisher(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }

    public void publish(OrderStatusChangedEvent event) {
        applicationEventPublisher.publishEvent(event);
    }
}
