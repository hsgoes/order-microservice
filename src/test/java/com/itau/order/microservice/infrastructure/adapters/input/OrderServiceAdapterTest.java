package com.itau.order.microservice.infrastructure.adapters.input;

import com.itau.order.microservice.application.domain.Fraud;
import com.itau.order.microservice.application.domain.Order;
import com.itau.order.microservice.application.domain.event.OrderStatusChangedEvent;
import com.itau.order.microservice.application.domain.event.OrderStatusChangedEventPublisher;
import com.itau.order.microservice.application.enums.Category;
import com.itau.order.microservice.application.enums.CustomerClassification;
import com.itau.order.microservice.application.enums.OrderState;
import com.itau.order.microservice.application.enums.SalesChannel;
import com.itau.order.microservice.application.ports.output.FraudServicePort;
import com.itau.order.microservice.application.ports.output.OrderRepositoryPort;
import com.itau.order.microservice.infrastructure.event.pub.EventPublisher;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceAdapterTest {

    @Mock
    private OrderRepositoryPort orderRepository;

    @Mock
    private FraudServicePort fraudService;

    @Mock
    private EventPublisher<Order> orderEventPublisher;

    @Mock
    private OrderStatusChangedEventPublisher statusChangedEventPublisher;

    @InjectMocks
    private OrderServiceAdapter orderServiceAdapter;

    @Test
    void shouldProcessOrderSuccessfully() {
        Order order = Order.create(
                UUID.randomUUID(),
                UUID.randomUUID(),
                Category.LIFE,
                SalesChannel.MOBILE,
                "CREDIT_CARD",
                100.0,
                50000.0,
                Map.of("Coverage1", 10000.0),
                List.of("Assistance1")
        );

        Fraud fraud = Mockito.mock(Fraud.class);

        when(orderRepository.saveOrder(order)).thenReturn(order);
        when(fraudService.checkFraud(order)).thenReturn(fraud);
        when(fraud.getClassification()).thenReturn(CustomerClassification.HIGH_RISK);

        orderServiceAdapter.processOrder(order);

        verify(orderRepository).saveOrder(order);
        verify(orderEventPublisher).send(order);
        verify(fraudService).checkFraud(order);

        verify(statusChangedEventPublisher).publish(any(OrderStatusChangedEvent.class));
    }

    @Test
    void shouldCancelOrderSuccessfully() {
        UUID orderId = UUID.randomUUID();
        Order order = Order.create(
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

        when(orderRepository.findById(orderId)).thenReturn(order);

        Order canceledOrder = orderServiceAdapter.cancelOrder(orderId.toString());

        assertEquals(OrderState.CANCELED, canceledOrder.getState());

        verify(orderRepository).findById(orderId);
        verify(statusChangedEventPublisher).publish(any(OrderStatusChangedEvent.class));
    }

    @Test
    void shouldGetOrderByOrderId() {
        UUID orderId = UUID.randomUUID();
        Order order = mock(Order.class);

        when(orderRepository.findById(orderId)).thenReturn(order);

        Order result = orderServiceAdapter.getOrderByOrderId(orderId.toString());

        assertNotNull(result);
        verify(orderRepository).findById(orderId);
    }

    @Test
    void shouldGetOrdersByCustomerId() {
        UUID customerId = UUID.randomUUID();
        List<Order> orders = List.of(mock(Order.class), mock(Order.class));

        when(orderRepository.findByCustomerId(customerId)).thenReturn(orders);

        List<Order> result = orderServiceAdapter.getOrderByCustomerId(customerId.toString());

        assertNotNull(result);
        assertEquals(2, result.size());

        verify(orderRepository).findByCustomerId(customerId);
    }
}