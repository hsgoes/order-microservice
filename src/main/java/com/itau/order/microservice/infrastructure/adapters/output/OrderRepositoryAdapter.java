package com.itau.order.microservice.infrastructure.adapters.output;

import com.itau.order.microservice.application.domain.Order;
import com.itau.order.microservice.application.domain.event.OrderStatusChangedEvent;
import com.itau.order.microservice.application.exceptions.ApplicationException;
import com.itau.order.microservice.infrastructure.entity.OrderEntity;
import com.itau.order.microservice.application.ports.output.OrderRepositoryPort;
import com.itau.order.microservice.infrastructure.repository.OrderRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Slf4j
@Component
public class OrderRepositoryAdapter implements OrderRepositoryPort {

    private final OrderRepository repository;

    public OrderRepositoryAdapter(OrderRepository repository) {
        this.repository = repository;
    }

    @Override
    public Order saveOrder(Order order) {
        OrderEntity entity = new OrderEntity(order);
        try {
            return repository.save(entity).toDomain();
        } catch (Exception e) {
            log.error("Error saving order: {}", e.getMessage());
            throw new ApplicationException("Erro ao salvar o pedido: " + e.getMessage(), e);
        }
    }

    @Override
    public Order findById(UUID orderId) {
        return repository.findById((orderId))
                .map(OrderEntity::toDomain)
                .orElseThrow(() -> new RuntimeException("Não foi encontrado um pedido com o id: " + orderId));
    }

    @Override
    public List<Order> findByCustomerId(UUID customerId) {
        return repository.findByCustomerId(customerId).stream()
                .map(OrderEntity::toDomain)
                .toList();
    }

    @EventListener
    private Order saveOrder(OrderStatusChangedEvent event) {
        OrderEntity entity = new OrderEntity(event.order());
        try {
            return repository.save(entity).toDomain();
        } catch (Exception e) {
            log.error("Error saving order: {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
