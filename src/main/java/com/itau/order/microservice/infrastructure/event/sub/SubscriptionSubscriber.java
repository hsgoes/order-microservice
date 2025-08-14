package com.itau.order.microservice.infrastructure.event.sub;

import com.itau.order.microservice.application.domain.usecase.CancelSubscriptionUseCase;
import com.itau.order.microservice.application.domain.usecase.ConfirmSubscriptionUseCase;
import com.itau.order.microservice.application.domain.usecase.input.CancelSubscriptionInput;
import com.itau.order.microservice.application.domain.usecase.input.ConfirmSubscriptionInput;
import com.itau.order.microservice.application.ports.input.OrderServicePort;
import com.itau.order.microservice.infrastructure.event.EventSubscriber;
import com.itau.order.microservice.infrastructure.event.SubscriptionEvent;
import com.itau.order.microservice.infrastructure.event.SubscriptionState;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
public class SubscriptionSubscriber implements EventSubscriber<SubscriptionEvent> {

    private final OrderServicePort orderServicePort;
    private final ConfirmSubscriptionUseCase confirmSubscriptionUseCase;
    private final CancelSubscriptionUseCase cancelSubscriptionUseCase;

    public SubscriptionSubscriber(OrderServicePort orderServicePort, ConfirmSubscriptionUseCase confirmSubscriptionUseCase, CancelSubscriptionUseCase cancelSubscriptionUseCase) {
        this.orderServicePort = orderServicePort;
        this.confirmSubscriptionUseCase = confirmSubscriptionUseCase;
        this.cancelSubscriptionUseCase = cancelSubscriptionUseCase;
    }

    @Override
    @KafkaListener(
            topics = "${topics.insurance-subscription.topic-name}",
            groupId = "${spring.kafka.consumer.group-id}"
    )
    public void receive(@Payload SubscriptionEvent message) {
        if (message.getSubscriptionState().equals(SubscriptionState.ACCEPTED))
            confirmSubscriptionUseCase.execute(toConfirmInput(message));
        else
            cancelSubscriptionUseCase.execute(toCancelInput(message));
    }

    public ConfirmSubscriptionInput toConfirmInput(SubscriptionEvent message) {
        return new ConfirmSubscriptionInput(message.getOrderId().toString(), String.valueOf(message.getSubscriptionState()));
    }

    public CancelSubscriptionInput toCancelInput(SubscriptionEvent message) {
        return new CancelSubscriptionInput(message.getOrderId().toString(), String.valueOf(message.getSubscriptionState()));
    }
}
