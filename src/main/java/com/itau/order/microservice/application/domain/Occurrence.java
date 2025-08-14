package com.itau.order.microservice.application.domain;

import com.itau.order.microservice.application.enums.FraudAnalysis;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Builder
@AllArgsConstructor
public class Occurrence {
    private UUID id;
    private UUID productId;
    private FraudAnalysis type;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
