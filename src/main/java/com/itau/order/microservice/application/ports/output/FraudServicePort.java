package com.itau.order.microservice.application.ports.output;

import com.itau.order.microservice.application.domain.Fraud;
import com.itau.order.microservice.application.domain.Order;

public interface FraudServicePort {
    Fraud checkFraud(Order order);
}
