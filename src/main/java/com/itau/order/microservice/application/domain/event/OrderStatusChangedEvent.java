package com.itau.order.microservice.application.domain.event;

import com.itau.order.microservice.application.domain.Order;

public record OrderStatusChangedEvent(Order order) {
}
