package com.itau.order.microservice.application.rules.customer;

import com.itau.order.microservice.application.domain.Order;
import com.itau.order.microservice.application.enums.Category;
import com.itau.order.microservice.application.rules.CustomerValidator;

public class HighRiskValidator extends CustomerValidator {
    private static final Double MAXIMUM_RESIDENTIAL_INSURANCE_VALUE = 150000.0;
    private static final Double MAXIMUM_AUTO_INSURANCE_VALUE = 250000.0;
    private static final Double MAXIMUM_OTHER_INSURANCE_VALUE = 255000.0;

    @Override
    public boolean isInsideTheBudge(Order order) {
        Category category = order.getCategory();
        double insuredAmount = order.getInsuredAmount();

        return switch (category) {
            case RESIDENTIAL -> insuredAmount <= MAXIMUM_RESIDENTIAL_INSURANCE_VALUE;
            case AUTO -> insuredAmount <= MAXIMUM_AUTO_INSURANCE_VALUE;
            case OTHER -> insuredAmount <= MAXIMUM_OTHER_INSURANCE_VALUE;
            default -> throw new IllegalArgumentException("Unknown insurance type: " + category);
        };
    }
}
