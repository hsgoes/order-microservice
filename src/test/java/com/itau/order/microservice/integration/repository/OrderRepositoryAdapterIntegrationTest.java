package com.itau.order.microservice.integration.repository;

import com.itau.order.microservice.application.domain.Order;
import com.itau.order.microservice.application.enums.Category;
import com.itau.order.microservice.application.enums.SalesChannel;
import com.itau.order.microservice.infrastructure.adapters.output.OrderRepositoryAdapter;
import com.itau.order.microservice.infrastructure.entity.OrderEntity;
import com.itau.order.microservice.infrastructure.repository.OrderRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class OrderRepositoryAdapterIntegrationTest {

    @Autowired
    private OrderRepositoryAdapter adapter;

    @Autowired
    private OrderRepository repository;

    private Order order;

    @BeforeEach
    void setup() {
        order =
            Order.create(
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
    }

    @AfterEach
    void tearDown() {
        repository.deleteAll();
    }

    @Test
    void shouldSaveOrderSuccessfully() {
        Order savedOrder = adapter.saveOrder(order);

        assertNotNull(savedOrder);
        assertEquals(order.getId(), savedOrder.getId());
        assertEquals(order.getCustomerId(), savedOrder.getCustomerId());
    }

    @Test
    void shouldFindOrderByIdSuccessfully() {
        OrderEntity entity = new OrderEntity(order);

        repository.save(entity);

        Order foundOrder = adapter.findById(entity.getId());

        assertNotNull(foundOrder);
        assertEquals(entity.getId(), foundOrder.getId());
        assertEquals(entity.getCustomerId(), foundOrder.getCustomerId());
    }

    @Test
    void shouldFindOrdersByCustomerIdSuccessfully() {
        OrderEntity entity = new OrderEntity(order);

        repository.save(entity);

        List<Order> orders = adapter.findByCustomerId(entity.getCustomerId());

        assertNotNull(orders);
        assertEquals(1, orders.size());
    }

    @Test
    void shouldThrowExceptionWhenOrderNotFoundById() {
        UUID orderId = UUID.randomUUID();

        RuntimeException exception = assertThrows(RuntimeException.class, () -> adapter.findById(orderId));

        assertEquals("Não foi encontrado um pedido com o id: " + orderId, exception.getMessage());
    }
}