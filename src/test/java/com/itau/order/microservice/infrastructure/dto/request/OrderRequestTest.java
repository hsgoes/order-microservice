package com.itau.order.microservice.infrastructure.dto.request;

import com.itau.order.microservice.infrastructure.dtos.request.OrderRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OrderRequestTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void shouldCreateOrderRequestWithAllArgsAndAccessGetters_whenProvidedDataIsValid() {
        String customerId = "89846cee-c6d5-4320-92e9-16e122d5c672";
        String productId = "adc56d77-348c-4bf0-908f-22d402ee715c";
        String category = "AUTO";
        String salesChannel = "MOBILE";
        String paymentMethod = "CREDIT_CARD";
        double totalMonthlyPremiumAmount = 1000.0;
        double insuredAmount = 5000.0;
        Map<String, Double> coverages = Map.of("Cobertura1", 1000.0);
        List<String> assistances = List.of("Assistência1", "Assistência2");

        OrderRequest request = new OrderRequest(
                customerId,
                productId,
                category,
                salesChannel,
                paymentMethod,
                totalMonthlyPremiumAmount,
                insuredAmount,
                coverages,
                assistances
        );

        assertEquals(customerId, request.getCustomerId());
        assertEquals(productId, request.getProductId());
        assertEquals(category, request.getCategory());
        assertEquals(salesChannel, request.getSalesChannel());
        assertEquals(paymentMethod, request.getPaymentMethod());
        assertEquals(totalMonthlyPremiumAmount, request.getTotalMonthlyPremiumAmount());
        assertEquals(insuredAmount, request.getInsuredAmount());
        assertEquals(coverages, request.getCoverages());
        assertEquals(assistances, request.getAssistances());
    }

    @Test
    void shouldFailValidation_whenMandatoryFieldsAreNullOrBlank() {
        OrderRequest request =
                new OrderRequest(
                null,
                null,
                null,
                null,
                null,
                0.0,
                0.0,
                null,
                null
        );

        Set<ConstraintViolation<OrderRequest>> violations = validator.validate(request);

        assertEquals(7, violations.size());
        Set<String> messages = violations.stream()
                .map(ConstraintViolation::getMessage)
                .collect(java.util.stream.Collectors.toSet());

        assertTrue(messages.contains("o id do cliente é obrigatório"));
        assertTrue(messages.contains("o id do produto é obrigatório"));
        assertTrue(messages.contains("a categoria é obrigatória"));
        assertTrue(messages.contains("o canal de vendas é obrigatório"));
        assertTrue(messages.contains("o método de pagamento é obrigatório"));
        assertTrue(messages.contains("o valor total do prêmio mensal deve ser positivo"));
        assertTrue(messages.contains("o valor do prêmio mensal deve ser positivo"));
    }
}