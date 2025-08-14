package com.itau.order.microservice.application.ports.output;

import com.itau.order.microservice.application.domain.Order;

import java.util.List;
import java.util.UUID;

public interface OrderRepositoryPort {
    Order saveOrder(Order order);
    Order findById(UUID orderId);
    List<Order> findByCustomerId(UUID customerId);
}