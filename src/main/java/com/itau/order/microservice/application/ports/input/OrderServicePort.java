package com.itau.order.microservice.application.ports.input;

import com.itau.order.microservice.application.domain.Order;

import java.util.List;

public interface OrderServicePort {
    void processOrder(Order order);
    Order cancelOrder(String orderId);
    Order getOrderByOrderId(String orderId);
    List<Order> getOrderByCustomerId(String customerId);
}
