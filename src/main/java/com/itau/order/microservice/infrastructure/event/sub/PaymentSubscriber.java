package com.itau.order.microservice.infrastructure.event.sub;

import com.itau.order.microservice.application.domain.usecase.CancelPaymentUseCase;
import com.itau.order.microservice.application.domain.usecase.ConfirmPaymentUseCase;
import com.itau.order.microservice.application.domain.usecase.input.CancelPaymentInput;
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
    private final CancelPaymentUseCase cancelPaymentUseCase;

    public PaymentSubscriber(OrderServicePort orderServicePort, ConfirmPaymentUseCase confirmPaymentUseCase, CancelPaymentUseCase cancelPaymentUseCase) {
        this.orderServicePort = orderServicePort;
        this.confirmPaymentUseCase = confirmPaymentUseCase;
        this.cancelPaymentUseCase = cancelPaymentUseCase;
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
            cancelPaymentUseCase.execute(toCancelInput(message));
    }

    public ConfirmPaymentInput toConfirmInput(PaymentEvent message) {
        return new ConfirmPaymentInput(message.getOrderId().toString(), String.valueOf(message.getPaymentState()));
    }

    public CancelPaymentInput toCancelInput(PaymentEvent message) {
        return new CancelPaymentInput(message.getOrderId().toString(), String.valueOf(message.getPaymentState()));
    }
}
