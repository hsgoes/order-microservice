package com.itau.order.microservice.infrastructure.event;

import com.itau.order.microservice.application.domain.Order;
import com.itau.order.microservice.application.domain.event.OrderStatusChangedEvent;
import com.itau.order.microservice.infrastructure.event.pub.EventPublisher;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.event.EventListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class OrderPublisher implements EventPublisher<Order> {

    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

    @Value("${topics.order.topic-name}")
    private String topicName;

    public OrderPublisher(KafkaTemplate<String, OrderEvent> kafkaTemplate) {;
        this.kafkaTemplate = kafkaTemplate;
    }

    @EventListener
    private void handle(OrderStatusChangedEvent event) {
        send(event.order());
    }

    @Override
    public void send(Order event) {
        OrderEvent orderEvent = new OrderEvent(event);

        kafkaTemplate.send("order-topic", "", orderEvent);
        log.info("Novo evento de order enviado: {}", orderEvent);
    }
}
