package com.itau.order.microservice.application.mapper;

import com.itau.order.microservice.application.domain.Order;
import com.itau.order.microservice.application.enums.Category;
import com.itau.order.microservice.application.enums.SalesChannel;
import com.itau.order.microservice.application.mappers.OrderMapper;
import com.itau.order.microservice.infrastructure.dtos.request.OrderRequest;
import com.itau.order.microservice.infrastructure.dtos.response.OrderResponse;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class OrderMapperTest {

    private final OrderMapper mapper = new OrderMapper();

    @Test
    void shouldMapOrderRequestToDomain() {
        OrderRequest request =
                new OrderRequest(
                UUID.randomUUID().toString(),
                UUID.randomUUID().toString(),
                "LIFE",
                "MOBILE",
                "CREDIT_CARD",
                100.0,
                50000.0,
                Map.of("Coverage1", 10000.0),
                List.of("Assistance1")
        );

        Order order = mapper.mapToDomain(request);

        assertNotNull(order);
        assertEquals(request.getCustomerId(), order.getCustomerId().toString());
        assertEquals(request.getProductId(), order.getProductId().toString());
        assertEquals(Category.LIFE, order.getCategory());
        assertEquals(SalesChannel.MOBILE, order.getSalesChannel());
        assertEquals(request.getPaymentMethod(), order.getPaymentMethod());
        assertEquals(request.getTotalMonthlyPremiumAmount(), order.getTotalMonthlyPremiumAmount());
        assertEquals(request.getInsuredAmount(), order.getInsuredAmount());
        assertEquals(request.getCoverages(), order.getCoverages());
        assertEquals(request.getAssistances(), order.getAssistances());
    }

    @Test
    void shouldMapOrderToResponse() {
        Order order =
                Order.create(
                UUID.randomUUID(),
                UUID.randomUUID(),
                Category.AUTO,
                SalesChannel.MOBILE,
                "DEBIT_CARD",
                200.0,
                100000.0,
                Map.of("Coverage2", 20000.0),
                List.of("Assistance2")
        );

        OrderResponse response = mapper.mapToResponse(order);

        assertNotNull(response);
        assertEquals(order.getId().toString(), response.getId());
        assertEquals(order.getCustomerId().toString(), response.getCustomerId());
        assertEquals(order.getProductId().toString(), response.getProductId());
        assertEquals(order.getState().name(), response.getState());
        assertEquals(order.getCategory().name(), response.getCategory());
        assertEquals(order.getSalesChannel().name(), response.getSalesChannel());
        assertEquals(order.getPaymentMethod(), response.getPaymentMethod());
        assertEquals(order.getTotalMonthlyPremiumAmount(), response.getTotalMonthlyPremiumAmount());
        assertEquals(order.getInsuredAmount(), response.getInsuredAmount());
        assertEquals(order.getCoverages(), response.getCoverages());
        assertEquals(order.getAssistances(), response.getAssistances());
    }
}