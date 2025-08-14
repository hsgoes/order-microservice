package com.itau.order.microservice.application.rules.customer;

import com.itau.order.microservice.application.domain.Order;
import com.itau.order.microservice.application.enums.Category;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RegularValidatorTest {

    private final RegularValidator regularValidator = new RegularValidator();

    @Test
    void shouldReturnTrueForLifeCategoryWithinLimit() {
        Order order = mock(Order.class);

        when(order.getCategory()).thenReturn(Category.LIFE);
        when(order.getInsuredAmount()).thenReturn(500000.0);

        boolean result = regularValidator.isInsideTheBudge(order);

        assertTrue(result);
    }

    @Test
    void shouldReturnFalseForLifeCategoryExceedingLimit() {
        Order order = mock(Order.class);

        when(order.getCategory()).thenReturn(Category.LIFE);
        when(order.getInsuredAmount()).thenReturn(500001.0);

        boolean result = regularValidator.isInsideTheBudge(order);

        assertFalse(result);
    }

    @Test
    void shouldReturnTrueForResidentialCategoryWithinLimit() {
        Order order = mock(Order.class);

        when(order.getCategory()).thenReturn(Category.RESIDENTIAL);
        when(order.getInsuredAmount()).thenReturn(500000.0);

        boolean result = regularValidator.isInsideTheBudge(order);

        assertTrue(result);
    }

    @Test
    void shouldReturnFalseForResidentialCategoryExceedingLimit() {
        Order order = mock(Order.class);

        when(order.getCategory()).thenReturn(Category.RESIDENTIAL);
        when(order.getInsuredAmount()).thenReturn(500001.0);

        boolean result = regularValidator.isInsideTheBudge(order);

        assertFalse(result);
    }

    @Test
    void shouldReturnTrueForAutoCategoryWithinLimit() {
        Order order = mock(Order.class);

        when(order.getCategory()).thenReturn(Category.AUTO);
        when(order.getInsuredAmount()).thenReturn(350000.0);

        boolean result = regularValidator.isInsideTheBudge(order);

        assertTrue(result);
    }

    @Test
    void shouldReturnFalseForAutoCategoryExceedingLimit() {
        Order order = mock(Order.class);

        when(order.getCategory()).thenReturn(Category.AUTO);
        when(order.getInsuredAmount()).thenReturn(350001.0);

        boolean result = regularValidator.isInsideTheBudge(order);

        assertFalse(result);
    }

    @Test
    void shouldReturnTrueForOtherCategoryWithinLimit() {
        Order order = mock(Order.class);

        when(order.getCategory()).thenReturn(Category.OTHER);
        when(order.getInsuredAmount()).thenReturn(255000.0);

        boolean result = regularValidator.isInsideTheBudge(order);

        assertTrue(result);
    }

    @Test
    void shouldReturnFalseForOtherCategoryExceedingLimit() {
        Order order = mock(Order.class);

        when(order.getCategory()).thenReturn(Category.OTHER);
        when(order.getInsuredAmount()).thenReturn(255001.0);

        boolean result = regularValidator.isInsideTheBudge(order);

        assertFalse(result);
    }
}