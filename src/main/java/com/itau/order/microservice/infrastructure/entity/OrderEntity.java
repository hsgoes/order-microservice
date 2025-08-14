package com.itau.order.microservice.infrastructure.entity;

import com.itau.order.microservice.application.domain.History;
import com.itau.order.microservice.application.domain.Order;
import com.itau.order.microservice.application.enums.Category;
import com.itau.order.microservice.application.enums.OrderState;
import com.itau.order.microservice.application.enums.SalesChannel;
import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Getter
@Entity(name = "orders")
public class OrderEntity {

    @Id
    private UUID id;
    private UUID customerId;
    private UUID productId;
    private String category;
    private String state;
    private String salesChannel;
    private String paymentMethod;
    private Double totalMonthlyPremiumAmount;
    private Double insuredAmount;
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<HistoryEntity> history;
//    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
//    private Map<String, Double> coverages;
    private List<String> assistances;
    private boolean subscriptionAccepted;
    private boolean paymentAccepted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime finishedAt;

    private OrderEntity() {}

    public OrderEntity(Order order) {
        this.id = order.getId();
        this.customerId = order.getCustomerId();
        this.productId = order.getProductId();
        this.category = String.valueOf(order.getCategory());
        this.state = String.valueOf(order.getState());
        this.salesChannel = String.valueOf(order.getSalesChannel());
        this.paymentMethod = order.getPaymentMethod();
        this.totalMonthlyPremiumAmount = order.getTotalMonthlyPremiumAmount();
        this.insuredAmount = order.getInsuredAmount();
        this.history = order.getHistory().stream()
                .map(history -> new HistoryEntity(history, this))
                .toList();
//        this.coverages = order.getCoverages(); // Assuming coverages are converted to CoverageEntity elsewhere
        this.assistances = order.getAssistances();
        this.subscriptionAccepted = order.isSubscriptionAccepted();
        this.paymentAccepted = order.isPaymentAccepted();
        this.createdAt = order.getCreatedAt();
        this.updatedAt = order.getUpdatedAt();
        this.finishedAt = order.getFinishedAt();
    }

    public Order toDomain() {
        return Order.restore(
                this.id,
                this.customerId,
                this.productId,
                OrderState.valueOf(this.state),
                Category.valueOf(this.category),
                SalesChannel.valueOf(this.salesChannel),
                this.paymentMethod,
                this.totalMonthlyPremiumAmount,
                this.insuredAmount,
                mapHistory(),
                null,
                this.createdAt,
                this.updatedAt,
                this.finishedAt,
                this.assistances,
                this.subscriptionAccepted,
                this.paymentAccepted
        );
    }

    private Set<History> mapHistory() {
        return this.history.stream()
                .map(HistoryEntity::toDomain)
                .sorted(Comparator.comparing(History::getTimestamp))
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }
}
