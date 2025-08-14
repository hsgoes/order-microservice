package com.itau.order.microservice.application.rules.customer;

import com.itau.order.microservice.application.enums.CustomerClassification;
import com.itau.order.microservice.application.rules.CustomerValidator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CustomerValidatorFactoryTest {

    @Test
    void shouldReturnRegularValidatorForRegularClassification() {
        CustomerValidator validator = CustomerValidatorFactory.getValidator(CustomerClassification.REGULAR);
        assertInstanceOf(RegularValidator.class, validator);
    }

    @Test
    void shouldReturnHighRiskValidatorForHighRiskClassification() {
        CustomerValidator validator = CustomerValidatorFactory.getValidator(CustomerClassification.HIGH_RISK);
        assertInstanceOf(HighRiskValidator.class, validator);
    }

    @Test
    void shouldReturnPreferentialValidatorForPreferentialClassification() {
        CustomerValidator validator = CustomerValidatorFactory.getValidator(CustomerClassification.PREFERENTIAL);
        assertInstanceOf(PreferentialValidator.class, validator);
    }

    @Test
    void shouldReturnNoInformationValidatorForNoInfoClassification() {
        CustomerValidator validator = CustomerValidatorFactory.getValidator(CustomerClassification.NO_INFO);
        assertInstanceOf(NoInformationValidator.class, validator);
    }
}