package com.itau.order.microservice.infrastructure.adapters.output;

import com.itau.order.microservice.application.domain.Order;
import com.itau.order.microservice.application.domain.event.OrderStatusChangedEvent;
import com.itau.order.microservice.infrastructure.entity.OrderEntity;
import com.itau.order.microservice.infrastructure.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderRepositoryAdapterTest {

    @Mock
    private OrderRepository repository;

    @InjectMocks
    private OrderRepositoryAdapter adapter;

    @Test
    void shouldSaveOrderSuccessfully() {
        Order order = mock(Order.class);
        OrderEntity entity = mock(OrderEntity.class);

        when(entity.toDomain()).thenReturn(order);
        when(repository.save(any(OrderEntity.class))).thenReturn(entity);

        Order result = adapter.saveOrder(order);

        assertNotNull(result);

        verify(repository, times(1)).save(any(OrderEntity.class));
    }

    @Test
    void shouldFindOrderByIdSuccessfully() {
        UUID orderId = UUID.randomUUID();
        OrderEntity entity = mock(OrderEntity.class);
        Order order = mock(Order.class);

        when(entity.toDomain()).thenReturn(order);
        when(repository.findById(orderId)).thenReturn(Optional.of(entity));

        Order result = adapter.findById(orderId);

        assertNotNull(result);
        verify(repository, times(1)).findById(orderId);
    }

    @Test
    void shouldThrowExceptionWhenOrderNotFoundById() {
        UUID orderId = UUID.randomUUID();
        when(repository.findById(orderId)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> adapter.findById(orderId));

        assertEquals("Não foi encontrado um pedido com o id: " + orderId, exception.getMessage());
        verify(repository, times(1)).findById(orderId);
    }

    @Test
    void shouldFindOrdersByCustomerIdSuccessfully() {
        UUID customerId = UUID.randomUUID();
        OrderEntity entity1 = mock(OrderEntity.class);
        OrderEntity entity2 = mock(OrderEntity.class);
        Order order1 = mock(Order.class);
        Order order2 = mock(Order.class);

        when(entity1.toDomain()).thenReturn(order1);
        when(entity2.toDomain()).thenReturn(order2);

        when(repository.findByCustomerId(customerId)).thenReturn(List.of(entity1, entity2));

        List<Order> result = adapter.findByCustomerId(customerId);

        assertNotNull(result);
        assertEquals(2, result.size());

        verify(repository, times(1)).findByCustomerId(customerId);
    }

    @Test
    void shouldSaveOrderFromEventSuccessfully() {
        Order order = mock(Order.class);
        OrderEntity entity = mock(OrderEntity.class);

        when(entity.toDomain()).thenReturn(order);
        when(repository.save(any(OrderEntity.class))).thenReturn(entity);

        Order result = adapter.saveOrder(order);

        assertNotNull(result);

        verify(repository, times(1)).save(any(OrderEntity.class));
    }
}