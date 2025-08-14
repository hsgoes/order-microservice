package com.itau.order.microservice.application.domain.usecase;

import com.itau.order.microservice.application.domain.Order;
import com.itau.order.microservice.application.domain.event.OrderStatusChangedEvent;
import com.itau.order.microservice.application.domain.event.OrderStatusChangedEventPublisher;
import com.itau.order.microservice.application.domain.usecase.input.ConfirmPaymentInput;
import com.itau.order.microservice.application.enums.OrderState;
import com.itau.order.microservice.application.exceptions.ApplicationException;
import com.itau.order.microservice.application.ports.output.OrderRepositoryPort;

import java.util.UUID;

public class ConfirmPaymentUseCase {
    private final OrderRepositoryPort repositoryPort;
    private final OrderStatusChangedEventPublisher orderStatusChangedEventPublisher;

    public ConfirmPaymentUseCase(OrderRepositoryPort repositoryPort, OrderStatusChangedEventPublisher orderStatusChangedEventPublisher) {
        this.repositoryPort = repositoryPort;
        this.orderStatusChangedEventPublisher = orderStatusChangedEventPublisher;
    }

    public void execute(ConfirmPaymentInput input) {
        Order order = repositoryPort.findById(UUID.fromString(input.getOrderId()));

        if(order == null) {
            throw new ApplicationException("Não foi possível encontrar o pedido com o ID: " + input.getOrderId());
        }

        order.confirmPayment();

        Order savedOrder = repositoryPort.saveOrder(order);

        if(savedOrder.isSubscriptionAccepted()) {
            savedOrder.state(OrderState.APPROVED);
            savedOrder.finish();
            orderStatusChangedEventPublisher.publish(new OrderStatusChangedEvent(savedOrder));
        }
    }
}
