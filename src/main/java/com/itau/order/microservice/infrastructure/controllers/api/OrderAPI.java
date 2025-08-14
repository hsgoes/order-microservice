package com.itau.order.microservice.infrastructure.controllers.api;

import com.itau.order.microservice.infrastructure.dtos.request.OrderRequest;
import com.itau.order.microservice.infrastructure.dtos.response.OrderResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public interface OrderAPI {

    ResponseEntity<?> createOrder(OrderRequest request);

    ResponseEntity<OrderResponse> getOrderByOrderId(String orderId);

    ResponseEntity<List<OrderResponse>> getOrderByCustomerId(String orderId);

     ResponseEntity<OrderResponse> cancelOrder(String id);
}
