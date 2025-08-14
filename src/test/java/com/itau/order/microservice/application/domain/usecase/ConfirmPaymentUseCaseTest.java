package com.itau.order.microservice.application.domain.usecase;

import com.itau.order.microservice.application.domain.Order;
import com.itau.order.microservice.application.domain.event.OrderStatusChangedEvent;
import com.itau.order.microservice.application.domain.event.OrderStatusChangedEventPublisher;
import com.itau.order.microservice.application.domain.usecase.input.ConfirmPaymentInput;
import com.itau.order.microservice.application.enums.OrderState;
import com.itau.order.microservice.application.exceptions.ApplicationException;
import com.itau.order.microservice.application.ports.output.OrderRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ConfirmPaymentUseCaseTest {

    @InjectMocks
    private ConfirmPaymentUseCase useCase;

    @Mock
    private OrderRepositoryPort repositoryPort;

    @Mock
    private OrderStatusChangedEventPublisher eventPublisher;

    @Test
    void shouldConfirmPaymentAndPublishEvent_WhenSubscriptionIsAccepted() {
        UUID orderId = UUID.randomUUID();
        OrderState state = OrderState.VALIDATED;

        ConfirmPaymentInput input = new ConfirmPaymentInput(orderId.toString(), state.description);
        Order order = mock(Order.class);

        when(repositoryPort.findById(orderId)).thenReturn(order);
        when(order.isSubscriptionAccepted()).thenReturn(true);
        when(repositoryPort.saveOrder(order)).thenReturn(order);

        useCase.execute(input);

        verify(order).confirmPayment();
        verify(order).state(OrderState.APPROVED);
        verify(order).finish();

        ArgumentCaptor<OrderStatusChangedEvent> eventCaptor = ArgumentCaptor.forClass(OrderStatusChangedEvent.class);

        verify(eventPublisher).publish(eventCaptor.capture());

        assertEquals(order, eventCaptor.getValue().order());
    }

    @Test
    void shouldConfirmPaymentWithoutPublishingEvent_WhenSubscriptionIsNotAccepted() {
        UUID orderId = UUID.randomUUID();
        OrderState state = OrderState.VALIDATED;

        ConfirmPaymentInput input = new ConfirmPaymentInput(orderId.toString(), state.description);
        Order order = mock(Order.class);

        when(repositoryPort.findById(orderId)).thenReturn(order);
        when(order.isSubscriptionAccepted()).thenReturn(false);
        when(repositoryPort.saveOrder(order)).thenReturn(order);

        useCase.execute(input);

        verify(order).confirmPayment();
        verify(order, never()).state(OrderState.APPROVED);
        verify(order, never()).finish();
        verifyNoInteractions(eventPublisher);
    }

    @Test
    void shouldThrowException_WhenOrderDoesNotExist() {
        UUID orderId = UUID.randomUUID();
        OrderState state = OrderState.VALIDATED;

        ConfirmPaymentInput input = new ConfirmPaymentInput(orderId.toString(), state.description);

        when(repositoryPort.findById(orderId)).thenReturn(null);

        ApplicationException exception = assertThrows(ApplicationException.class, () -> useCase.execute(input));

        assertEquals("Não foi possível encontrar o pedido com o ID: " + orderId, exception.getMessage());

        verifyNoInteractions(eventPublisher);
    }
}