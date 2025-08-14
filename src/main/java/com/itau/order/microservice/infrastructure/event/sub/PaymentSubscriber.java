package com.itau.order.microservice.infrastructure.event.sub;

import com.itau.order.microservice.application.domain.usecase.CancelOrderUseCase;
import com.itau.order.microservice.application.domain.usecase.ConfirmPaymentUseCase;
import com.itau.order.microservice.application.domain.usecase.input.CancelOrderInput;
import com.itau.order.microservice.application.domain.usecase.input.ConfirmPaymentInput;
import com.itau.order.microservice.application.ports.input.OrderServicePort;
import com.itau.order.microservice.infrastructure.event.EventSubscriber;
import com.itau.order.microservice.infrastructure.event.PaymentEvent;
import com.itau.order.microservice.infrastructure.event.PaymentState;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
public class PaymentSubscriber implements EventSubscriber<PaymentEvent> {

    private final OrderServicePort orderServicePort;
    private final ConfirmPaymentUseCase confirmPaymentUseCase;
    private final CancelOrderUseCase cancelOrderUseCase;

    public PaymentSubscriber(OrderServicePort orderServicePort, ConfirmPaymentUseCase confirmPaymentUseCase, CancelOrderUseCase cancelOrderUseCase) {
        this.orderServicePort = orderServicePort;
        this.confirmPaymentUseCase = confirmPaymentUseCase;
        this.cancelOrderUseCase = cancelOrderUseCase;
    }

    @Override
    @KafkaListener(
            topics = "${topics.payment.topic-name}",
            groupId = "${spring.kafka.consumer.group-id}"
    )
    public void receive(@Payload PaymentEvent message) {
        if (message.getPaymentState().equals(PaymentState.ACCEPTED))
            confirmPaymentUseCase.execute(toConfirmInput(message));
        else
            cancelOrderUseCase.execute(toCancelInput(message));
    }

    public ConfirmPaymentInput toConfirmInput(PaymentEvent message) {
        return new ConfirmPaymentInput(message.getOrderId().toString(), String.valueOf(message.getPaymentState()));
    }

    public CancelOrderInput toCancelInput(PaymentEvent message) {
        return new CancelOrderInput(message.getOrderId().toString(), String.valueOf(message.getPaymentState()));
    }
}
