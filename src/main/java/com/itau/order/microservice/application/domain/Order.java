package com.itau.order.microservice.application.domain;

import com.itau.order.microservice.application.enums.Category;
import com.itau.order.microservice.application.enums.OrderState;
import com.itau.order.microservice.application.enums.SalesChannel;
import com.itau.order.microservice.application.exceptions.ApplicationException;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.*;

@Getter
@Builder
public class Order {
    private UUID id;
    private UUID customerId;
    private UUID productId;
    private OrderState state;
    private Category category;
    private SalesChannel salesChannel;
    private String paymentMethod;
    private double totalMonthlyPremiumAmount;
    private double insuredAmount;
    private Set<History> history;
    private Map<String, Double> coverages;
    private List<String> assistances;
    private boolean subscriptionAccepted;
    private boolean paymentAccepted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime finishedAt;

    private void setState(OrderState state) {
        this.state = state;
    }

    private void setSubscriptionAccepted() {
        this.subscriptionAccepted = true;
    }

    private void setPaymentAccepted() {
        this.paymentAccepted = true;
    }

    private void setFinishedAt(LocalDateTime finishedAt) {
        this.finishedAt = finishedAt;
    }

    public void confirmSubscription() {
        if (this.state == OrderState.VALIDATED || this.state == OrderState.PENDING) {
            setSubscriptionAccepted();
        } else {
            throw new ApplicationException("A ordem deve estar validada ou pendente para aceitar a assinatura.");
        }
    }

    public void confirmPayment() {
        if (this.state == OrderState.VALIDATED || this.state == OrderState.PENDING) {
            setPaymentAccepted();
        } else {
            throw new ApplicationException("A ordem deve estar validada ou pendente para aceitar o pagamento.");
        }
    }

    public void state(OrderState state) {
        Set<OrderState> validStates = stateSet(this.state);

        if (!validStates.contains(state)) {
            throw new ApplicationException("Não é possível transicionar do estado " +
                    this.state + " para o estado " + state);
        }

        setState(state);

        this.history.add(new History(this.state, LocalDateTime.now()));
    }

    public void finish() {
        if (this.state == OrderState.APPROVED || this.state == OrderState.CANCELED || this.state == OrderState.REJECTED) {
            setFinishedAt(LocalDateTime.now());
        } else {
            throw new ApplicationException("A ordem deve estar aprovada ou rejeitada para ser finalizada.");
        }
    }

    public static Order create(UUID customerId, UUID productId, Category category, SalesChannel salesChannel, String paymentMethod,
                                 double totalMonthlyPremiumAmount, double insuredAmount, Map<String, Double> coverages,
                                 List<String> assistances) {

        LocalDateTime actualDate = LocalDateTime.now();

        return new OrderBuilder()
                .id(UUID.randomUUID())
                .customerId(customerId)
                .productId(productId)
                .state(OrderState.RECEIVED)
                .category(category)
                .salesChannel(salesChannel)
                .paymentMethod(paymentMethod)
                .totalMonthlyPremiumAmount(totalMonthlyPremiumAmount)
                .insuredAmount(insuredAmount)
                .history(new HashSet<>(Set.of(new History(OrderState.RECEIVED, actualDate))))
                .coverages(coverages)
                .assistances(assistances)
                .subscriptionAccepted(false)
                .paymentAccepted(false)
                .createdAt(actualDate)
                .updatedAt(actualDate)
                .finishedAt(null)
                .build();
    }

    public static Order restore(UUID id, UUID customerId, UUID productId, OrderState state, Category category, SalesChannel salesChannel, String paymentMethod,
                                double totalMonthlyPremiumAmount, double insuredAmount, Set<History> history, Map<String, Double> coverages,
                                LocalDateTime createdAt, LocalDateTime updatedAt, LocalDateTime finishedAt, List<String> assistances,
                                boolean subscriptionAccepted, boolean paymentAccepted) {

        return new OrderBuilder()
                .id(id)
                .customerId(customerId)
                .productId(productId)
                .state(state)
                .category(category)
                .salesChannel(salesChannel)
                .paymentMethod(paymentMethod)
                .totalMonthlyPremiumAmount(totalMonthlyPremiumAmount)
                .insuredAmount(insuredAmount)
                .history(history)
                .coverages(coverages)
                .createdAt(createdAt)
                .updatedAt(updatedAt)
                .finishedAt(finishedAt)
                .assistances(assistances)
                .subscriptionAccepted(subscriptionAccepted)
                .paymentAccepted(paymentAccepted)
                .build();

    }

    private static Set<OrderState> stateSet(OrderState state) {
        return switch (state) {
            case RECEIVED -> Set.of(OrderState.VALIDATED, OrderState.REJECTED, OrderState.CANCELED);
            case VALIDATED -> Set.of(OrderState.PENDING, OrderState.REJECTED, OrderState.APPROVED, OrderState.CANCELED);
            case PENDING -> Set.of(OrderState.APPROVED, OrderState.REJECTED, OrderState.CANCELED, OrderState.PENDING);
            default -> Set.of();
        };
    }
}
