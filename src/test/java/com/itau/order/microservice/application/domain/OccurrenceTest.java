package com.itau.order.microservice.application.domain;

import com.itau.order.microservice.application.enums.FraudAnalysis;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OccurrenceTest {

    @Test
    void shouldCreateOccurrenceWithAllArgsAndAccessGetters() {
        UUID id = UUID.randomUUID();
        UUID productId = UUID.randomUUID();
        FraudAnalysis type = FraudAnalysis.SUSPICIOUS;
        String description = "Suspicious transaction detected";
        LocalDateTime createdAt = LocalDateTime.now();
        LocalDateTime updatedAt = LocalDateTime.now().plusHours(1);

        Occurrence occurrence =
                new Occurrence(id, productId, type, description, createdAt, updatedAt);

        assertEquals(id, occurrence.getId());
        assertEquals(productId, occurrence.getProductId());
        assertEquals(type, occurrence.getType());
        assertEquals(description, occurrence.getDescription());
        assertEquals(createdAt, occurrence.getCreatedAt());
        assertEquals(updatedAt, occurrence.getUpdatedAt());
    }

    @Test
    void shouldCreateOccurrenceUsingBuilder() {
        UUID id = UUID.randomUUID();
        UUID productId = UUID.randomUUID();
        FraudAnalysis type = FraudAnalysis.FRAUD;
        String description = "Low-risk activity detected";
        LocalDateTime createdAt = LocalDateTime.now();
        LocalDateTime updatedAt = LocalDateTime.now().plusDays(1);

        Occurrence occurrence =
                Occurrence.builder()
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
