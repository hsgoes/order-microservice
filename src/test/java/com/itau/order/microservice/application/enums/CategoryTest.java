package com.itau.order.microservice.application.enums;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CategoryTest {

    @Test
    void shouldReturnCategoryFromStringSuccessfully() {
        assertEquals(Category.LIFE, Category.fromString("Life"));
        assertEquals(Category.RESIDENTIAL, Category.fromString("Residential"));
        assertEquals(Category.AUTO, Category.fromString("Auto"));
        assertEquals(Category.BUSINESS, Category.fromString("Business"));
        assertEquals(Category.OTHER, Category.fromString("Other"));
    }

    @Test
    void shouldThrowExceptionForUnknownCategory() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> Category.fromString("Unknown"));
        assertEquals("Unknown category: Unknown", exception.getMessage());
    }

    @Test
    void shouldReturnCorrectDescriptionForEachCategory() {
        assertEquals("Life", Category.LIFE.description);
        assertEquals("Residential", Category.RESIDENTIAL.description);
        assertEquals("Auto", Category.AUTO.description);
        assertEquals("Business", Category.BUSINESS.description);
        assertEquals("Other", Category.OTHER.description);
    }
}