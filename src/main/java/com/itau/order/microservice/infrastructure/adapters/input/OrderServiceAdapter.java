package com.itau.order.microservice.infrastructure.adapters.input;

import com.itau.order.microservice.application.domain.Fraud;
import com.itau.order.microservice.application.domain.Order;
import com.itau.order.microservice.application.domain.event.OrderStatusChangedEvent;
import com.itau.order.microservice.application.domain.event.OrderStatusChangedEventPublisher;
import com.itau.order.microservice.application.enums.OrderState;
import com.itau.order.microservice.application.ports.input.OrderServicePort;
import com.itau.order.microservice.application.ports.output.FraudServicePort;
import com.itau.order.microservice.application.ports.output.OrderRepositoryPort;
import com.itau.order.microservice.application.rules.CustomerValidator;
import com.itau.order.microservice.application.rules.customer.CustomerValidatorFactory;
import com.itau.order.microservice.infrastructure.event.pub.EventPublisher;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class OrderServiceAdapter implements OrderServicePort {

    private final OrderRepositoryPort orderRepository;
    private final FraudServicePort fraudService;
    private final EventPublisher<Order> orderEventPublisher;
    private final OrderStatusChangedEventPublisher statusChangedEventPublisher;

    public OrderServiceAdapter(OrderRepositoryPort orderRepository, FraudServicePort fraudService, EventPublisher<Order> orderEventPublisher, OrderStatusChangedEventPublisher statusChangedEventPublisher) {
        this.orderRepository = orderRepository;
        this.fraudService = fraudService;
        this.orderEventPublisher = orderEventPublisher;
        this.statusChangedEventPublisher = statusChangedEventPublisher;
    }

    @Override
    public void processOrder(Order order) {
        Order savedOrder = orderRepository.saveOrder(order);

        orderEventPublisher.send(order);

        verifyFraud(savedOrder);

        changeOrderState(savedOrder);
    }

    private void verifyFraud(Order order) {
        Fraud fraud = fraudService.checkFraud(order);

        CustomerValidator validator = CustomerValidatorFactory.getValidator(fraud.getClassification());

        validator.validate(order);
    }

    @Override
    public Order cancelOrder(String orderId) {
        Order savedOrder = orderRepository.findById(UUID.fromString(orderId));

        savedOrder.state(OrderState.CANCELED);

        changeOrderState(savedOrder);

        return savedOrder;
    }

    @Override
    public Order getOrderByOrderId(String orderId) {
        return orderRepository.findById(UUID.fromString(orderId));
    }

    @Override
    public List<Order> getOrderByCustomerId(String customerId) {
        return orderRepository.findByCustomerId(UUID.fromString(customerId));
    }

    private void changeOrderState(Order order) {
        statusChangedEventPublisher.publish(new OrderStatusChangedEvent(order));
    }
}
