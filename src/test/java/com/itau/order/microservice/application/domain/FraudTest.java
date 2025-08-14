package com.itau.order.microservice.application.domain;

import com.itau.order.microservice.application.enums.CustomerClassification;
import com.itau.order.microservice.application.enums.FraudAnalysis;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FraudTest {

    @Test
    void shouldCreateFraudWithAllArgsAndAccessGetters() {
        UUID orderId = UUID.randomUUID();
        UUID customerId = UUID.randomUUID();
        LocalDateTime analyzedAt = LocalDateTime.now();
        CustomerClassification classification = CustomerClassification.HIGH_RISK;
        List<Occurrence> occurrences = List.of(
                Occurrence.builder()
                        .id(UUID.randomUUID())
                        .productId(UUID.randomUUID())
                        .type(FraudAnalysis.SUSPICIOUS)
                        .description("Suspicious activity detected")
                        .createdAt(analyzedAt)
                        .updatedAt(analyzedAt)
                        .build(),
                Occurrence.builder()
                        .id(UUID.randomUUID())
                        .productId(UUID.randomUUID())
                        .type(FraudAnalysis.FRAUD)
                        .description("Multiple failed login attempts")
                        .createdAt(analyzedAt.minusDays(1))
                        .updatedAt(analyzedAt.minusDays(1))
                        .build()
        );

        Fraud fraud = new Fraud(orderId, customerId, analyzedAt, classification, occurrences);

        assertEquals(orderId, fraud.getOrderId());
        assertEquals(customerId, fraud.getCustomerId());
        assertEquals(analyzedAt, fraud.getAnalyzedAt());
        assertEquals(classification, fraud.getClassification());
        assertEquals(occurrences, fraud.getOccurrences());
    }

    @Test
    void shouldCreateFraudUsingBuilder() {
        UUID orderId = UUID.randomUUID();
        UUID customerId = UUID.randomUUID();
        LocalDateTime analyzedAt = LocalDateTime.now();
        CustomerClassification classification = CustomerClassification.REGULAR;
        List<Occurrence> occurrences = List.of();

        Fraud fraud = Fraud.builder()
                .orderId(orderId)
                .customerId(customerId)
                .analyzedAt(analyzedAt)
                .classification(classification)
                .occurrences(occurrences)
                .build();

        assertEquals(orderId, fraud.getOrderId());
        assertEquals(customerId, fraud.getCustomerId());
        assertEquals(analyzedAt, fraud.getAnalyzedAt());
        assertEquals(classification, fraud.getClassification());
        assertEquals(occurrences, fraud.getOccurrences());
    }

    @Test
    void shouldCreateOccurrenceWithAllArgsAndAccessGetters() {
        UUID id = UUID.randomUUID();
        UUID productId = UUID.randomUUID();
        FraudAnalysis type = FraudAnalysis.SUSPICIOUS;
        String description = "Suspicious activity detected";
        LocalDateTime timestamp = LocalDateTime.now();

        Occurrence occurrence =
                new Occurrence(
                        id,
                        productId,
                        type,
                        description,
                        timestamp,
                        timestamp
                );

        assertEquals(id, occurrence.getId());
        assertEquals(productId, occurrence.getProductId());
        assertEquals(type, occurrence.getType());
        assertEquals(description, occurrence.getDescription());
        assertEquals(timestamp, occurrence.getCreatedAt());
        assertEquals(timestamp, occurrence.getUpdatedAt());
    }

    @Test
    void shouldCreateOccurrenceUsingBuilder() {
        UUID id = UUID.randomUUID();
        UUID productId = UUID.randomUUID();
        FraudAnalysis type = FraudAnalysis.FRAUD;
        String description = "Multiple failed login attempts";
        LocalDateTime createdAt = LocalDateTime.now().minusDays(1);
        LocalDateTime updatedAt = LocalDateTime.now();

        Occurrence occurrence = Occurrence.builder()
                .id(id)
                .productId(productId)
                .type(type)
                .description(description)
                .createdAt(createdAt)
                .updatedAt(updatedAt)
                .build();

        assertEquals(id, occurrence.getId());
        assertEquals(productId, occurrence.getProductId());
        assertEquals(type, occurrence.getType());
        assertEquals(description, occurrence.getDescription());
        assertEquals(createdAt, occurrence.getCreatedAt());
        assertEquals(updatedAt, occurrence.getUpdatedAt());
    }
}
