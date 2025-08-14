package com.itau.order.microservice.infrastructure.event;

import com.itau.order.microservice.application.domain.Order;
import com.itau.order.microservice.application.enums.Category;
import com.itau.order.microservice.application.enums.OrderState;
import com.itau.order.microservice.application.enums.SalesChannel;
import lombok.Getter;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Getter
public class OrderEvent {
    private UUID id;
    private UUID customerId;
    private UUID productId;
    private OrderState state;
    private Category category;
    private SalesChannel salesChannel;
    private String paymentMethod;
    private double totalMonthlyPremiumAmount;
    private double insuredAmount;
    private Map<String, Double> coverages;
    private List<String> assistances;

    public OrderEvent(Order oder) {
        this.id = oder.getId();
        this.customerId = oder.getCustomerId();
        this.productId = oder.getProductId();
        this.state = oder.getState();
        this.category = oder.getCategory();
        this.salesChannel = oder.getSalesChannel();
        this.paymentMethod = oder.getPaymentMethod();
        this.totalMonthlyPremiumAmount = oder.getTotalMonthlyPremiumAmount();
        this.insuredAmount = oder.getInsuredAmount();
        this.coverages = oder.getCoverages();
        this.assistances = oder.getAssistances();
    }
}
