package com.itau.order.microservice.application.mappers;

import com.itau.order.microservice.application.domain.Order;
import com.itau.order.microservice.application.enums.Category;
import com.itau.order.microservice.application.enums.SalesChannel;
import com.itau.order.microservice.infrastructure.dtos.request.OrderRequest;
import com.itau.order.microservice.infrastructure.dtos.response.OrderResponse;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class OrderMapper {

    public Order mapToDomain(OrderRequest request) {
        return Order.create(
                UUID.fromString(request.getCustomerId()),
                UUID.fromString(request.getProductId()),
                Category.valueOf(request.getCategory()),
                SalesChannel.valueOf(request.getSalesChannel()),
                request.getPaymentMethod(),
                request.getTotalMonthlyPremiumAmount(),
                Double.parseDouble(request.getInsuredAmount()),
                request.getCoverages(),
                request.getAssistances()
        );
    }

    public OrderResponse mapToResponse(Order order) {
        return new OrderResponse(
                order.getId().toString(),
                order.getCustomerId().toString(),
                order.getProductId().toString(),
                order.getState().name(),
                order.getCategory().name(),
                order.getSalesChannel().name(),
                order.getPaymentMethod(),
                order.getCreatedAt().toString(),
                order.getFinishedAt() != null ? order.getFinishedAt().toString() : null,
                order.getTotalMonthlyPremiumAmount(),
                String.valueOf(order.getInsuredAmount()),
                order.getCoverages() != null ? order.getCoverages() : null,
                order.getAssistances() != null ? order.getAssistances() : null,
                order.getHistory().stream()
                        .map(history -> new OrderResponse.HistoryResponse(String.valueOf(history.getState()), history.getTimestamp().toString()))
                        .toList()
        );
    }
}
