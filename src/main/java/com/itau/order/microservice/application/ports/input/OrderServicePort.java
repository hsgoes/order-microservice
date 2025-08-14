package com.itau.order.microservice.application.ports.input;

import com.itau.order.microservice.application.domain.Order;

public interface OrderServicePort {
    void processOrder(Order order);
    Order cancelOrder(String orderId);
    Order getOrder(String orderId);
}
