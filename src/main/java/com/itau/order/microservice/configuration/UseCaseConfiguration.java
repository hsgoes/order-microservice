package com.itau.order.microservice.configuration;

import com.itau.order.microservice.application.domain.event.OrderStatusChangedEventPublisher;
import com.itau.order.microservice.application.domain.usecase.CancelOrderUseCase;
import com.itau.order.microservice.application.domain.usecase.ConfirmPaymentUseCase;
import com.itau.order.microservice.application.domain.usecase.ConfirmSubscriptionUseCase;
import com.itau.order.microservice.application.ports.output.OrderRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfiguration {

    private final OrderRepositoryPort orderRepositoryPort;
    private final OrderStatusChangedEventPublisher orderStatusChangedEventPublisher;

    public UseCaseConfiguration(OrderRepositoryPort orderRepositoryPort, OrderStatusChangedEventPublisher orderStatusChangedEventPublisher) {
        this.orderRepositoryPort = orderRepositoryPort;
        this.orderStatusChangedEventPublisher = orderStatusChangedEventPublisher;
    }

    @Bean
    public ConfirmPaymentUseCase confirmPaymentUseCase() {
        return new ConfirmPaymentUseCase(orderRepositoryPort, orderStatusChangedEventPublisher);
    }

    @Bean
    public ConfirmSubscriptionUseCase confirmSubscriptionUseCase() {
        return new ConfirmSubscriptionUseCase(orderRepositoryPort, orderStatusChangedEventPublisher);
    }

    @Bean
    public CancelOrderUseCase cancelSubscriptionUseCase() {
        return new CancelOrderUseCase(orderRepositoryPort, orderStatusChangedEventPublisher);
    }
}