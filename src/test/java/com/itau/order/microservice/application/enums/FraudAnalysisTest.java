package com.itau.order.microservice.application.enums;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FraudAnalysisTest {

    @Test
    void shouldReturnFraudAnalysisFromStringSuccessfully() {
        assertEquals(FraudAnalysis.FRAUD, FraudAnalysis.fromString("Fraud"));
        assertEquals(FraudAnalysis.SUSPICIOUS, FraudAnalysis.fromString("Suspicious"));
    }

    @Test
    void shouldThrowExceptionForUnknownDescription() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> FraudAnalysis.fromString("Unknown"));
        assertEquals("Unknown description: Unknown", exception.getMessage());
    }
}