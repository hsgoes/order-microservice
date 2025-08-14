package com.itau.order.microservice.application.rules.customer;

import com.itau.order.microservice.application.domain.Order;
import com.itau.order.microservice.application.enums.Category;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class HighRiskValidatorTest {

    private final HighRiskValidator highRiskValidator = new HighRiskValidator();

    @Test
    void shouldReturnTrueForResidentialCategoryWithinLimit() {
        Order order = mock(Order.class);

        when(order.getCategory()).thenReturn(Category.RESIDENTIAL);
        when(order.getInsuredAmount()).thenReturn(150000.0);

        boolean result = highRiskValidator.isInsideTheBudge(order);

        assertTrue(result);
    }

    @Test
    void shouldReturnFalseForResidentialCategoryExceedingLimit() {
        Order order = mock(Order.class);

        when(order.getCategory()).thenReturn(Category.RESIDENTIAL);
        when(order.getInsuredAmount()).thenReturn(150001.0);

        boolean result = highRiskValidator.isInsideTheBudge(order);

        assertFalse(result);
    }

    @Test
    void shouldReturnTrueForAutoCategoryWithinLimit() {
        Order order = mock(Order.class);

        when(order.getCategory()).thenReturn(Category.AUTO);
        when(order.getInsuredAmount()).thenReturn(250000.0);

        boolean result = highRiskValidator.isInsideTheBudge(order);

        assertTrue(result);
    }

    @Test
    void shouldReturnFalseForAutoCategoryExceedingLimit() {
        Order order = mock(Order.class);

        when(order.getCategory()).thenReturn(Category.AUTO);
        when(order.getInsuredAmount()).thenReturn(250001.0);

        boolean result = highRiskValidator.isInsideTheBudge(order);

        assertFalse(result);
    }

    @Test
    void shouldReturnTrueForOtherCategoryWithinLimit() {
        Order order = mock(Order.class);

        when(order.getCategory()).thenReturn(Category.OTHER);
        when(order.getInsuredAmount()).thenReturn(255000.0);

        boolean result = highRiskValidator.isInsideTheBudge(order);

        assertTrue(result);
    }

    @Test
    void shouldReturnFalseForOtherCategoryExceedingLimit() {
        Order order = mock(Order.class);

        when(order.getCategory()).thenReturn(Category.OTHER);
        when(order.getInsuredAmount()).thenReturn(255001.0);

        boolean result = highRiskValidator.isInsideTheBudge(order);

        assertFalse(result);
    }
}