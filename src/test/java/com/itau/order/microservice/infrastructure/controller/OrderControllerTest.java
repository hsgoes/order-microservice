package com.itau.order.microservice.infrastructure.controller;

import com.itau.order.microservice.application.domain.Order;
import com.itau.order.microservice.application.mappers.OrderMapper;
import com.itau.order.microservice.application.ports.input.OrderServicePort;
import com.itau.order.microservice.infrastructure.controllers.OrderController;
import com.itau.order.microservice.infrastructure.dtos.request.OrderRequest;
import com.itau.order.microservice.infrastructure.dtos.response.OrderResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderControllerTest {

    @Mock
    private OrderServicePort service;

    @Mock
    private OrderMapper orderMapper;

    @InjectMocks
    private OrderController controller;

    @Test
    void shouldCreateOrder_whenValidRequestIsProvided() {
        OrderRequest request = Mockito.mock(OrderRequest.class);

        when(orderMapper.mapToDomain(request)).thenReturn(Mockito.mock(Order.class));

        ResponseEntity<?> response = controller.createOrder(request);

        verify(service, times(1)).processOrder(any(Order.class));

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
    }

    @Test
    void shouldReturnOrder_whenOrderIdExists() {
        String orderId = UUID.randomUUID().toString();
        Order order = Mockito.mock(Order.class);
        OrderResponse response = Mockito.mock(OrderResponse.class);

        when(service.getOrderByOrderId(orderId)).thenReturn(order);
        when(orderMapper.mapToResponse(order)).thenReturn(response);

        ResponseEntity<OrderResponse> result = controller.getOrderByOrderId(orderId);

        verify(service, times(1)).getOrderByOrderId(orderId);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(response, result.getBody());
    }

    @Test
    void shouldReturnNotFound_whenOrderIdDoesNotExist() {
        String orderId = UUID.randomUUID().toString();

        when(service.getOrderByOrderId(orderId)).thenReturn(null);

        ResponseEntity<OrderResponse> result = controller.getOrderByOrderId(orderId);

        verify(service, times(1)).getOrderByOrderId(orderId);

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
    }

    @Test
    void shouldReturnOrders_whenCustomerIdExists() {
        String customerId = UUID.randomUUID().toString();
        List<Order> orders = List.of(Mockito.mock(Order.class));
        List<OrderResponse> responses = List.of(Mockito.mock(OrderResponse.class));

        when(service.getOrderByCustomerId(customerId)).thenReturn(orders);
        when(orderMapper.mapToResponse(any(Order.class))).thenReturn(responses.get(0));

        ResponseEntity<List<OrderResponse>> result = controller.getOrderByCustomerId(customerId);

        verify(service, times(1)).getOrderByCustomerId(customerId);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(responses, result.getBody());
    }

    @Test
    void shouldReturnNotFound_whenCustomerIdDoesNotExist() {
        String customerId = UUID.randomUUID().toString();

        when(service.getOrderByCustomerId(customerId)).thenReturn(null);

        ResponseEntity<List<OrderResponse>> result = controller.getOrderByCustomerId(customerId);

        verify(service, times(1)).getOrderByCustomerId(customerId);

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
    }

    @Test
    void shouldCancelOrder_whenOrderIdExists() {
        String orderId = UUID.randomUUID().toString();
        Order order = Mockito.mock(Order.class);
        OrderResponse response = Mockito.mock(OrderResponse.class);

        when(service.cancelOrder(orderId)).thenReturn(order);
        when(orderMapper.mapToResponse(order)).thenReturn(response);

        ResponseEntity<OrderResponse> result = controller.cancelOrder(orderId);

        verify(service, times(1)).cancelOrder(orderId);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(response, result.getBody());
    }

    @Test
    void shouldReturnNotFound_whenCancelOrderIdDoesNotExist() {
        String orderId = UUID.randomUUID().toString();

        when(service.cancelOrder(orderId)).thenReturn(null);

        ResponseEntity<OrderResponse> result = controller.cancelOrder(orderId);

        verify(service, times(1)).cancelOrder(orderId);

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
    }
}
