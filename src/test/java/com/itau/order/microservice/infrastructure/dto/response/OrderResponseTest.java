package com.itau.order.microservice.infrastructure.dto.response;

import com.itau.order.microservice.infrastructure.dtos.response.OrderResponse;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OrderResponseTest {

    @Test
    void shouldCreateOrderResponseWithAllArgsAndAccessGetters() {
        String id = "c70ea2c4-f255-417a-b973-2746a769ceed";
        String customerId = "89846cee-c6d5-4320-92e9-16e122d5c672";
        String productId = "adc56d77-348c-4bf0-908f-22d402ee715c";
        String category = "AUTO";
        String salesChannel = "MOBILE";
        String paymentMethod = "CREDIT_CARD";
        String state = "COMPLETED";
        String createdAt = "2023-01-01T10:00:00";
        String finishedAt = "2023-01-02T10:00:00";
        double totalMonthlyPremiumAmount = 1000.0;
        double insuredAmount = 5000.0;
        Map<String, Double> coverages = Map.of("Cobertura1", 1000.0);
        List<String> assistances = List.of("Assistência1", "Assistência2");
        List<OrderResponse.HistoryResponse> history = List.of(
                new OrderResponse.HistoryResponse("PENDING", "2023-01-01T10:00:00"),
                new OrderResponse.HistoryResponse("COMPLETED", "2023-01-02T10:00:00")
        );

        OrderResponse response = new OrderResponse(
                id,
                customerId,
                productId,
                state,
                category,
                salesChannel,
                paymentMethod,
                createdAt,
                finishedAt,
                totalMonthlyPremiumAmount,
                insuredAmount,
                coverages,
                assistances,
                history
        );

        assertEquals(id, response.getId());
        assertEquals(customerId, response.getCustomerId());
        assertEquals(productId, response.getProductId());
        assertEquals(state, response.getState());
        assertEquals(category, response.getCategory());
        assertEquals(salesChannel, response.getSalesChannel());
        assertEquals(paymentMethod, response.getPaymentMethod());
        assertEquals(createdAt, response.getCreatedAt());
        assertEquals(finishedAt, response.getFinishedAt());
        assertEquals(totalMonthlyPremiumAmount, response.getTotalMonthlyPremiumAmount());
        assertEquals(insuredAmount, response.getInsuredAmount());
        assertEquals(coverages, response.getCoverages());
        assertEquals(assistances, response.getAssistances());
        assertEquals(history, response.getHistory());
    }

    @Test
    void shouldCreateHistoryResponseAndAccessGetters() {
        String status = "PENDING";
        String timestamp = "2023-01-01T10:00:00";

        OrderResponse.HistoryResponse historyResponse = new OrderResponse.HistoryResponse(status, timestamp);

        assertEquals(status, historyResponse.getStatus());
        assertEquals(timestamp, historyResponse.getTimestamp());
    }
}
