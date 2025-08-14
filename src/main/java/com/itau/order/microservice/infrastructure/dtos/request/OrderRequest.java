package com.itau.order.microservice.infrastructure.dtos.request;

import lombok.Getter;

import java.util.List;
import java.util.Map;

@Getter
public class OrderRequest {
    private String customerId;
    private String productId;
    private String category;
    private String salesChannel;
    private String paymentMethod;
    private String totalMonthlyPremiumAmount;
    private String insuredAmount;
    private Map<String, Double> coverages;
    private List<String> assistances;
}