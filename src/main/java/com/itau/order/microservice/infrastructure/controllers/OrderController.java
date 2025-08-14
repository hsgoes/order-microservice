package com.itau.order.microservice.infrastructure.controllers;

import com.itau.order.microservice.application.domain.Order;
import com.itau.order.microservice.application.mappers.OrderMapper;
import com.itau.order.microservice.application.ports.input.OrderServicePort;
import com.itau.order.microservice.infrastructure.controllers.api.OrderAPI;
import com.itau.order.microservice.infrastructure.dtos.request.OrderRequest;
import com.itau.order.microservice.infrastructure.dtos.response.OrderResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping(value = "/api/v1/orders")
public class OrderController implements OrderAPI {

    private final OrderServicePort service;
    private final OrderMapper orderMapper;

    public OrderController(OrderServicePort service, OrderMapper orderMapper) {
        this.service = service;
        this.orderMapper = orderMapper;
    }

    @Override
    @PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> createOrder(@RequestBody OrderRequest request) {
        Order order = orderMapper.mapToDomain(request);

        service.processOrder(order);

        return ResponseEntity
                .status(HttpStatus.CREATED).build();
    }

    @Override
    @GetMapping(path = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<OrderResponse> getOrderByOrderId(@PathVariable String id) {
        Order result = service.getOrderByOrderId(id);

        if (result == null) {
            return ResponseEntity.notFound().build();
        }

        OrderResponse response = orderMapper.mapToResponse(result);

        return ResponseEntity.ok(response);
    }

    @Override
    @GetMapping(path = "/customer/{customerId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<OrderResponse>> getOrderByCustomerId(@PathVariable String customerId) {
        List<Order> result = service.getOrderByCustomerId(customerId);

        if (result == null) {
            return ResponseEntity.notFound().build();
        }

        List<OrderResponse> response =
                result.stream()
                .map(orderMapper::mapToResponse)
                .toList();

        return ResponseEntity.ok(response);
    }

    @Override
    @PatchMapping(path = "/cancel/{orderId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<OrderResponse> cancelOrder(@PathVariable("orderId") String orderId) {
        Order result = service.cancelOrder(orderId);

        if (result == null) {
            return ResponseEntity.notFound().build();
        }

        OrderResponse response = orderMapper.mapToResponse(result);

        return ResponseEntity.ok(response);
    }
}
