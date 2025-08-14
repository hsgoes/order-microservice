package com.itau.order.microservice.application.domain;

import com.itau.order.microservice.application.enums.Category;
import com.itau.order.microservice.application.enums.OrderState;
import com.itau.order.microservice.application.enums.SalesChannel;
import com.itau.order.microservice.application.exceptions.ApplicationException;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void shouldCreateOrderUsingStaticCreateMethod() {
        UUID customerId = UUID.randomUUID();
        UUID productId = UUID.randomUUID();
        Category category = Category.AUTO;
        SalesChannel salesChannel = SalesChannel.MOBILE;
        String paymentMethod = "CREDIT_CARD";
        double totalMonthlyPremiumAmount = 100.0;
        double insuredAmount = 1000.0;
        Map<String, Double> coverages = Map.of("Coverage1", 500.0);
        List<String> assistances = List.of("Assistance1");

        Order order = Order.create(customerId, productId, category, salesChannel, paymentMethod,
                totalMonthlyPremiumAmount, insuredAmount, coverages, assistances);

        assertNotNull(order.getId());
        assertEquals(customerId, order.getCustomerId());
        assertEquals(productId, order.getProductId());
        assertEquals(OrderState.RECEIVED, order.getState());
        assertEquals(category, order.getCategory());
        assertEquals(salesChannel, order.getSalesChannel());
        assertEquals(paymentMethod, order.getPaymentMethod());
        assertEquals(totalMonthlyPremiumAmount, order.getTotalMonthlyPremiumAmount());
        assertEquals(insuredAmount, order.getInsuredAmount());
        assertEquals(coverages, order.getCoverages());
        assertEquals(assistances, order.getAssistances());
        assertFalse(order.isSubscriptionAccepted());
        assertFalse(order.isPaymentAccepted());
        assertNotNull(order.getCreatedAt());
        assertNotNull(order.getUpdatedAt());
        assertNull(order.getFinishedAt());
    }

    @Test
    void shouldRestoreOrderUsingStaticRestoreMethod() {
        UUID id = UUID.randomUUID();
        UUID customerId = UUID.randomUUID();
        UUID productId = UUID.randomUUID();
        OrderState state = OrderState.APPROVED;
        Category category = Category.AUTO;
        SalesChannel salesChannel = SalesChannel.MOBILE;
        String paymentMethod = "CREDIT_CARD";
        double totalMonthlyPremiumAmount = 100.0;
        double insuredAmount = 1000.0;
        Set<History> history = Set.of(new History(OrderState.APPROVED, LocalDateTime.now()));
        Map<String, Double> coverages = Map.of("Coverage1", 500.0);
        List<String> assistances = List.of("Assistance1");
        LocalDateTime createdAt = LocalDateTime.now().minusDays(1);
        LocalDateTime updatedAt = LocalDateTime.now();
        LocalDateTime finishedAt = LocalDateTime.now();
        boolean subscriptionAccepted = true;
        boolean paymentAccepted = true;

        Order order = Order.restore(id, customerId, productId, state, category, salesChannel, paymentMethod,
                totalMonthlyPremiumAmount, insuredAmount, history, coverages, createdAt, updatedAt, finishedAt,
                assistances, subscriptionAccepted, paymentAccepted);

        assertEquals(id, order.getId());
        assertEquals(customerId, order.getCustomerId());
        assertEquals(productId, order.getProductId());
        assertEquals(state, order.getState());
        assertEquals(category, order.getCategory());
        assertEquals(salesChannel, order.getSalesChannel());
        assertEquals(paymentMethod, order.getPaymentMethod());
        assertEquals(totalMonthlyPremiumAmount, order.getTotalMonthlyPremiumAmount());
        assertEquals(insuredAmount, order.getInsuredAmount());
        assertEquals(history, order.getHistory());
        assertEquals(coverages, order.getCoverages());
        assertEquals(assistances, order.getAssistances());
        assertTrue(order.isSubscriptionAccepted());
        assertTrue(order.isPaymentAccepted());
        assertEquals(createdAt, order.getCreatedAt());
        assertEquals(updatedAt, order.getUpdatedAt());
        assertEquals(finishedAt, order.getFinishedAt());
    }

    @Test
    void shouldConfirmSubscriptionWhenStateIsValidatedOrPending() {
        Order order = Order.builder()
                .state(OrderState.VALIDATED)
                .subscriptionAccepted(false)
                .build();

        order.confirmSubscription();

        assertTrue(order.isSubscriptionAccepted());
    }

    @Test
    void shouldThrowExceptionWhenConfirmingSubscriptionInInvalidState() {
        Order order = Order.builder()
                .state(OrderState.RECEIVED)
                .subscriptionAccepted(false)
                .build();

        ApplicationException exception = assertThrows(ApplicationException.class, order::confirmSubscription);
        assertEquals("A ordem deve estar validada ou pendente para aceitar a assinatura.", exception.getMessage());
    }

    @Test
    void shouldFinishOrderWhenStateIsApprovedOrRejected() {
        Order order = Order.builder()
                .state(OrderState.APPROVED)
                .finishedAt(null)
                .build();

        order.finish();

        assertNotNull(order.getFinishedAt());
    }

    @Test
    void shouldThrowExceptionWhenFinishingOrderInInvalidState() {
        Order order = Order.builder()
                .state(OrderState.RECEIVED)
                .finishedAt(null)
                .build();

        ApplicationException exception = assertThrows(ApplicationException.class, order::finish);
        assertEquals("A ordem deve estar aprovada ou rejeitada para ser finalizada.", exception.getMessage());
    }
}