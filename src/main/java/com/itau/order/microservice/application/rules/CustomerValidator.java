package com.itau.order.microservice.application.rules;

import com.itau.order.microservice.application.domain.Order;
import com.itau.order.microservice.application.enums.OrderState;

public abstract class CustomerValidator {

    public void validate(Order order) {
        OrderState state = isInsideTheBudge(order) ? OrderState.VALIDATED : OrderState.REJECTED;
        order.state(state);
    }

    protected abstract boolean isInsideTheBudge(Order order);
}
