package com.itau.order.microservice.infrastructure.adapters.output;

import com.itau.order.microservice.application.domain.Fraud;
import com.itau.order.microservice.application.domain.Occurrence;
import com.itau.order.microservice.application.domain.Order;
import com.itau.order.microservice.application.domain.event.OrderStatusChangedEventPublisher;
import com.itau.order.microservice.application.enums.CustomerClassification;
import com.itau.order.microservice.application.enums.FraudAnalysis;
import com.itau.order.microservice.application.ports.output.FraudServicePort;
import com.itau.order.microservice.infrastructure.client.FraudFeignClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Component
@Slf4j
public class FraudServiceAdapter implements FraudServicePort {

    private final FraudFeignClient client;
    private final OrderStatusChangedEventPublisher publisher;

    public FraudServiceAdapter(FraudFeignClient client, OrderStatusChangedEventPublisher publisher) {
        this.client = client;
        this.publisher = publisher;
    }

    @Override
    public Fraud checkFraud(Order order) {
//        Fraud fraud = null;
//        try {
//
//            fraud = client.analyze(new FraudRequest(orderId, customerId));
//
//        } catch (Exception e) {
//            log.error("Error checking fraud for order {}: {}", orderId, e.getMessage());
//        }
//
//        return fraud;

        return Fraud.builder()
                .orderId(UUID.randomUUID())
                .customerId(UUID.randomUUID())
                .analyzedAt(LocalDateTime.now())
                .classification(CustomerClassification.fromString("HIGH_RISK"))
                .occurrences(List.of(
                        Occurrence
                                .builder()
                                .id(UUID.randomUUID())
                                .productId(UUID.randomUUID())
                                .type(FraudAnalysis.FRAUD)
                                .description("Attempted Fraudulent transaction")
                                .createdAt(LocalDateTime.now())
                                .updatedAt(LocalDateTime.now())
                                .build(),
                        Occurrence
                                .builder()
                                .id(UUID.randomUUID())
                                .productId(UUID.randomUUID())
                                .type(FraudAnalysis.SUSPICIOUS)
                                .description("Unusual activity flagged for review")
                                .createdAt(LocalDateTime.now())
                                .updatedAt(LocalDateTime.now())
                                .build()
                ))
                .build();
    }
}
