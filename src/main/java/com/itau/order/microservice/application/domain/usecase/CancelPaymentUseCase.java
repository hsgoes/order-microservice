package com.itau.order.microservice.application.domain.usecase;

import com.itau.order.microservice.application.domain.Order;
import com.itau.order.microservice.application.domain.event.OrderStatusChangedEvent;
import com.itau.order.microservice.application.domain.event.OrderStatusChangedEventPublisher;
import com.itau.order.microservice.application.domain.usecase.input.CancelPaymentInput;
import com.itau.order.microservice.application.enums.OrderState;
import com.itau.order.microservice.application.ports.output.OrderRepositoryPort;

import java.util.UUID;

public class CancelPaymentUseCase {
    private final OrderRepositoryPort repositoryPort;
    private final OrderStatusChangedEventPublisher orderStatusChangedEventPublisher;

    public CancelPaymentUseCase(OrderRepositoryPort repositoryPort, OrderStatusChangedEventPublisher orderStatusChangedEventPublisher) {
        this.repositoryPort = repositoryPort;
        this.orderStatusChangedEventPublisher = orderStatusChangedEventPublisher;
    }

    public void execute(CancelPaymentInput input) {
        Order order = repositoryPort.findOrderById(UUID.fromString(input.getOrderId()));

        if(order != null) {
            order.state(OrderState.CANCELED);
            order.finish();
            orderStatusChangedEventPublisher.publish(new OrderStatusChangedEvent(order));

        } else {
            throw new IllegalArgumentException("Não foi possível encontrar o pedido com o ID: " + input.getOrderId());
        }
    }
}
