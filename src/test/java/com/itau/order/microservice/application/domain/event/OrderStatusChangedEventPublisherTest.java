package com.itau.order.microservice.application.domain.event;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class OrderStatusChangedEventPublisherTest {

    @Mock
    private ApplicationEventPublisher applicationEventPublisher;

    @InjectMocks
    private OrderStatusChangedEventPublisher orderStatusChangedEventPublisher;


    @Test
    void shouldPublishOrderStatusChangedEvent() {
        OrderStatusChangedEvent event = mock(OrderStatusChangedEvent.class);

        orderStatusChangedEventPublisher.publish(event);

        verify(applicationEventPublisher).publishEvent(event);
    }
}