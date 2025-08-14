package com.itau.order.microservice.application.domain;

import com.itau.order.microservice.application.enums.CustomerClassification;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Builder
@AllArgsConstructor
@Getter
public class Fraud {
    private UUID orderId;
    private UUID customerId;
    private LocalDateTime analyzedAt;
    private CustomerClassification classification;
    private List<Occurrence> occurrences;
}
