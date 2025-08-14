package com.itau.order.microservice.infrastructure.dtos.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

import java.util.List;
import java.util.Map;

@Builder
@Getter
@ToString
@AllArgsConstructor
public class OrderResponse {
    private String id;
    private String customerId;
    private String productId;
    private String state;
    private String category;
    private String salesChannel;
    private String paymentMethod;
    private String createdAt;
    private String finishedAt;
    private double totalMonthlyPremiumAmount;
    private double insuredAmount;
    private Map<String, Double> coverages;
    private List<String> assistances;
    private List<HistoryResponse> history;

    @AllArgsConstructor
    @Getter
    public static class HistoryResponse {
        private String status;
        private String timestamp;
    }
}
