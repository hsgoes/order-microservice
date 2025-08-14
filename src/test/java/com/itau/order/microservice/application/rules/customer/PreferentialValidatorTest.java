package com.itau.order.microservice.application.rules.customer;

import com.itau.order.microservice.application.domain.Order;
import com.itau.order.microservice.application.enums.Category;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PreferentialValidatorTest {

    private final PreferentialValidator preferentialValidator = new PreferentialValidator();

    @Test
    void shouldReturnTrueForLifeCategoryWithinLimit() {
        Order order = mock(Order.class);

        when(order.getCategory()).thenReturn(Category.LIFE);
        when(order.getInsuredAmount()).thenReturn(799999.0);

        boolean result = preferentialValidator.isInsideTheBudge(order);

        assertTrue(result);
    }

    @Test
    void shouldReturnFalseForLifeCategoryExceedingLimit() {
        Order order = mock(Order.class);

        when(order.getCategory()).thenReturn(Category.LIFE);
        when(order.getInsuredAmount()).thenReturn(800000.0);

        boolean result = preferentialValidator.isInsideTheBudge(order);

        assertFalse(result);
    }

    @Test
    void shouldReturnTrueForResidentialCategoryWithinLimit() {
        Order order = mock(Order.class);

        when(order.getCategory()).thenReturn(Category.RESIDENTIAL);
        when(order.getInsuredAmount()).thenReturn(449999.0);

        boolean result = preferentialValidator.isInsideTheBudge(order);

        assertTrue(result);
    }

    @Test
    void shouldReturnFalseForResidentialCategoryExceedingLimit() {
        Order order = mock(Order.class);

        when(order.getCategory()).thenReturn(Category.RESIDENTIAL);
        when(order.getInsuredAmount()).thenReturn(450000.0);

        boolean result = preferentialValidator.isInsideTheBudge(order);

        assertFalse(result);
    }

    @Test
    void shouldReturnTrueForAutoCategoryWithinLimit() {
        Order order = mock(Order.class);

        when(order.getCategory()).thenReturn(Category.AUTO);
        when(order.getInsuredAmount()).thenReturn(449999.0);

        boolean result = preferentialValidator.isInsideTheBudge(order);

        assertTrue(result);
    }

    @Test
    void shouldReturnFalseForAutoCategoryExceedingLimit() {
        Order order = mock(Order.class);

        when(order.getCategory()).thenReturn(Category.AUTO);
        when(order.getInsuredAmount()).thenReturn(450000.0);

        boolean result = preferentialValidator.isInsideTheBudge(order);

        assertFalse(result);
    }

    @Test
    void shouldReturnTrueForOtherCategoryWithinLimit() {
        Order order = mock(Order.class);

        when(order.getCategory()).thenReturn(Category.OTHER);
        when(order.getInsuredAmount()).thenReturn(375000.0);

        boolean result = preferentialValidator.isInsideTheBudge(order);

        assertTrue(result);
    }

    @Test
    void shouldReturnFalseForOtherCategoryExceedingLimit() {
        Order order = mock(Order.class);

        when(order.getCategory()).thenReturn(Category.OTHER);
        when(order.getInsuredAmount()).thenReturn(375001.0);

        boolean result = preferentialValidator.isInsideTheBudge(order);

        assertFalse(result);
    }
}