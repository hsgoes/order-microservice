package com.itau.order.microservice.application.rules.customer;

import com.itau.order.microservice.application.domain.Order;
import com.itau.order.microservice.application.enums.Category;
import com.itau.order.microservice.application.rules.CustomerValidator;

public class NoInformationValidator extends CustomerValidator {
    private static final Double MAXIMUM_LIFE_INSURANCE_VALUE = 200000.0;
    private static final Double MAXIMUM_RESIDENTIAL_INSURANCE_VALUE = 200000.0;
    private static final Double MAXIMUM_AUTO_INSURANCE_VALUE = 75000.0;
    private static final Double MAXIMUM_OTHER_INSURANCE_VALUE = 55000.0;

    @Override
    public boolean isInsideTheBudge(Order order){
        Category category = order.getCategory();
        double insuredAmount = order.getInsuredAmount();

        return switch (category) {
            case LIFE -> insuredAmount <= MAXIMUM_LIFE_INSURANCE_VALUE;
            case RESIDENTIAL -> insuredAmount <= MAXIMUM_RESIDENTIAL_INSURANCE_VALUE;
            case AUTO -> insuredAmount <= MAXIMUM_AUTO_INSURANCE_VALUE;
            case OTHER -> insuredAmount <= MAXIMUM_OTHER_INSURANCE_VALUE;
            default -> throw new IllegalArgumentException("Unknown insurance type: " + category);
        };
    }
}
