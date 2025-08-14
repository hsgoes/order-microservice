package com.itau.order.microservice.application.domain.usecase;

import com.itau.order.microservice.application.domain.Order;
import com.itau.order.microservice.application.domain.event.OrderStatusChangedEvent;
import com.itau.order.microservice.application.domain.event.OrderStatusChangedEventPublisher;
import com.itau.order.microservice.application.domain.usecase.input.CancelOrderInput;
import com.itau.order.microservice.application.enums.OrderState;
import com.itau.order.microservice.application.exceptions.ApplicationException;
import com.itau.order.microservice.application.ports.output.OrderRepositoryPort;

import java.util.UUID;

public class CancelOrderUseCase {
    private final OrderRepositoryPort repositoryPort;
    private final OrderStatusChangedEventPublisher orderStatusChangedEventPublisher;

    public CancelOrderUseCase(OrderRepositoryPort repositoryPort, OrderStatusChangedEventPublisher orderStatusChangedEventPublisher) {
        this.repositoryPort = repositoryPort;
        this.orderStatusChangedEventPublisher = orderStatusChangedEventPublisher;
    }

    public void execute(CancelOrderInput input) {
        Order order = repositoryPort.findById(UUID.fromString(input.getOrderId()));

        if(order != null) {
            order.state(OrderState.CANCELED);
            order.finish();
            orderStatusChangedEventPublisher.publish(new OrderStatusChangedEvent(order));
        } else {
            throw new ApplicationException("Não foi possível encontrar o pedido com o ID: " + input.getOrderId());
        }
    }
}
