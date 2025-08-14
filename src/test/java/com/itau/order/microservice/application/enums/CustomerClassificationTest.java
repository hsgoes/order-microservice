package com.itau.order.microservice.application.enums;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerClassificationTest {

    @Test
    void shouldReturnCustomerClassificationFromStringSuccessfully() {
        assertEquals(CustomerClassification.REGULAR, CustomerClassification.fromString("Regular"));
        assertEquals(CustomerClassification.PREFERENTIAL, CustomerClassification.fromString("Preferential"));
//        assertEquals(CustomerClassification.NO_INFO, CustomerClassification.fromString("No Information"));
//        assertEquals(CustomerClassification.HIGH_RISK, CustomerClassification.fromString("High Risk"));
    }

    @Test
    void shouldThrowExceptionForUnknownClassification() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> CustomerClassification.fromString("Unknown"));
        assertEquals("Unknown classification: Unknown", exception.getMessage());
    }

    @Test
    void shouldReturnCorrectDescriptionForEachClassification() {
        assertEquals("Regular", CustomerClassification.REGULAR.description);
        assertEquals("High Risk", CustomerClassification.HIGH_RISK.description);
        assertEquals("Preferential", CustomerClassification.PREFERENTIAL.description);
        assertEquals("No Information", CustomerClassification.NO_INFO.description);
    }
}