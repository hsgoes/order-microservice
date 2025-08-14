package com.itau.order.microservice.application.rules.customer;

import com.itau.order.microservice.application.enums.CustomerClassification;
import com.itau.order.microservice.application.rules.CustomerValidator;

public class CustomerValidatorFactory {

    private CustomerValidatorFactory() {}

    public static CustomerValidator getValidator(CustomerClassification classification) {
        return switch (classification) {
            case REGULAR       -> new RegularValidator();
            case HIGH_RISK     -> new HighRiskValidator();
            case PREFERENTIAL  -> new PreferentialValidator();
            case NO_INFO       -> new NoInformationValidator();
        };
    }
}
