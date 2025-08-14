package com.itau.order.microservice.infrastructure.controllers.api;

import com.itau.order.microservice.infrastructure.dtos.request.OrderRequest;
import com.itau.order.microservice.infrastructure.dtos.response.OrderResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

public interface OrderAPI {

    ResponseEntity<?> createOrder(OrderRequest request);

    ResponseEntity<OrderResponse> getOrder(String id);

     ResponseEntity<OrderResponse> cancelOrder(@PathVariable("id") String id);
}
